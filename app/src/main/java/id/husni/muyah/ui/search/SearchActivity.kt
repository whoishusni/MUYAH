/*
 * Created by Moh Husni Mubaraq
 * Copyright (c) 2021 . All rights reserved.
 * Last Modified, Please Refer to:
 * https://github.com/whoishusni/MUYAH/commits/main
 */

package id.husni.muyah.ui.search

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import id.husni.muyah.R
import id.husni.muyah.ui.components.CategoryBannerTopBar
import id.husni.muyah.ui.theme.MuyahTheme

class SearchActivity : ComponentActivity() {
    companion object {
        const val SEARCH_EXTRA = "searchExtra"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val extra = intent.getStringExtra(SEARCH_EXTRA)
        if (!extra.isNullOrEmpty()) {
            Toast.makeText(this, extra, Toast.LENGTH_SHORT).show()
        }

        setContent {
            MuyahTheme {
                SearchScreen(
                    onBackClick = { onBackPressedDispatcher.onBackPressed() }
                )
            }
        }
    }
}

@Composable
fun SearchScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val emptyComposition by rememberLottieComposition(LottieCompositionSpec.Asset("empty_data.json"))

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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            LottieAnimation(
                composition = emptyComposition,
                iterations = LottieConstants.IterateForever,
                modifier = Modifier.size(200.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchScreenPreview() {
    MuyahTheme {
        SearchScreen(onBackClick = {})
    }
}
