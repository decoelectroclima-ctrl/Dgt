package com.example.ui.components

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.seed.DgtVideoChapters
import com.example.data.seed.VideoClipChapter

private class YouTubePlayerBridge(
    private val onPlayerErrorCode: (Int) -> Unit
) {
    private val mainHandler = Handler(Looper.getMainLooper())

    @JavascriptInterface
    fun onYouTubeError(errorCode: Int) {
        mainHandler.post {
            onPlayerErrorCode(errorCode)
        }
    }
}

private fun openChapterInExternalYouTube(context: Context, url: String) {
    runCatching {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(Intent.createChooser(intent, "Abrir capítulo en"))
    }
}

@Composable
fun VideoChapterRow(
    chapter: VideoClipChapter,
    onPlayClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onPlayClick)
            .testTag("video_chapter_${chapter.id}"),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = CircleShape,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = "Reproducir vídeo ${chapter.title}",
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Capítulo ${chapter.chapterNumber} · ${chapter.title}",
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "Inicio ${chapter.startFormatted} · Duración ~${chapter.durationMinutes} min",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            StatusPill(
                text = "Ver vídeo",
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun VideoClipPlayerDialog(
    chapter: VideoClipChapter,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val appOrigin = remember(context.packageName) {
        "https://${context.packageName}"
    }
    var hasLoadError by remember(chapter.id) { mutableStateOf(false) }
    var playerErrorCode by remember(chapter.id) { mutableStateOf<Int?>(null) }
    var reloadNonce by remember(chapter.id) { mutableIntStateOf(0) }

    val embedHtml = remember(chapter.id, appOrigin) {
        val encodedOrigin = Uri.encode(appOrigin)
        val iframeSrc = buildString {
            append("https://www.youtube.com/embed/")
            append(chapter.youtubeVideoId)
            append("?start=").append(chapter.startSeconds)
            append("&end=").append(chapter.endSeconds)
            append("&playsinline=1")
            append("&rel=0")
            append("&modestbranding=1")
            append("&enablejsapi=1")
            append("&origin=").append(encodedOrigin)
            append("&widget_referrer=").append(encodedOrigin)
        }
        """
        <!DOCTYPE html>
        <html lang="es">
        <head>
            <meta charset="utf-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
            <meta name="referrer" content="strict-origin-when-cross-origin">
            <style>
                html, body { margin: 0; padding: 0; width: 100%; height: 100%; background: #000; overflow: hidden; }
                iframe { width: 100%; height: 100%; border: 0; display: block; }
            </style>
        </head>
        <body>
            <iframe
                id="ytplayer"
                src="$iframeSrc"
                title="${chapter.title.replace("\"", "")}"
                referrerpolicy="strict-origin-when-cross-origin"
                allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                allowfullscreen>
            </iframe>
            <script>
                (function() {
                    var reported = false;
                    function notifyError(code) {
                        if (reported) return;
                        reported = true;
                        if (window.AndroidBridge && window.AndroidBridge.onYouTubeError) {
                            window.AndroidBridge.onYouTubeError(Number(code) || 153);
                        }
                    }
                    window.addEventListener("message", function(event) {
                        if (!event || !event.data || typeof event.data !== "string") return;
                        try {
                            var data = JSON.parse(event.data);
                            if (data && data.event === "onError" && data.info !== undefined) {
                                notifyError(data.info);
                            }
                        } catch (e) {}
                    });
                    var frame = document.getElementById("ytplayer");
                    if (frame) {
                        frame.addEventListener("load", function() {
                            try {
                                frame.contentWindow.postMessage(
                                    JSON.stringify({ event: "listening", id: "ytplayer" }),
                                    "https://www.youtube.com"
                                );
                            } catch (e) {}
                        });
                    }
                })();
            </script>
        </body>
        </html>
        """.trimIndent()
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            shape = MaterialTheme.shapes.extraLarge,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Cap. ${chapter.chapterNumber}: ${chapter.title}",
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${DgtVideoChapters.COURSE_TITLE} (${chapter.startFormatted} · ~${chapter.durationMinutes} min)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("close_video_dialog_button")
                    ) {
                        Icon(Icons.Rounded.Close, contentDescription = "Cerrar reproductor")
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(MaterialTheme.shapes.medium)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    if (hasLoadError) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.WifiOff,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(28.dp)
                            )
                            Text(
                                text = if (playerErrorCode != null) {
                                    "YouTube ha restringido la reproducción integrada (código $playerErrorCode). Ábrelo directamente en YouTube en el minuto ${chapter.startFormatted}."
                                } else {
                                    "No se pudo cargar el reproductor integrado. Puedes abrir este capítulo directamente en YouTube."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            OutlinedButton(
                                onClick = {
                                    hasLoadError = false
                                    playerErrorCode = null
                                    reloadNonce++
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text("Reintentar")
                            }
                        }
                    } else {
                        key(chapter.id, reloadNonce) {
                            AndroidView(
                                modifier = Modifier.fillMaxSize(),
                                factory = { ctx ->
                                    WebView(ctx).apply {
                                        layoutParams = ViewGroup.LayoutParams(
                                            ViewGroup.LayoutParams.MATCH_PARENT,
                                            ViewGroup.LayoutParams.MATCH_PARENT
                                        )
                                        val webView = this
                                        CookieManager.getInstance().apply {
                                            setAcceptCookie(true)
                                            setAcceptThirdPartyCookies(webView, true)
                                        }
                                        settings.javaScriptEnabled = true
                                        settings.domStorageEnabled = true
                                        settings.mediaPlaybackRequiresUserGesture = false
                                        settings.javaScriptCanOpenWindowsAutomatically = true
                                        settings.loadWithOverviewMode = true
                                        settings.useWideViewPort = true
                                        settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                                        settings.cacheMode = WebSettings.LOAD_DEFAULT
                                        addJavascriptInterface(
                                            YouTubePlayerBridge { code ->
                                                playerErrorCode = code
                                                hasLoadError = true
                                            },
                                            "AndroidBridge"
                                        )
                                        webChromeClient = WebChromeClient()
                                        webViewClient = object : WebViewClient() {
                                            override fun shouldOverrideUrlLoading(
                                                view: WebView?,
                                                request: WebResourceRequest?
                                            ): Boolean {
                                                val url = request?.url?.toString().orEmpty()
                                                if (url.startsWith("https://www.youtube.com/embed/") ||
                                                    url.startsWith("https://accounts.google.com/") ||
                                                    url.startsWith(appOrigin)
                                                ) {
                                                    return false
                                                }
                                                if (url.startsWith("market://") || url.startsWith("intent://")) {
                                                    // Evita "Elemento no encontrado" en Play Store y abre el capítulo web/app
                                                    openChapterInExternalYouTube(ctx, chapter.watchUrl)
                                                    return true
                                                }
                                                if (url.startsWith("vnd.youtube:") ||
                                                    url.contains("youtube.com/watch") ||
                                                    url.startsWith("https://youtu.be/")
                                                ) {
                                                    val targetUrl = if (url.startsWith("vnd.youtube:")) {
                                                        chapter.watchUrl
                                                    } else {
                                                        url
                                                    }
                                                    openChapterInExternalYouTube(ctx, targetUrl)
                                                    return true
                                                }
                                                return false
                                            }

                                            override fun onReceivedError(
                                                view: WebView?,
                                                request: WebResourceRequest?,
                                                error: WebResourceError?
                                            ) {
                                                if (request?.isForMainFrame == true) {
                                                    hasLoadError = true
                                                }
                                            }
                                        }
                                        // Base URL con el identificador de la app como origen HTTPS válido (evita Error 153 de YouTube)
                                        loadDataWithBaseURL(
                                            "$appOrigin/",
                                            embedHtml,
                                            "text/html",
                                            "utf-8",
                                            null
                                        )
                                    }
                                },
                                onRelease = { webView ->
                                    webView.removeJavascriptInterface("AndroidBridge")
                                    webView.stopLoading()
                                    webView.destroy()
                                }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text("Cerrar")
                    }
                    Button(
                        onClick = {
                            openChapterInExternalYouTube(context, chapter.watchUrl)
                        },
                        modifier = Modifier
                            .weight(1.4f)
                            .height(48.dp)
                            .testTag("open_youtube_external_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text("Ver en YouTube")
                    }
                }
            }
        }
    }
}
