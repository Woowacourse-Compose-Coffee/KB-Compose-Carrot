package com.example.composecarrot

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@SuppressLint("DefaultLocale")
@Composable
fun ItemCard(
    cardMeta: CardMeta,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { },
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                modifier = Modifier
                    .size(108.dp)
                    .clip(RoundedCornerShape(8.dp)),
                painter = painterResource(R.drawable.img_list_home_1),
                contentDescription = cardMeta.title
            )

            Spacer(Modifier.width(17.dp))

            Column(
                modifier = Modifier,
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                Text(
                    text = cardMeta.title,
                    fontSize = 17.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_location),
                        contentDescription = "사용자와의 위치"
                    )
                    Text(
                        text = cardMeta.distance,
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "·",
                        color = Color.Gray
                    )
                    Text(
                        text = cardMeta.location,
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "·",
                        color = Color.Gray
                    )
                    Text(
                        text = cardMeta.agoTime.toString(),
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                }
                Text(
                    text = "${String.format("%,d", cardMeta.price)}원",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Image(
            modifier = Modifier.align(Alignment.TopEnd),
            painter = painterResource(R.drawable.ic_menu_kebab_gray),
            contentDescription = "상세 버튼"
        )

        Row(
            modifier = Modifier.align(Alignment.BottomEnd),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.ic_favorite),
                contentDescription = "좋아요"
            )
            Text(
                text = cardMeta.favoriteCount.toString(),
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}

@Preview(
    showBackground = true,
    widthDp = 412
)
@Composable
private fun ItemCardPreview() {
    ItemCard(
        cardMeta = CardMeta(
            title = "산산기어 스웻집업(마지막가격)",
            location = "위례동",
            distance = "3.4km",
            agoTime = 15,
            price = 70000,
            favoriteCount = 0
        )
    )
}