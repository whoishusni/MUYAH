package id.husni.muyah.ui.components

import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.husni.muyah.R
import id.husni.muyah.ui.theme.MainOrange
import id.husni.muyah.ui.theme.MuyahTheme
import id.husni.muyah.ui.theme.RubikFontFamily
import java.util.Locale

data class DictionaryEntry(
    val id: Int,
    val word: String,
    val meaning: String,
    val example: String,
    val exampleMeaning: String
)

/**
 * Manages a lifecycle-aware [TextToSpeech] instance configured for Arabic (`ar-SA`) playback.
 */
@Composable
fun rememberArabicTts(): (String) -> Unit {
    val context = LocalContext.current
    var isReady by remember { mutableStateOf(false) }
    var ttsInstance by remember { mutableStateOf<TextToSpeech?>(null) }

    DisposableEffect(context) {
        lateinit var tts: TextToSpeech
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts.setLanguage(Locale.forLanguageTag("ar-SA"))
                if (result == TextToSpeech.LANG_NOT_SUPPORTED || result == TextToSpeech.LANG_MISSING_DATA) {
                    Toast.makeText(
                        context,
                        context.getString(R.string.error_lang),
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    isReady = true
                }
            }
        }
        ttsInstance = tts
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    return { text ->
        if (isReady) {
            ttsInstance?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        } else {
            Toast.makeText(
                context,
                context.getString(R.string.error_lang),
                Toast.LENGTH_LONG
            ).show()
        }
    }
}

@Composable
fun CategoryBannerTopBar(
    title: String,
    @DrawableRes backgroundRes: Int,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(166.dp)
    ) {
        Image(
            painter = painterResource(id = backgroundRes),
            contentDescription = title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(8.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }
        Text(
            text = title,
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = RubikFontFamily,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun DictionaryItemCard(
    entry: DictionaryEntry,
    onSpeakClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 7.dp),
        shape = RoundedCornerShape(7.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 7.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(7.dp)
        ) {
            Text(
                text = entry.word,
                color = Color.Black,
                fontSize = 18.sp,
                fontFamily = RubikFontFamily,
                modifier = Modifier.padding(bottom = 7.dp)
            )
            Text(
                text = entry.meaning,
                color = Color.Black,
                fontSize = 18.sp,
                fontFamily = RubikFontFamily,
                modifier = Modifier.padding(bottom = 7.dp)
            )
            Text(
                text = entry.example,
                color = Color.Black,
                fontSize = 16.sp,
                fontFamily = RubikFontFamily,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(bottom = 7.dp)
            )
            Text(
                text = entry.exampleMeaning,
                color = Color.Black,
                fontSize = 16.sp,
                fontStyle = FontStyle.Italic,
                fontFamily = RubikFontFamily,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            IconButton(
                onClick = { onSpeakClick(entry.meaning) },
                modifier = Modifier.align(Alignment.End)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_akar_icons_sound_on),
                    contentDescription = stringResource(id = R.string.image_sound),
                    tint = Color.Unspecified
                )
            }
        }
    }
}

@Composable
fun CategoryDictionaryScreen(
    title: String,
    @DrawableRes bannerRes: Int,
    entries: List<DictionaryEntry>,
    isLoading: Boolean,
    onBackClick: () -> Unit,
    onSpeakClick: (String) -> Unit
) {
    Scaffold(
        topBar = {
            CategoryBannerTopBar(
                title = title,
                backgroundRes = bannerRes,
                onBackClick = onBackClick
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 7.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                items(entries, key = { it.id }) { entry ->
                    DictionaryItemCard(
                        entry = entry,
                        onSpeakClick = onSpeakClick
                    )
                }
            }
            if (isLoading) {
                CircularProgressIndicator(
                    color = MainOrange,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CategoryDictionaryScreenPreview() {
    MuyahTheme {
        CategoryDictionaryScreen(
            title = "Kampus",
            bannerRes = R.drawable.bg_campus,
            entries = listOf(
                DictionaryEntry(
                    id = 1,
                    word = "Kampus",
                    meaning = "الجامعة",
                    example = "أذهب إلى الجامعة كل صباح",
                    exampleMeaning = "Saya pergi ke kampus setiap pagi"
                )
            ),
            isLoading = false,
            onBackClick = {},
            onSpeakClick = {}
        )
    }
}
