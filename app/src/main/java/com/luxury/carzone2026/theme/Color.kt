package com.luxury.carzone2026.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// --- THE OBSIDIAN BASE (True Cinematic Depth) ---
val ObsidianBlack = Color(0xFF010203) 
val DeepSpace = Color(0xFF080A0F)     
val MidnightGrey = Color(0xFF101218)  
val VoidBlack = Color(0xFF000000)

// --- THE PREMIUM ACCENTS ---
val MetallicGold = Color(0xFFD4AF37)   
val ChampagneGold = Color(0xFFE5C100)  
val NeonCyan = Color(0xFF00F3FF)      
val ElectricBlue = Color(0xFF0066FF)   
val CyberPink = Color(0xFFFF0055)      

// --- GLASSMORPHISM ---
val GlassSurface = Color(0x14FFFFFF)  
val GlassBorder = Color(0x26FFFFFF)   
val GlassGlow = Color(0x0DFFFFFF)     

// --- TYPOGRAPHY ---
val TextPrimary = Color(0xFFF5F5F7)    
val TextSecondary = Color(0xFFA1A1AA)  
val TextTertiary = Color(0xFF71717A)   

// --- GRADIENTS ---
val PremiumGoldGradient = Brush.verticalGradient(
    listOf(Color(0xFFF3D081), Color(0xFFD4AF37), Color(0xFF8B6E3C))
)

val CyanPulseGradient = Brush.horizontalGradient(
    listOf(NeonCyan, ElectricBlue)
)

val GoldShadowGradient = Brush.verticalGradient(
    listOf(Color.Transparent, Color(0x33D4AF37))
)
