package io.github.earldridgejazzedpineda.patchy

import android.content.Context
import androidx.compose.ui.graphics.Color
import java.time.LocalDate

data class Account(
    val userName: String,
    val displayName: String,
    val profileColors: ProfileColors
)

data class ProfileColors(
    val topColor: Color,
    val bottomColor: Color
)

data class Post(
    val postId: Int,
    val account: Account,
    val text: String,
    val postedDate: LocalDate,
    val isAd: Boolean,
    val isPatchyPlusAd: Boolean = false
)

fun generateAccount(context: Context): Account {
    val words = context.assets.open("words.txt").bufferedReader().use {
        it.readLines()
    }

    val userName = "${words.random()}_${words.random()}".lowercase()
    val displayName = userName.split("_").joinToString(" ", transform = String::capitalize)
    val profileColors = generateProfileColors()

    return Account(userName, displayName, profileColors)
}

fun generateProfileColors(): ProfileColors =
    ProfileColors(
        topColor = Color(
            (0..255).random(),
            (0..255).random(),
            (0..255).random(),
            255
        ),
        bottomColor = Color(
            (0..255).random(),
            (0..255).random(),
            (0..255).random(),
            255
        ),
    )

fun generatePost(context: Context, isAd: Boolean = false): Post {
    val words = context.assets.open("words.txt").bufferedReader().use {
        it.readLines()
    }

    val postId = (1..100).random()
    val account = generateAccount(context)
    var text = words.random().capitalize()
    repeat(4) {
        text += " ${words.random()}"
    }

    val randomDateEnd = LocalDate.now()
    val randomDateStart = randomDateEnd.minusMonths(1)
    val postedDate = LocalDate.ofEpochDay((randomDateStart.toEpochDay()..randomDateEnd.toEpochDay()).random())

    return Post(postId, account, text, postedDate, isAd)
}

fun generateSharingUrl(post: Post): String =
    "https://patchy.com/post/${post.postId}?tracking=${(1..100).random()}"

fun userHasPlus(): Boolean = false
fun showAds(): Boolean = !userHasPlus()
fun showPlusPromo(): Boolean = !userHasPlus()

fun getPosts(context: Context): List<Post> {
    val posts = mutableListOf<Post>()
    val numberOfPlusAds = if (showAds() && showPlusPromo()) 1 else 0
    val numberOfAds = if (showAds()) 10 else 0

    val patchyPlusAd = Post(
        postId = (1..100).random(),
        Account(
            userName = "patchy",
            displayName = "Patchy",
            ProfileColors(Color.Blue, Color.White)
        ),
    text = "Subscribe to Patchy Plus to stop getting ads in your feed!",
    postedDate = LocalDate.now(),
    isAd = true,
    isPatchyPlusAd = true
    )

    repeat(50 - numberOfAds) {
        posts.add(generatePost(context))
    }
    repeat(numberOfAds - numberOfPlusAds) {
        posts.add((0..posts.size).random(), generatePost(context, isAd = true))
    }
    repeat(numberOfPlusAds) {
        posts.add((0..posts.size).random(), patchyPlusAd)
    }

    return posts
}