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
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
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
import id.husni.muyah.ui.theme.BorderWarm
import id.husni.muyah.ui.theme.MainOrange
import id.husni.muyah.ui.theme.MuyahTheme
import id.husni.muyah.ui.theme.OrangeSoftTint
import id.husni.muyah.ui.theme.RubikFontFamily
import id.husni.muyah.ui.theme.SecondaryFontColor
import id.husni.muyah.ui.theme.SurfaceWhite
import id.husni.muyah.ui.theme.TextPrimary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(MainOrange.toArgb())
        )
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
            .navigationBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                .background(MainOrange)
                .statusBarsPadding()
                .padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 52.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "${stringResource(id = R.string.app_name)} • Kamus",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 13.sp,
                        fontFamily = RubikFontFamily
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(id = R.string.greet_one),
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = RubikFontFamily
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = stringResource(id = R.string.greet_two),
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 15.sp,
                        fontFamily = RubikFontFamily
                    )
                }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.22f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Person,
                        contentDescription = stringResource(id = R.string.app_name),
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }

        // Bridging search bar overlapping the bottom of the orange header
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .offset(y = (-28).dp),
            shape = RoundedCornerShape(14.dp),
            color = SurfaceWhite,
            shadowElevation = 6.dp,
            border = BorderStroke(1.dp, BorderWarm)
        ) {
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        text = "Cari kata bahasa Indonesia...",
                        color = SecondaryFontColor,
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
                            imageVector = Icons.Rounded.Search,
                            contentDescription = stringResource(id = R.string.search),
                            tint = SecondaryFontColor
                        )
                    }
                },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = MainOrange,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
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
                modifier = Modifier.fillMaxWidth()
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .offset(y = (-8).dp)
        ) {
            Text(
                text = stringResource(id = R.string.word_category),
                color = TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = RubikFontFamily
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CategoryCard(
                    title = stringResource(id = R.string.office),
                    subtitle = "Kosakata",
                    icon = Icons.Rounded.Business,
                    onClick = onOfficeClick,
                    modifier = Modifier.weight(1f)
                )
                CategoryCard(
                    title = stringResource(id = R.string.campus),
                    subtitle = "Kosakata",
                    icon = Icons.Rounded.School,
                    onClick = onCampusClick,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CategoryCard(
                    title = stringResource(id = R.string.market),
                    subtitle = "Kosakata",
                    icon = Icons.Rounded.Storefront,
                    onClick = onMarketClick,
                    modifier = Modifier.weight(1f)
                )
                CategoryCard(
                    title = stringResource(id = R.string.hospital),
                    subtitle = "Kosakata",
                    icon = Icons.Rounded.LocalHospital,
                    onClick = onHospitalClick,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            AdBannerCard()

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
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, BorderWarm),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        if (isInPreview) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(id = R.string.adv),
                    color = SecondaryFontColor,
                    fontSize = 14.sp,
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
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, BorderWarm),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(OrangeSoftTint),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = MainOrange,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = RubikFontFamily
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                color = SecondaryFontColor,
                fontSize = 13.sp,
                fontFamily = RubikFontFamily
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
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
