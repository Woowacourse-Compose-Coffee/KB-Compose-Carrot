package com.example.composecarrot

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
@Preview(showBackground = true)
fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(237.3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        UserLocation()
        Tools()
    }
}


@Composable
@Preview(showBackground = true)
fun UserLocation() {
    Row(
        modifier = Modifier.clickable {},
        horizontalArrangement = Arrangement.spacedBy(2.6.dp),
        verticalAlignment = Alignment.CenterVertically

    ) {
        Text(
            text = "가락 2동",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        Image(
            painter = painterResource(id = R.drawable.ic_direction_down),
            contentDescription = "지역 설정 버튼"
        )
    }
}

@Composable
@Preview(showBackground = true)
fun Tools() {
    Row(horizontalArrangement = Arrangement.spacedBy(10.5.dp)) {
        Search()
        Menu()
        Notification()
    }
}

@Composable
@Preview(showBackground = true)
fun Search() {
    Image(
        painter = painterResource(id = R.drawable.ic_search),
        contentDescription = "검색 버튼"
    )
}

@Composable
@Preview(showBackground = true)
fun Menu() {
    Image(
        painter = painterResource(id = R.drawable.ic_menu_hamburger),
        contentDescription = "메뉴 버튼"
    )
}

@Composable
@Preview(showBackground = true)
fun Notification() {
    Image(
        painter = painterResource(id = R.drawable.ic_notification),
        contentDescription = "알림 버튼",
        modifier = Modifier.padding(4.2.dp)
    )
}

