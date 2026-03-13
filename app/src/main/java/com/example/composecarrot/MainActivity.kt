package com.example.composecarrot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composecarrot.ui.theme.ComposeCarrotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeCarrotTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val sampleCardMeta = listOf(
        CardMeta(
            "산산기어 스웻집업",
            "위례동",
            "3.4km",
            15,
            70000,
            5
        ),
        CardMeta(
            "애플워치 8",
            "중계동",
            "1.2km",
            60,
            350000,
            12
        ),
        CardMeta(
            "빈티지 카메라",
            "상계동",
            "500m",
            5,
            50000,
            0
        ),
        CardMeta(
            "캠핑 의자 세트",
            "잠실동",
            "2.1km",
            120,
            25000,
            3
        ),
        CardMeta(
            "닌텐도 스위치 OLED",
            "가락동",
            "800m",
            30,
            280000,
            8
        ),
        CardMeta(
            "나이키 운동화 260",
            "문정동",
            "4.2km",
            45,
            90000,
            2
        )
    )
    val filterChipNames = listOf(
        "가락2동 외 59", "가격", "카테고리", "정확도 순"
    )
    Column(modifier = modifier.fillMaxSize().padding(vertical = 43.dp, horizontal = 16.dp)) {

        Header()

        Row(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 8.dp
            )
        ) {
            filterChipNames.forEach {
                FilterChip(chipTitle = it)
            }
        }

        ItemCards(
            cardMetas = sampleCardMeta,
        )
    }
}

@Preview(showBackground = true, widthDp = 500)
@Composable
fun MainScreenPreview() {
    MainScreen()
}