package id.antasari.p7_230104040055.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.antasari.p7_230104040055.components.AppCard
import id.antasari.p7_230104040055.components.CenteredTopBar
import id.antasari.p7_230104040055.ui.screen.BottomNavigationBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    darkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    onNavigateToHome: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            CenteredTopBar(
                title = "Settings"
            )
        },
        bottomBar = {
            BottomNavigationBar(
                selectedIndex = 2,
                onNavigateToHome = onNavigateToHome,
                onNavigateToProfile = onNavigateToProfile,
                onNavigateToSettings = {}
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Appearance Section
            Text(
                text = "Appearance",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            AppCard {
                SettingItem(
                    icon = if (darkTheme) Icons.Filled.Star else Icons.Filled.Settings,
                    title = "Dark Mode",
                    subtitle = if (darkTheme) "Enabled" else "Disabled",
                    trailing = {
                        Switch(
                            checked = darkTheme,
                            onCheckedChange = onThemeChange
                        )
                    }
                )
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                
                SettingItem(
                    icon = Icons.Filled.Info,
                    title = "Language",
                    subtitle = "English",
                    onClick = { /* Handle language change */ }
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Account Section
            Text(
                text = "Account",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            AppCard {
                SettingItem(
                    icon = Icons.Filled.Person,
                    title = "Edit Profile",
                    subtitle = "Update your personal information",
                    onClick = { /* Handle edit profile */ }
                )
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                
                SettingItem(
                    icon = Icons.Filled.Lock,
                    title = "Privacy",
                    subtitle = "Manage your privacy settings",
                    onClick = { /* Handle privacy */ }
                )
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                
                SettingItem(
                    icon = Icons.Filled.AccountCircle,
                    title = "Security",
                    subtitle = "Password and authentication",
                    onClick = { /* Handle security */ }
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Notifications Section
            Text(
                text = "Notifications",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            var pushEnabled by remember { mutableStateOf(true) }
            var emailEnabled by remember { mutableStateOf(false) }
            
            AppCard {
                SettingItem(
                    icon = Icons.Filled.Notifications,
                    title = "Push Notifications",
                    subtitle = "Receive push notifications",
                    trailing = {
                        Switch(
                            checked = pushEnabled,
                            onCheckedChange = { pushEnabled = it }
                        )
                    }
                )
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                
                SettingItem(
                    icon = Icons.Filled.Email,
                    title = "Email Notifications",
                    subtitle = "Receive email updates",
                    trailing = {
                        Switch(
                            checked = emailEnabled,
                            onCheckedChange = { emailEnabled = it }
                        )
                    }
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // About Section
            Text(
                text = "About",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            AppCard {
                SettingItem(
                    icon = Icons.Filled.Info,
                    title = "App Version",
                    subtitle = "1.0.0",
                    onClick = { /* Show version info */ }
                )
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                
                SettingItem(
                    icon = Icons.Filled.Share,
                    title = "Terms of Service",
                    subtitle = "Read our terms",
                    onClick = { /* Show terms */ }
                )
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                
                SettingItem(
                    icon = Icons.Filled.Favorite,
                    title = "Privacy Policy",
                    subtitle = "Read our privacy policy",
                    onClick = { /* Show privacy policy */ }
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Logout Button
            Button(
                onClick = { /* Handle logout */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.ExitToApp,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Logout")
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun SettingItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    trailing: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                }
            )
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        if (trailing != null) {
            trailing()
        } else if (onClick != null) {
            Icon(
                imageVector = Icons.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
