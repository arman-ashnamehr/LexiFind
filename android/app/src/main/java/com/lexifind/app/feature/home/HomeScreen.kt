package com.lexifind.app.feature.home

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.lexifind.app.core.designsystem.LexiFindTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Hello Android!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    LexiFindTheme {
        HomeScreen()
    }
}
