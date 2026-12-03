package com.itera.pam.p1.tugas

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
