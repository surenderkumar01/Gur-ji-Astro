package com.example.gurujiastro.core.presentation.uiCommponents

import androidx.compose.runtime.Composable


fun generateOtp(): String {
    return (100000..999999).random().toString()
}