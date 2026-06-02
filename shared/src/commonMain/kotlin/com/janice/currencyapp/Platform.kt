package com.janice.currencyapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform