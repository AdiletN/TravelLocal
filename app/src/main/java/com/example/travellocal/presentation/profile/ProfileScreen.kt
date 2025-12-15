package com.example.travellocal.presentation.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.travellocal.R
import com.example.travellocal.domain.model.Profile
import com.example.travellocal.data.model.UserEntity
import com.example.travellocal.ui.theme.PoppinsFamily

@Composable
private fun ProfileInfoItem(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(28.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.width(20.dp))
        Column {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(value, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold))
        }
    }
}

@Composable
private fun ProfileContent(authEntity: UserEntity, profile: Profile?, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_logo),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(250.dp)
                    .clip(CircleShape)
                    .align(Alignment.Center)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            ProfileInfoItem(
                icon = Icons.Filled.Person,
                label = "Name",
                value = profile?.name ?: "N/A"
            )
            Divider(Modifier.padding(vertical = 4.dp))

            ProfileInfoItem(
                icon = Icons.Filled.Home,
                label = "Department",
                value = profile?.department ?: "N/A"
            )
            Divider(Modifier.padding(vertical = 4.dp))

            ProfileInfoItem(
                icon = Icons.Filled.Phone,
                label = "Phone no.",
                value = profile?.phone ?: "N/A"
            )
            Divider(Modifier.padding(vertical = 4.dp))

            ProfileInfoItem(
                icon = Icons.Filled.Email,
                label = "E-Mail",
                value = authEntity.email
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onNavigateToEdit: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToFavourites: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Box(Modifier.fillMaxWidth()) {
                        Text(
                            "Profile",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToEdit) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit Profile")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        bottomBar = {
            TravelLocalBottomBar(
                onHomeClick = onNavigateToHome,
                onFavouritesClick = onNavigateToFavourites,
                onProfileClick = { }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }
                state.authEntity == null -> {
                    Text("User data not found. Please log in.", Modifier.align(Alignment.Center))
                }
                else -> {
                    state.authEntity?.let { auth ->
                        ProfileContent(
                            authEntity = auth,
                            profile = state.profileData
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TravelLocalBottomBar(
    onHomeClick: () -> Unit,
    onFavouritesClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    val NewIndicatorColor = Color(0xFF214473)
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.height(64.dp)
    ) {
        NavigationBarItem(
            selected = false,
            onClick = onHomeClick,
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = onFavouritesClick,
            icon = { Icon(Icons.Filled.FavoriteBorder, contentDescription = "Favorites") },
            label = { Text("Favorites") }
        )
        NavigationBarItem(
            selected = true,
            onClick = onProfileClick,
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
            label = { Text("Profile") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = NewIndicatorColor
            )
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    val mockAuthEntity = UserEntity(
        id = 1,
        email = "amy.young@example.com",
        passwordHash = "",
        isAuth = true
    )
    val mockProfile = Profile(
        userId = 1,
        name = "Amy Young",
        department = "SITAM",
        phone = "+98 1245560090"
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Box(Modifier.fillMaxWidth()) {
                        Text(
                            "Profile",
                            modifier = Modifier.align(Alignment.Center),
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* */ }) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit Profile")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        bottomBar = {
            TravelLocalBottomBar(
                onHomeClick = {},
                onFavouritesClick = {},
                onProfileClick = {}
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            ProfileContent(
                authEntity = mockAuthEntity,
                profile = mockProfile
            )
        }
    }
}