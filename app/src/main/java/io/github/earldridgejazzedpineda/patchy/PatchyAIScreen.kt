package io.github.earldridgejazzedpineda.patchy

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AIViewModel : ViewModel() {
    private val _credits = MutableStateFlow(20)
    val credits = _credits.asStateFlow()

    init {
        _credits.value = 20
    }

    fun useCredit() {
        viewModelScope.launch {
            _credits.value--
            assert(_credits.value >= 0)
        }
    }
}

@Composable
fun PatchyAIScreen(aiViewModel: AIViewModel, changeDestination: (Destination) -> Unit) {
    Column(
        Modifier.fillMaxHeight().padding(10.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val credits by aiViewModel.credits.collectAsStateWithLifecycle()

        LargeText("Patchy AI")
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            var prompt by remember { mutableStateOf("") }
            TextField(
                modifier = Modifier.weight(1f),
                value = prompt,
                onValueChange = { prompt = it },
                placeholder = { Text("Prompt") }
            )
            IconButton(onClick = {
                if (prompt.isNotEmpty()) {
                    prompt = ""
                    aiViewModel.useCredit()
                }
            }) {
                Icon(Icons.Default.Send, contentDescription = "Send prompt")
            }
        }
        Spacer(Modifier.height(10.dp))
        Text("You have $credits/20 daily credits remaining", textAlign = TextAlign.Center)
        GoToProfileScreenButton("Get more with Plus", changeDestination)
    }
}