package com.example.mengmengda.feature.auth.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import com.example.mengmengda.core.ui.components.AppButton
import com.example.mengmengda.core.ui.components.AppText
import com.example.mengmengda.core.ui.components.AppTextField
import com.example.mengmengda.core.ui.theme.AppTheme
import com.example.mengmengda.core.ui.theme.LocalAppTypography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AuthScreen(
    uiState: AuthUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(16.dp),
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(contentPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        AppText(text = "登录")

        AppTextField(
            value = uiState.email,
            onValueChange = onEmailChange,
            label = { AppText("邮箱", style = LocalAppTypography.current.labelMedium) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
        )

        AppTextField(
            value = uiState.password,
            onValueChange = onPasswordChange,
            label = { AppText("密码", style = LocalAppTypography.current.labelMedium) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
        )

        AppButton(
            onClick = onLoginClick,
            enabled = !uiState.isLoading,
        ) {
            AppText(
                text = if (uiState.isLoading) "登录中..." else "登录",
                color = Color.White,
            )
        }

        uiState.errorMessage?.let { AppText(text = "错误：$it") }
        uiState.token?.let { AppText(text = "Token：$it") }
        AppText(text = "测试账号：email=`eve.holt@reqres.in` password=`cityslicka`")
    }
}

@Preview(showBackground = true)
@Composable
private fun AuthScreenPreview() {
    AppTheme {
        AuthScreen(
            uiState = AuthUiState(email = "eve.holt@reqres.in", password = "cityslicka"),
            onEmailChange = {},
            onPasswordChange = {},
            onLoginClick = {},
        )
    }
}

