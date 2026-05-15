package com.example.shaalevikas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.shaalevikas.screens.AboutProjectScreen
import com.example.shaalevikas.screens.AdminUpdateScreen
import com.example.shaalevikas.screens.DashboardScreen
import com.example.shaalevikas.screens.DonorScreen
import com.example.shaalevikas.screens.ImpactPhotosScreen
import com.example.shaalevikas.screens.NeedsScreen
import com.example.shaalevikas.screens.ProgressScreen
import com.example.shaalevikas.ui.theme.ShaaleVikasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val appContext = this

        setContent {
            ShaaleVikasTheme {
                var currentScreen by remember {
                    mutableStateOf("dashboard")
                }

                when (currentScreen) {
                    "dashboard" -> DashboardScreen(
                        onOpenNeeds = {
                            currentScreen = "needs"
                        },
                        onOpenProgress = {
                            currentScreen = "progress"
                        },
                        onOpenDonors = {
                            currentScreen = "donors"
                        },
                        onOpenImpact = {
                            currentScreen = "impact"
                        },
                        onOpenAbout = {
                            currentScreen = "about"
                        },
                        onOpenAdmin = {
                            currentScreen = "admin"
                        }
                    )

                    "needs" -> NeedsScreen(
                        context = appContext,
                        onBack = {
                            currentScreen = "dashboard"
                        }
                    )

                    "progress" -> ProgressScreen(
                        context = appContext,
                        onBack = {
                            currentScreen = "dashboard"
                        }
                    )

                    "donors" -> DonorScreen(
                        onBack = {
                            currentScreen = "dashboard"
                        }
                    )

                    "impact" -> ImpactPhotosScreen(
                        onBack = {
                            currentScreen = "dashboard"
                        }
                    )

                    "about" -> AboutProjectScreen(
                        onBack = {
                            currentScreen = "dashboard"
                        }
                    )

                    "admin" -> AdminUpdateScreen(
                        context = appContext,
                        onBack = {
                            currentScreen = "dashboard"
                        }
                    )
                }
            }
        }
    }
}

