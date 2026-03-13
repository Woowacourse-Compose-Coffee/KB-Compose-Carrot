package com.example.composecarrot

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp

@Composable
fun FilterChip(
    chipTitle: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .height(45.3.dp)
            .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = RoundedCornerShape(66.dp)
            )
            .padding(start = 14.6.dp, end = 10.6.dp, top = 11.3.dp, bottom = 11.3.dp),
        horizontalArrangement = Arrangement.spacedBy(6.6.dp)

    ) {
        Text(
            text = chipTitle
        )
        Image(
            painter = painterResource(R.drawable.ic_direction_down),
            contentDescription = "정렬 드롭다운"
        )
    }
}

@Composable
@Preview(showBackground = true)
fun ResetButton(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .height(45.3.dp)
            .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = RoundedCornerShape(66.dp)
            )
            .padding(start = 14.6.dp, end = 10.6.dp, top = 11.3.dp, bottom = 11.3.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        Image(
            modifier = modifier.requiredSize(24.dp),
            painter = painterResource(R.drawable.ic_refresh),
            contentDescription = "필터 새로고침 버튼",
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun FilterChipsPreview(
    @PreviewParameter(FilterChipPreviewParameterProvider::class) chipTitle: String,
    ) {
    FilterChip(chipTitle)
}

private class FilterChipPreviewParameterProvider : PreviewParameterProvider<String> {
    override val values: Sequence<String> = sequenceOf(
        "가락 2동 외 59", "가격", "카테고리", "정확도순"
    )
}