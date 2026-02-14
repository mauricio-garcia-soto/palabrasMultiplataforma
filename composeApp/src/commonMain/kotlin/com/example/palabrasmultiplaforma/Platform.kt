package com.example.palabrasmultiplaforma

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform