package com.example.shaalevikas.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardScreen(
    onOpenNeeds: () -> Unit,
    onOpenProgress: () -> Unit,
    onOpenDonors: () -> Unit,
    onOpenImpact: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenAdmin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "🏫 Shaale-Vikas",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E20)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "School-Alumni Bridge for Rural Development",
            fontSize = 16.sp,
            color = Color(0xFF444444)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onOpenNeeds,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2E7D32),
                contentColor = Color.White
            )
        ) {
            Text(text = "🧩 Needs Dashboard")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onOpenProgress,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1565C0),
                contentColor = Color.White
            )
        ) {
            Text(text = "📊 Progress Bar")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onOpenDonors,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6A1B9A),
                contentColor = Color.White
            )
        ) {
            Text(text = "🏆 Donor Hall of Fame")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onOpenImpact,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFEF6C00),
                contentColor = Color.White
            )
        ) {
            Text(text = "📸 Impact Photos")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onOpenAdmin,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4527A0),
                contentColor = Color.White
            )
        ) {
            Text(text = "📝 Admin Update")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onOpenAbout,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF006064),
                contentColor = Color.White
            )
        ) {
            Text(text = "ℹ️ About Project")
        }
    }
}
