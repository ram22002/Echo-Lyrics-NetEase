package dev.brahmkshatriya.echo.extension

import dev.brahmkshatriya.echo.Extension
import dev.brahmkshatriya.echo.dsl.extension
import dev.brahmkshatriya.echo.models.toFeedPage

/**
 * Echo Wasm entry point for NetEase Cloud Music.
 */
@Extension("echo_lyrics_netease")
val echo_lyrics_netease = extension {
    val translations by settings.switch(
        key = NetEaseSource.KEY_TRANSLATIONS,
        title = "Merge translations",
        default = false,
        summary = "Append the NetEase translation below each line.",
    )
    val romanization by settings.switch(
        key = NetEaseSource.KEY_ROMANIZATION,
        title = "Merge romanization",
        default = false,
        summary = "Append the romanized text below each line when NetEase provides it.",
    )
    val lyricsSettings = LyricsSettings(
        strings = emptyMap(),
        booleans = mapOf(NetEaseSource.KEY_TRANSLATIONS to { translations.value }, NetEaseSource.KEY_ROMANIZATION to { romanization.value }),
        ints = emptyMap(),
    )
    val source: LyricsSource = NetEaseSource()

    lyrics {
        forTrack { track, _ ->
            source.search(http, track, lyricsSettings).toFeedPage()
        }
        load { lyrics ->
            val loaded = source.load(http, lyrics, lyricsSettings)
            if (loaded.content == null) throw LyricsException("No lyrics available for this candidate")
            loaded
        }
    }
}
