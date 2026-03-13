package com.example.composecarrot

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ItemCards (cardMetas: List<CardMeta>) {
    LazyColumn {
        items(cardMetas) { cardMeta ->
            ItemCard(cardMeta = cardMeta)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ItemCardsPreview() {
    val sampleCardMeta = listOf(
        CardMeta(
            title = "산산기어 스웻집업(마지막 가격)",
            location = "위례동",
            distance = "3.4km",
            agoTime = 15,
            price = 70000,
            favoriteCount = 5
        ),
        CardMeta(
            title = "산산기어 스웻집업(마지막 가격)",
            location = "위례동",
            distance = "3.4km",
            agoTime = 15,
            price = 70000,
            favoriteCount = 5
        ),
        CardMeta(
            title = "산산기어 스웻집업(마지막 가격)",
            location = "위례동",
            distance = "3.4km",
            agoTime = 15,
            price = 70000,
            favoriteCount = 5
        ),
        CardMeta(
            title = "산산기어 스웻집업(마지막 가격)",
            location = "위례동",
            distance = "3.4km",
            agoTime = 15,
            price = 70000,
            favoriteCount = 5
        ),
        CardMeta(
            title = "산산기어 스웻집업(마지막 가격)",
            location = "위례동",
            distance = "3.4km",
            agoTime = 15,
            price = 70000,
            favoriteCount = 5
        ),
        CardMeta(
            title = "산산기어 스웻집업(마지막 가격)",
            location = "위례동",
            distance = "3.4km",
            agoTime = 15,
            price = 70000,
            favoriteCount = 5
        ),
    )
    ItemCards(cardMetas = sampleCardMeta)
}