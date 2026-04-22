package com.mio.miovideostreammultiplatform

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform