package com.snowpm.app.news.utils

interface Notifier {
    fun showNotification(title: String, message: String)
    fun scheduleNotification(title: String, message: String, delayMillis: Long)
}