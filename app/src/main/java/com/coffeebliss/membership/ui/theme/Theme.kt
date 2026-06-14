package com.coffeebliss.membership.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = CoffeeGreen,
    onPrimary = Cream,
    secondary = CoffeeBrown,
    onSecondary = Cream,
    tertiary = Gold,
    background = Cream,
    onBackground = TextDark,
    surface = Cream,
    onSurface = TextDark
)

@Composable
fun CoffeeBlissTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Untuk kesederhanaan, aplikasi menggunakan skema warna terang
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}