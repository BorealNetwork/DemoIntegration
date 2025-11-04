package com.borealnetwork.demointegration

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform