package io.github.earldridgejazzedpineda.patchy

import android.app.Application
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class PostViewModel(application: Application) : AndroidViewModel(application) {
    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts = _posts.asStateFlow()

    init {
        _posts.value = getPosts(getApplication())
    }
}

@Composable
fun PostFeed(
    postViewModel: PostViewModel,
    changeDestination: (Destination) -> Unit
) {
    val posts by postViewModel.posts.collectAsStateWithLifecycle()

    LazyColumn {
        items(posts) { postData ->
            Post(postData, changeDestination)
        }
    }
}

@Composable
fun Post(postData: Post, changeDestination: (Destination) -> Unit) {
    Column(Modifier.padding(10.dp)) {
        Row {
            ProfileIcon(postData.account.profileColors)
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(postData.account.displayName, fontWeight = FontWeight.Bold)
                Text("@${postData.account.userName}")
            }
            if (postData.isAd) AdBadge() else PatchyAIButton(changeDestination)
        }
        Spacer(Modifier.height(10.dp))
        Text(postData.text, fontSize = 21.sp)
        Spacer(Modifier.height(10.dp))
        if (postData.isAd) {
            if (postData.isPatchyPlusAd) {
                GoToProfileScreenButton("Subscribe", changeDestination)
            } else {
                AdWebsiteButton()
            }
        } else {
            Row(verticalAlignment = Alignment.Bottom) {
                Text("Posted on ${postData.postedDate}", Modifier.weight(1f))
                ShareButton(generateSharingUrl(postData))
            }
        }
    }
    HorizontalDivider()
}

@Composable
fun PatchyAIButton(
    changeDestination: (Destination) -> Unit
) {
    IconButton(onClick = { changeDestination(Destination.PATCHY_AI) }) {
        Icon(Icons.Default.Star, contentDescription = "Patchy AI")
    }
}

@Composable
fun AdBadge() {
    Text("Ad", Modifier
        .clip(RoundedCornerShape(5.dp))
        .background(Color.Yellow)
        .padding(5.dp),
        color = Color.Black
    )
}

@Composable
fun ShareButton(sharingUrl: String) {
    val clipboardManager = LocalClipboardManager.current

    IconButton(onClick = {
        clipboardManager.setText(AnnotatedString(sharingUrl))
    }) {
        Icon(Icons.Default.Share, contentDescription = "Share")
    }
}

@Composable
fun AdWebsiteButton() {
    MaxWidthButton("Buy now", onClick = { })
}