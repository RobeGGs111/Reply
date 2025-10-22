package com.example.reply.ui.utils

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

// Tipo de navegación según tamaño
enum class ReplyNavigationType {
    BOTTOM_NAVIGATION,
    NAVIGATION_RAIL,
    PERMANENT_NAVIGATION_DRAWER
}

// Tipo de contenido según tamaño
enum class ReplyContentType {
    LIST_ONLY,
    LIST_AND_DETAIL
}

fun getNavigationType(windowSize: WindowWidthSizeClass): ReplyNavigationType =
    when (windowSize) {
        WindowWidthSizeClass.Compact -> ReplyNavigationType.BOTTOM_NAVIGATION
        WindowWidthSizeClass.Medium -> ReplyNavigationType.NAVIGATION_RAIL
        WindowWidthSizeClass.Expanded -> ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
        else -> ReplyNavigationType.BOTTOM_NAVIGATION
    }

fun getContentType(windowSize: WindowWidthSizeClass): ReplyContentType =
    when (windowSize) {
        WindowWidthSizeClass.Expanded -> ReplyContentType.LIST_AND_DETAIL
        else -> ReplyContentType.LIST_ONLY
    }
