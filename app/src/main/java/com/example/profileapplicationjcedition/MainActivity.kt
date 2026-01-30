package com.example.profileapplicationjcedition

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profileapplicationjcedition.ui.theme.ProfileApplicationJCEditionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfileApplicationJCEditionTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    UserListScreen()
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(user: User, onBack: () -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var isFollowed by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }


    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp, start = 8.dp)
            ) {
                androidx.compose.material3.TextButton(onClick = onBack) {
                    Text(
                        text = "< ${stringResource(R.string.backToMembers)}",
                        color = colorResource(R.color.bluish),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }

        item {
            ProfileHeaderSection(user, isFollowed) { isFollowed = !isFollowed }
        }

        item {
            SectionHeader(text = stringResource(R.string.accountSettings))
        }

        val accountItems = listOf(
            R.string.personalInfo to R.drawable.icon_person,
            R.string.notifications to R.drawable.icon_notifications,
            R.string.saved to R.drawable.icon_saved,
            R.string.memories to R.drawable.icon_memories
        )
        items(accountItems) { item ->
            SettingItem(
                title = stringResource(item.first),
                iconRes = item.second,
                onClick = {
                    android.widget.Toast.makeText(
                        context, "Opening ${context.getString(item.first)}",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
            )
        }

        item {
            SectionHeader(text = stringResource(R.string.helpAndSupport))
        }

        val helpItems = listOf(
            R.string.privacyPolicy to R.drawable.icon_privacy,
            R.string.terms to R.drawable.icon_terms,
            R.string.faqAndHelp to R.drawable.icon_faq
        )
        items(helpItems) { item ->
            SettingItem(
                title = stringResource(item.first),
                iconRes = item.second,
                onClick = {
                    android.widget.Toast.makeText(
                        context, "Opening ${context.getString(item.first)}",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { showLogoutDialog = true },
                modifier = Modifier
                    .width(200.dp)
                    .padding(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.maroon)
                )
            ) {
                Text(
                    text = stringResource(id = R.string.logoutButton),
                    color = Color.White
                )
            }
            Spacer(modifier = Modifier.height(50.dp))
        }
    }
    if (showLogoutDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showLogoutDialog = false }, // Hide if user clicks outside
            title = { Text(text = stringResource(id = R.string.logoutTitle)) },
            text = { Text(text = stringResource(id = R.string.logoutMessage)) },
            confirmButton = {
                androidx.compose.material3.TextButton(
                    onClick = {
                        showLogoutDialog = false
                        android.widget.Toast.makeText(context, "Logged out!", android.widget.Toast.LENGTH_SHORT).show()
                    }
                ) {
                    Text(text = stringResource(id = R.string.confirm))
                }
            },
            dismissButton = {
                androidx.compose.material3.TextButton(
                    onClick = { showLogoutDialog = false }
                ) {
                    Text(text = stringResource(id = R.string.cancel))
                }
            }
        )
    }
}

@Composable
fun ProfileHeaderSection(user: User, isFollowed: Boolean, onFollowClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 35.dp, bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Profile Picture
        Image(
            painter = painterResource(id = user.imageRes),
            contentDescription = stringResource(id = R.string.profilePicture),
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Name
        Text(
            text = user.name,
            style = MaterialTheme.typography.headlineMedium,
            color = Color.Black
        )

        // Bio
        Text(
            text = user.bio,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Praise Button
        Button(
            onClick = onFollowClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isFollowed) {
                    colorResource(R.color.midnight_blue)
                } else {
                    colorResource(R.color.bluish)
                }
            )
        ) {
            Text(
                text = if (isFollowed) stringResource(id = R.string.followed)
                else stringResource(id = R.string.followButton)
            )
        }
    }
}

@Composable
fun SettingItem(title: String, iconRes: Int, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            colorFilter = ColorFilter.tint(colorResource(id = R.color.midnight_blue))
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
        Image(
            painter = painterResource(id = R.drawable.right_arrow),
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            colorFilter = ColorFilter.tint(Color.Gray)
        )
    }
}

@Composable
fun SectionHeader(text: String) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelMedium,
        color = colorResource(id = R.color.bluish),
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, top = 24.dp, bottom = 8.dp)
    )
}

@Composable
fun UserCard(user: User, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = user.imageRes),
            contentDescription = user.name,
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(text = user.name, style = MaterialTheme.typography.titleLarge)
            Text(text = user.bio, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        }
    }
}


@Composable
fun UserListScreen(viewModel: UserViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    // This connects the UI to the ViewModel state
    val uiState by viewModel.uiState.collectAsState()

    var selectedUser by remember { mutableStateOf<User?>(null) }

    if (selectedUser != null) {
        ProfileScreen(user = selectedUser!!) { selectedUser = null }
    } else {
        when (uiState) {
            is UserUiState.Loading -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    androidx.compose.material3.CircularProgressIndicator(
                        color = colorResource(R.color.bluish)
                    )
                    Text("Summoning members...", modifier = Modifier.padding(top = 8.dp))
                }
            }
            is UserUiState.Success -> {
                val users = (uiState as UserUiState.Success).users
                LazyColumn(modifier = Modifier.fillMaxSize().padding(top = 35.dp)) {
                    item { SectionHeader(text = "Tarot Club (Global API)") }
                    items(users) { user ->
                        UserCard(user = user) { selectedUser = user }
                    }
                }
            }
            is UserUiState.Error -> {
                Text("Connection failed: ${(uiState as UserUiState.Error).message}")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    ProfileApplicationJCEditionTheme {
        ProfileScreen(
            user = User(1, "Klein Moretti", "The Fool", R.drawable.klein_moretti),
            onBack = {}
        )
    }
}

