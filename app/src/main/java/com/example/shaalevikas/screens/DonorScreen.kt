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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DonorScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3E5F5))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "🏆 Donor Hall of Fame",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4A148C)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Alumni and community members who supported the school",
            fontSize = 16.sp,
            color = Color(0xFF444444)
        )

        Spacer(modifier = Modifier.height(24.dp))

        DonorCard(
            name = "Ramesh Kumar",
            batch = "Alumni Batch 2012",
            support = "Supported classroom roof repair"
        )

        Spacer(modifier = Modifier.height(12.dp))

        DonorCard(
            name = "Anitha R",
            batch = "Alumni Batch 2015",
            support = "Donated student desks"
        )

        Spacer(modifier = Modifier.height(12.dp))

        DonorCard(
            name = "Village Education Group",
            batch = "Community Partner",
            support = "Supported library paint work"
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFF4A148C)
            )
        ) {
            Text(text = "⬅ Back to Dashboard")
        }
    }
}

@Composable
fun DonorCard(
    name: String,
    batch: String,
    support: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = batch,
                fontSize = 15.sp,
                color = Color(0xFF6A1B9A)
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = support,
                fontSize = 15.sp,
                color = Color(0xFF555555)
            )
        }
    }
}
