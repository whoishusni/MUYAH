package id.husni.muyah.ui.components

import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.husni.muyah.R
import id.husni.muyah.ui.theme.BorderWarm
import id.husni.muyah.ui.theme.MainOrange
import id.husni.muyah.ui.theme.MuyahTheme
import id.husni.muyah.ui.theme.OrangeSoftTint
import id.husni.muyah.ui.theme.RubikFontFamily
import id.husni.muyah.ui.theme.SecondaryFontColor
import id.husni.muyah.ui.theme.SurfaceInset
import id.husni.muyah.ui.theme.SurfaceWhite
import id.husni.muyah.ui.theme.TextPrimary
import java.util.Locale

data class DictionaryEntry(
    val id: Int,
    val word: String,
    val meaning: String,
    val example: String,
    val exampleMeaning: String,
    val category: String? = null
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
    modifier: Modifier = Modifier,
    subtitle: String? = null
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(176.dp)
            .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
    ) {
        Image(
            painter = painterResource(id = backgroundRes),
            contentDescription = title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.25f),
                            Color.Black.copy(alpha = 0.72f)
                        )
                    )
                )
        )
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(start = 12.dp, top = 8.dp)
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.Black.copy(alpha = 0.35f))
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Kembali",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = RubikFontFamily
            )
            if (!subtitle.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 13.sp,
                    fontFamily = RubikFontFamily
                )
            }
        }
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
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, BorderWarm),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = entry.word,
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = RubikFontFamily
                    )
                    if (!entry.category.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = OrangeSoftTint
                        ) {
                            Text(
                                text = entry.category,
                                color = MainOrange,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                fontFamily = RubikFontFamily,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = entry.meaning,
                    color = TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = RubikFontFamily,
                    textAlign = TextAlign.End
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(SurfaceInset)
                    .padding(12.dp)
            ) {
                Text(
                    text = entry.example,
                    color = TextPrimary,
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    fontFamily = RubikFontFamily
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = entry.exampleMeaning,
                    color = SecondaryFontColor,
                    fontSize = 13.sp,
                    fontStyle = FontStyle.Italic,
                    fontFamily = RubikFontFamily
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = OrangeSoftTint,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onSpeakClick(entry.meaning) }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = stringResource(id = R.string.image_sound),
                            tint = MainOrange,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Dengarkan",
                            color = MainOrange,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            fontFamily = RubikFontFamily
                        )
                    }
                }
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
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CategoryBannerTopBar(
                title = title,
                backgroundRes = bannerRes,
                subtitle = if (!isLoading) "${entries.size} kosakata" else null,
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
                contentPadding = PaddingValues(vertical = 10.dp),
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

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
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
                    meaning = "الجَامِعَةُ",
                    example = "أَذْهَبُ إِلَى الجَامِعَةِ كُلَّ صَبَاحٍ",
                    exampleMeaning = "Saya pergi ke kampus setiap pagi"
                ),
                DictionaryEntry(
                    id = 2,
                    word = "Dosen",
                    meaning = "المُحَاضِرُ",
                    example = "المُحَاضِرُ يَشْرَحُ الدَّرْسَ",
                    exampleMeaning = "Dosen sedang menjelaskan pelajaran"
                )
            ),
            isLoading = false,
            onBackClick = {},
            onSpeakClick = {}
        )
    }
}
