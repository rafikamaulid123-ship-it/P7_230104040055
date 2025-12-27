package id.antasari.p7_230104040055.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// Material 3 Shape System with Smooth Rounded Corners
val Shapes = Shapes(
    // Extra Small - Used for small components
    extraSmall = RoundedCornerShape(4.dp),
    
    // Small - Buttons, chips
    small = RoundedCornerShape(8.dp),
    
    // Medium - Cards, dialogs
    medium = RoundedCornerShape(12.dp),
    
    // Large - Bottom sheets, large cards
    large = RoundedCornerShape(16.dp),
    
    // Extra Large - Modals, large surfaces
    extraLarge = RoundedCornerShape(28.dp)
)

// Custom shapes for specific use cases
val CardShape = RoundedCornerShape(16.dp)
val ButtonShape = RoundedCornerShape(12.dp)
val TextFieldShape = RoundedCornerShape(12.dp)
val BottomNavShape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
