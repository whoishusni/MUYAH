/*
 * Created by Moh Husni Mubaraq
 * Copyright (c) 2021 . All rights reserved.
 * Last Modified, Please Refer to:
 * https://github.com/whoishusni/MUYAH/commits/main
 */

package id.husni.muyah.ui.search

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import id.husni.muyah.R
import id.husni.muyah.data.source.local.database.SearchWordResult
import id.husni.muyah.ui.components.CategoryBannerTopBar
import id.husni.muyah.ui.components.DictionaryEntry
import id.husni.muyah.ui.components.DictionaryItemCard
import id.husni.muyah.ui.components.rememberArabicTts
import id.husni.muyah.ui.theme.MainOrange
import id.husni.muyah.ui.theme.MuyahTheme
import id.husni.muyah.ui.theme.RubikFontFamily
import id.husni.muyah.ui.theme.SecondaryFontColor
import org.koin.androidx.compose.koinViewModel

class SearchActivity : ComponentActivity() {
    companion object {
        const val SEARCH_EXTRA = "searchExtra"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val initialQuery = intent.getStringExtra(SEARCH_EXTRA).orEmpty()

        setContent {
            MuyahTheme {
                val viewModel: SearchViewModel = koinViewModel()
                val uiState by viewModel.uiState.collectAsState()
                val speak = rememberArabicTts()

                LaunchedEffect(initialQuery) {
                    viewModel.search(initialQuery)
                }

                SearchScreen(
                    query = uiState.query,
                    results = uiState.results,
                    isLoading = uiState.isLoading,
                    onQueryChange = viewModel::search,
                    onBackClick = { onBackPressedDispatcher.onBackPressed() },
                    onSpeakClick = speak
                )
            }
        }
    }
}

@Composable
fun SearchScreen(
    query: String,
    results: List<SearchWordResult>,
    isLoading: Boolean,
    onQueryChange: (String) -> Unit,
    onBackClick: () -> Unit,
    onSpeakClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val emptyComposition by rememberLottieComposition(LottieCompositionSpec.Asset("empty_data.json"))
    val keyboardController = LocalSoftwareKeyboardController.current

    Scaffold(
        modifier = modifier,
        topBar = {
            CategoryBannerTopBar(
                title = stringResource(id = R.string.result),
                backgroundRes = R.drawable.bg_search,
                onBackClick = onBackClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.search),
                        fontFamily = RubikFontFamily,
                        fontSize = 14.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = stringResource(id = R.string.search)
                    )
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "Clear"
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MainOrange,
                    cursorColor = MainOrange
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        onQueryChange(query)
                        keyboardController?.hide()
                    }
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when {
                    isLoading -> {
                        CircularProgressIndicator(
                            color = MainOrange,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    results.isEmpty() -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            LottieAnimation(
                                composition = emptyComposition,
                                iterations = LottieConstants.IterateForever,
                                modifier = Modifier.size(200.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (query.isBlank()) {
                                    "Masukkan kata bahasa Indonesia"
                                } else {
                                    "Kata \"$query\" tidak ditemukan"
                                },
                                color = SecondaryFontColor,
                                fontSize = 14.sp,
                                fontFamily = RubikFontFamily
                            )
                        }
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(vertical = 7.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            items(
                                items = results,
                                key = { "${it.category}_${it.id}" }
                            ) { result ->
                                DictionaryItemCard(
                                    entry = DictionaryEntry(
                                        id = result.id,
                                        word = result.word,
                                        meaning = result.meaning,
                                        example = result.example,
                                        exampleMeaning = result.exampleMeaning
                                    ),
                                    onSpeakClick = onSpeakClick
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchScreenPreview() {
    MuyahTheme {
        SearchScreen(
            query = "Amplop",
            results = listOf(
                SearchWordResult(
                    id = 1,
                    word = "Amplop",
                    meaning = "ظَرفٌ",
                    example = "أَنَا أَخُذُ الظَّرفَ",
                    exampleMeaning = "Saya mengambil sebuah Amplop",
                    category = "Kantor"
                )
            ),
            isLoading = false,
            onQueryChange = {},
            onBackClick = {},
            onSpeakClick = {}
        )
    }
}
