package com.example.composecarrot

data class CardMeta(
    val title: String,
    val location: String,
    val distance: String,
    val agoTime: Int = 0,
    val price: Int,
    val favoriteCount: Int = 0
)