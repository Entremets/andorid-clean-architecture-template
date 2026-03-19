package com.example.mengmengda.feature.home.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mengmengda.core.ui.components.AppText
import com.example.mengmengda.core.ui.theme.AppTheme

@Composable
fun DetailScreen(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(16.dp),
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(contentPadding),
    ) {
        AppText(text = "详情页")
        AppText(text = "这是从首页跳转过来的详情内容。")
    }
}

@Preview(showBackground = true)
@Composable
private fun DetailScreenPreview() {
    AppTheme {
        DetailScreen()
    }
}
