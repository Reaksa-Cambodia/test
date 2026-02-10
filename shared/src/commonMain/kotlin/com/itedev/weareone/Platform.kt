package com.itedev.weareone

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform