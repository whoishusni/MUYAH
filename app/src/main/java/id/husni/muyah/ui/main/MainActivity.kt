/*
 * Created by Moh Husni Mubaraq
 * Copyright (c) 2021 . All rights reserved.
 * Last Modified, Please Refer to:
 * https://github.com/whoishusni/MUYAH/commits/main
 */

package id.husni.muyah.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import id.husni.muyah.R
import id.husni.muyah.ui.campus.CampusActivity
import id.husni.muyah.ui.hospital.HospitalActivity
import id.husni.muyah.ui.market.MarketActivity
import id.husni.muyah.ui.office.OfficeActivity
import id.husni.muyah.ui.search.SearchActivity
import id.husni.muyah.ui.theme.MainOrange
import id.husni.muyah.ui.theme.MuyahTheme
import id.husni.muyah.ui.theme.RubikFontFamily
import id.husni.muyah.ui.theme.SecondaryFontColor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MobileAds.initialize(this) {}

        setContent {
            MuyahTheme {
                MainScreen(
                    onSearchSubmit = { query ->
                        val intentSearch = Intent(this, SearchActivity::class.java).apply {
                            putExtra(SearchActivity.SEARCH_EXTRA, query)
                        }
                        startActivity(intentSearch)
                    },
                    onOfficeClick = { startActivity(Intent(this, OfficeActivity::class.java)) },
                    onCampusClick = { startActivity(Intent(this, CampusActivity::class.java)) },
                    onMarketClick = { startActivity(Intent(this, MarketActivity::class.java)) },
                    onHospitalClick = { startActivity(Intent(this, HospitalActivity::class.java)) }
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    onSearchSubmit: (String) -> Unit,
    onOfficeClick: () -> Unit,
    onCampusClick: () -> Unit,
    onMarketClick: () -> Unit,
    onHospitalClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(222.dp)
                .background(MainOrange)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 45.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.padding(top = 8.dp)) {
                        Text(
                            text = stringResource(id = R.string.greet_one),
                            color = Color.White,
                            fontSize = 25.sp,
                            fontFamily = RubikFontFamily
                        )
                        Text(
                            text = stringResource(id = R.string.greet_two),
                            color = Color.White,
                            fontSize = 18.sp,
                            fontFamily = RubikFontFamily
                        )
                    }
                    Image(
                        painter = painterResource(id = R.drawable.ic_carbon_user_avatar_filled),
                        contentDescription = stringResource(id = R.string.app_name),
                        modifier = Modifier.size(74.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = stringResource(id = R.string.search_word),
                    color = Color.White,
                    fontSize = 14.sp,
                    fontFamily = RubikFontFamily,
                    modifier = Modifier.padding(start = 4.dp, bottom = 5.dp)
                )

                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            text = stringResource(id = R.string.search),
                            fontFamily = RubikFontFamily,
                            fontSize = 14.sp
                        )
                    },
                    leadingIcon = {
                        IconButton(onClick = {
                            val trimmed = searchQuery.trim()
                            if (trimmed.isNotEmpty()) {
                                onSearchSubmit(trimmed)
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = stringResource(id = R.string.search)
                            )
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            val trimmed = searchQuery.trim()
                            if (trimmed.isNotEmpty()) {
                                onSearchSubmit(trimmed)
                            }
                        }
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(31.dp))

            Text(
                text = stringResource(id = R.string.adv),
                color = SecondaryFontColor,
                fontSize = 16.sp,
                fontFamily = RubikFontFamily
            )

            Spacer(modifier = Modifier.height(5.dp))

            AdBannerCard()

            Spacer(modifier = Modifier.height(31.dp))

            Text(
                text = stringResource(id = R.string.word_category),
                color = SecondaryFontColor,
                fontSize = 16.sp,
                fontFamily = RubikFontFamily
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CategoryCard(
                    title = stringResource(id = R.string.office),
                    iconRes = R.drawable.ic_office_table,
                    onClick = onOfficeClick,
                    modifier = Modifier.weight(1f)
                )
                CategoryCard(
                    title = stringResource(id = R.string.campus),
                    iconRes = R.drawable.ic_campus,
                    onClick = onCampusClick,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CategoryCard(
                    title = stringResource(id = R.string.market),
                    iconRes = R.drawable.ic_market,
                    onClick = onMarketClick,
                    modifier = Modifier.weight(1f)
                )
                CategoryCard(
                    title = stringResource(id = R.string.hospital),
                    iconRes = R.drawable.ic_hospital,
                    onClick = onHospitalClick,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun AdBannerCard(modifier: Modifier = Modifier) {
    val isInPreview = LocalInspectionMode.current
    val testAdUnitId = stringResource(id = R.string.test_ads)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(102.dp),
        shape = RoundedCornerShape(7.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        if (isInPreview) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "AdMob Banner (320x100)",
                    color = SecondaryFontColor,
                    fontFamily = RubikFontFamily
                )
            }
        } else {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { context ->
                    AdView(context).apply {
                        setAdSize(AdSize.LARGE_BANNER)
                        adUnitId = testAdUnitId
                        loadAd(AdRequest.Builder().build())
                    }
                }
            )
        }
    }
}

@Composable
private fun CategoryCard(
    title: String,
    @DrawableRes iconRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(84.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(7.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = title,
                tint = Color.Unspecified,
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                color = MainOrange,
                fontSize = 13.sp,
                fontFamily = RubikFontFamily,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainScreenPreview() {
    MuyahTheme {
        MainScreen(
            onSearchSubmit = {},
            onOfficeClick = {},
            onCampusClick = {},
            onMarketClick = {},
            onHospitalClick = {}
        )
    }
}
