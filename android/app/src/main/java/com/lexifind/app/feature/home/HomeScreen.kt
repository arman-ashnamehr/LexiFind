package com.lexifind.app.feature.home

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.lexifind.app.core.designsystem.LexiFindTheme
import com.lexifind.app.core.designsystem.LexiFindSpacing

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Hello Android!",
        modifier = modifier.padding(LexiFindSpacing.large),
        style = MaterialTheme.typography.headlineSmall
    )
}

@Preview(name = "Home · Light", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
private fun HomeScreenLightPreview() {
    LexiFindTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            HomeScreen()
        }
    }
}

@Preview(name = "Home · Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun HomeScreenDarkPreview() {
    LexiFindTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            HomeScreen()
        }
    }
}
