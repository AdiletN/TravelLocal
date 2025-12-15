package com.example.travellocal.presentation.tripdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.travellocal.domain.model.TripDetails
import com.example.travellocal.ui.theme.PoppinsFamily


@Composable
private fun RatingIndicator(rating: Double) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = "Rating",
            tint = Color(0xFFFDD835),
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = rating.toString(),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )
    }
}

@Composable
private fun TripInfoItem(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String, isMoney: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold)
        )
    }
}

@Composable
private fun TripHeaderSection(details: TripDetails) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = details.title,
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            fontFamily = PoppinsFamily
        )
        RatingIndicator(rating = details.rating)
    }

    Spacer(modifier = Modifier.height(8.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        TripInfoItem(Icons.Filled.Schedule, details.duration)
        TripInfoItem(Icons.Filled.TrendingUp, details.complexity)
        TripInfoItem(Icons.Filled.AttachMoney, details.price, isMoney = true)
    }
}

@Composable
private fun ScrollableTripPhotosSection(photoUrls: List<String>) {
    val scrollState = rememberScrollState()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(350.dp)
            .horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        val displayMetrics = LocalContext.current.resources.displayMetrics
        val screenWidthDp = displayMetrics.widthPixels.dp / displayMetrics.density

        photoUrls.forEachIndexed { index, url ->
            AsyncImage(
                model = url,
                contentDescription = "Trip Photo $index",
                modifier = Modifier
                    .fillMaxHeight()
                    .width(screenWidthDp),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
private fun TopBar(title: String, onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        IconButton(
            onClick = onBackClick,
            modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(Color.Black.copy(alpha = 0.3f))
        ) {
            Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
        }
        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ActionBottomBar(
    isTripFavourite: Boolean,
    onStartJourneyClick: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    Surface(
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = onStartJourneyClick,
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text(
                    "Start our Journey",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            IconButton(
                onClick = onFavoriteClick,
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Icon(
                    imageVector = if (isTripFavourite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Toggle Favorites",
                    tint = if (isTripFavourite) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun TripDetailsScreen(
    tripId: Int,
    onBackClick: () -> Unit,
    viewModel: TripDetailsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    viewModel.loadDetails(tripId)

    Scaffold(
        bottomBar = {
            if (state.details != null) {
                ActionBottomBar(
                    isTripFavourite = state.isFavourite,
                    onStartJourneyClick = { viewModel.startJourney(state.details!!) },
                    onFavoriteClick = { viewModel.toggleFavourite(state.details!!.id) }
                )
            }
        }
    ) { paddingValues ->

        if (state.isLoading && state.details == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (state.error != null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Error: ${state.error}", color = MaterialTheme.colorScheme.error)
            }
        } else if (state.details != null) {
            TripDetailsContent(
                details = state.details!!,
                contentPadding = paddingValues,
                onBackClick = onBackClick
            )
        }
    }
}

@Composable
private fun TripDetailsContent(
    details: TripDetails,
    contentPadding: PaddingValues,
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .verticalScroll(scrollState)
    ) {

        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            ScrollableTripPhotosSection(photoUrls = details.photoUrls)

            TopBar(title = details.title, onBackClick = onBackClick)
        }

        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            TripHeaderSection(details = details)

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = details.description,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun TripDetailsScreenPreview() {
    val mockDetails = TripDetails(
        id = 1,
        title = "RedFish Lake",
        description = "What is Redfish Lake known for? Redfish Lake is the final stop on the longest Pacific salmon run in North America, which requires long-distance swimmers, such as Sockeye and Chinook Salmon, to travel over 900 miles upstream to return to their spawning grounds. Redfish Lake is an alpine lake in Custer County, Idaho, just south of Stanley. It is the largest lake within the Sawtooth National Recreation Area. " +
                "The lake is a popular destination for fishing, boating, hiking, and camping. The area offers stunning views of the Sawtooth Mountains. " +
                "Additional paragraph to make content longer. Composing complex UI layouts in Jetpack Compose often involves managing intrinsic sizing and layout constraints. Using `fillMaxSize()` on a vertically scrollable container that is also placed within a `Scaffold` requires careful application of the provided `PaddingValues` to prevent content from being obscured by the fixed bottom bar. If the content is long enough, you should be able to scroll to see the last part of the description just above the bottom bar. " +
                "More text to ensure overflow and scrollability. The quick brown fox jumps over the lazy dog. The quick brown fox jumps over the lazy dog. The quick brown fox jumps over the lazy dog. End of description.",
        altitude = "4000m",
        duration = "1.5 hours",
        complexity = "Medium",
        rating = 4.5,
        price = "2000tg",
        photoUrls = listOf(
            "https://images.pexels.com/photos/417173/pexels-photo-417173.jpeg?cs=srgb&dl=pexels-pixabay-417173.jpg&fm=jpg",
            "https://plus.unsplash.com/premium_photo-1672115680958-54438df0ab82?fm=jpg&q=60&w=3000&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8bW91bnRhaW5zfGVufDB8fDB8fHww",
            "https://images.pexels.com/photos/1471415/pexels-photo-1471415.jpeg",
            "https://images.pexels.com/photos/1471415/pexels-photo-1471415.jpeg"
        ),
        gpsFileUrl = null
    )

    Scaffold(
        bottomBar = {
            ActionBottomBar(
                isTripFavourite = false,
                onStartJourneyClick = {},
                onFavoriteClick = {}
            )
        }
    ) { paddingValues ->
        TripDetailsContent(
            details = mockDetails,
            contentPadding = paddingValues,
            onBackClick = {}
        )
    }
}