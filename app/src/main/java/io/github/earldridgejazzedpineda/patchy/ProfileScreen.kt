package io.github.earldridgejazzedpineda.patchy

import android.app.Application
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val _account = MutableStateFlow(Account(
        userName = "",
        displayName = "",
        ProfileColors(
            topColor = Color.Black,
            bottomColor = Color.Black)
    ))
    val account = _account.asStateFlow()

    init {
        _account.value = generateAccount(getApplication())
    }
}

@Composable
fun ProfileScreen(profileViewModel: ProfileViewModel) {
    Column {
        val account by profileViewModel.account.collectAsStateWithLifecycle()

        Row(Modifier.padding(10.dp)) {
            ProfileIcon(account.profileColors)
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(account.displayName, fontWeight = FontWeight.Bold)
                Text("@${account.userName}")
            }
        }
        HorizontalDivider()
        Column(Modifier.padding(10.dp)) {
            LargeText("Patchy Plus")
            Text("""
                A Patchy Plus subscription will give you:
                * No ads
                * More Patchy AI credits
                * And much more
            """.trimIndent())
            SubscribeToPlusButton()
        }
    }
}

@Composable
fun SubscribeToPlusButton() {
    MaxWidthButton("Subscribe ($9.99/month)", onClick = { })
}