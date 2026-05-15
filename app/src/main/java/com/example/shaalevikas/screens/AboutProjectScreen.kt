package com.example.shaalevikas.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AboutProjectScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0F7FA))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "ℹ️ About Project",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF006064)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Shaale-Vikas - School Alumni Bridge",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF444444)
        )

        Spacer(modifier = Modifier.height(24.dp))

        AboutSectionTitle("🧩 Problem Statement")
        AboutSectionText(
            "Rural schools often have urgent repair needs like leaking roofs and broken desks. Alumni want to help, but they do not always know the current priority of the school."
        )

        AboutSectionTitle("🎯 Vision")
        AboutSectionText(
            "Shaale-Vikas connects headmasters, alumni, and the community through a transparent school support system. It shows current needs, progress, donors, and impact proof."
        )

        AboutSectionTitle("✨ App Usage")
        AboutSectionText(
            "The app includes a needs dashboard, progress bars, pledge support, donor hall of fame, and before/after impact photos."
        )

        AboutSectionTitle("🛠 Technical Implementation")
        AboutSectionText(
            "Built using Kotlin and Jetpack Compose. Progress is saved offline using SharedPreferences so the app can work without internet."
        )

        AboutSectionTitle("🌱 Impact Goals")
        AboutSectionText(
            "The project supports community ownership, educational quality, and transparency in school development."
        )

        AboutSectionTitle("✅ Success Criteria")
        AboutSectionText(
            "The needs dashboard is easy to update, pledge support is simulated without real money, and the UI is simple and inspiring."
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFF006064)
            )
        ) {
            Text(text = "⬅ Back to Dashboard")
        }
    }
}

@Composable
fun AboutSectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF006064)
    )

    Spacer(modifier = Modifier.height(6.dp))
}

@Composable
fun AboutSectionText(text: String) {
    Text(
        text = text,
        fontSize = 16.sp,
        color = Color(0xFF444444)
    )

    Spacer(modifier = Modifier.height(18.dp))
}
