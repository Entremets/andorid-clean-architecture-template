package com.example.mengmengda.core.ui.components

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.example.mengmengda.core.ui.theme.LocalAppColors
import com.example.mengmengda.core.ui.theme.LocalAppTypography

/**
 * 自定义文本组件，使用设计系统颜色与排版。
 */
@Composable
fun AppText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalAppTypography.current.bodyLarge,
    color: Color = LocalAppColors.current.textPrimary,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
) {
    BasicText(
        text = text,
        modifier = modifier,
        style = style.copy(color = color).let { s ->
            if (textAlign != null) s.copy(textAlign = textAlign) else s
        },
        overflow = overflow,
        maxLines = maxLines,
    )
}
