package app.aether.desktop

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DesktopContent() {
    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFF000000)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterStart
    ) {
        Text(
            text = "AETHER Desktop",
            color = Color(0xFFFFFFFF),
            style = MaterialTheme.typography.h1
        )
        Text(
            text = "Compose Multiplatform • Linux",
            color = Color(0xFF9A9A9A),
            style = MaterialTheme.typography.body2
        )
    }
}

fun main() {
    androidx.compose.desktop.ui.startComposeApplication(DesktopContent)
}