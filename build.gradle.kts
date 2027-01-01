plugins {
    id("dev.brahmkshatriya.echo.wasm") version "1.1.1"
}

echoExtensionRepo {
    packageId = "dev.brahmkshatriya.echo.extension.echo_lyrics_netease"
    version = "1.1.1"
    versionCode = 2
    minEchoVersion = "0.1.0"
    author("ram22002", "https://github.com/ram22002")
    repoUrl = "https://github.com/ram22002/Echo-Lyrics-NetEase"
    license = "GPL-3.0"

    extension("echo_lyrics_netease") {
        name = "NetEase Cloud Music"
        description = "NetEase Cloud Music lyrics with word level YRC timing and translations."
        icon = "icon.png"
        tags("lyrics")

        permissions {
            http("music.163.com")
        }
    }
}
