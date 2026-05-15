package com.example.shaalevikas.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shaalevikas.data.getDeskProgress
import com.example.shaalevikas.data.getLibraryProgress
import com.example.shaalevikas.data.getRoofProgress

@Composable
fun ProgressScreen(
    context: Context,
    onBack: () -> Unit
) {
    val roofProgress = getRoofProgress(context)
    val deskProgress = getDeskProgress(context)
    val libraryProgress = getLibraryProgress(context)

    val overallProgress = (roofProgress + deskProgress + libraryProgress) / 3f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "📊 Progress Bar",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0D47A1)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Offline saved collection status for school needs",
            fontSize = 16.sp,
            color = Color(0xFF444444)
        )

        Spacer(modifier = Modifier.height(28.dp))

        ProgressItem(
            title = "Classroom Roof Leakage",
            amount = "₹${(roofProgress * 25000).toInt()} collected out of ₹25,000",
            progress = roofProgress
        )

        Spacer(modifier = Modifier.height(22.dp))

        ProgressItem(
            title = "Broken Student Desks",
            amount = "₹${(deskProgress * 12000).toInt()} collected out of ₹12,000",
            progress = deskProgress
        )

        Spacer(modifier = Modifier.height(22.dp))

        ProgressItem(
            title = "Library Paint Work",
            amount = "₹${(libraryProgress * 10000).toInt()} collected out of ₹10,000",
            progress = libraryProgress
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Overall Support Collected: ${(overallProgress * 100).toInt()}%",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0D47A1)
        )

        Spacer(modifier = Modifier.height(28.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFF0D47A1)
            )
        ) {
            Text(text = "⬅ Back to Dashboard")
        }
    }
}

@Composable
fun ProgressItem(
    title: String,
    amount: String,
    progress: Float
) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF333333)
    )

    Spacer(modifier = Modifier.height(6.dp))

    Text(
        text = amount,
        fontSize = 15.sp,
        color = Color(0xFF555555)
    )

    Spacer(modifier = Modifier.height(8.dp))

    LinearProgressIndicator(
        progress = { progress },
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFF1565C0),
        trackColor = Color(0xFFBBDEFB)
    )

    Spacer(modifier = Modifier.height(6.dp))

    Text(
        text = "${(progress * 100).toInt()}%",
        fontSize = 14.sp,
        color = Color(0xFF555555)
    )
}
