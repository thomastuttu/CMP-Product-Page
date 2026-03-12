package com.sample.kmpproject

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform