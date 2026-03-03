package io.github.earldridgejazzedpineda.patchy

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LargeText(text: String) {
    Text(text, fontSize = 42.sp)
}

@Composable
fun MaxWidthButton(label: String, onClick: () -> Unit) {
    Button(onClick, Modifier.fillMaxWidth()) {
        Text(label)
    }
}

@Composable
fun ProfileIcon(profileColors: ProfileColors) {
    Box(Modifier
        .size(50.dp)
        .clip(CircleShape)
        .background(Brush.verticalGradient(listOf(
            profileColors.topColor,
            profileColors.bottomColor
        ))))
}

@Composable
fun GoToProfileScreenButton(
    label: String,
    changeDestination: (Destination) -> Unit
) {
    MaxWidthButton(label, onClick = { changeDestination(Destination.PROFILE) })
}