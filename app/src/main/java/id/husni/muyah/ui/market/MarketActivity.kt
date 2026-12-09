/*
 * Created by Moh Husni Mubaraq
 * Copyright (c) 2021 . All rights reserved.
 * Last Modified, Please Refer to:
 * https://github.com/whoishusni/MUYAH/commits/main
 */

package id.husni.muyah.ui.market

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.res.stringResource
import id.husni.muyah.R
import id.husni.muyah.ui.components.CategoryDictionaryScreen
import id.husni.muyah.ui.components.DictionaryEntry
import id.husni.muyah.ui.components.rememberArabicTts
import id.husni.muyah.ui.theme.MuyahTheme
import id.husni.muyah.utils.AddDataHelper
import org.koin.androidx.compose.koinViewModel

class MarketActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MuyahTheme {
                val viewModel: MarketViewModel = koinViewModel()
                val items by viewModel.getAllMarket().observeAsState()
                val speak = rememberArabicTts()

                LaunchedEffect(Unit) {
                    viewModel.insertMarket(AddDataHelper.addMarket())
                }

                CategoryDictionaryScreen(
                    title = stringResource(id = R.string.market),
                    bannerRes = R.drawable.bg_market,
                    entries = items.orEmpty().map {
                        DictionaryEntry(it.id, it.word, it.meaning, it.example, it.exampleMeaning)
                    },
                    isLoading = items == null,
                    onBackClick = { onBackPressedDispatcher.onBackPressed() },
                    onSpeakClick = speak
                )
            }
        }
    }
}
