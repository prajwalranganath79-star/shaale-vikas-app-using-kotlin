package com.example.shaalevikas.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ImpactPhotosScreen(onBack: () -> Unit) {
    var proofMessage by remember {
        mutableStateOf("No new proof uploaded yet.")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "📸 Impact Photos",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE65100)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Before and after proof of completed school work",
            fontSize = 16.sp,
            color = Color(0xFF444444)
        )

        Spacer(modifier = Modifier.height(24.dp))

        PhotoCompareCard(
            title = "Classroom Roof Repair",
            beforeText = "Before: Leaking roof",
            afterText = "After: Repair completed"
        )

        Spacer(modifier = Modifier.height(16.dp))

        PhotoCompareCard(
            title = "Student Desk Repair",
            beforeText = "Before: Broken desks",
            afterText = "After: New desks arranged"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                proofMessage = "New before/after proof marked as uploaded by Headmaster."
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE65100),
                contentColor = Color.White
            )
        ) {
            Text(text = "Upload Proof Photo")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = proofMessage,
            fontSize = 16.sp,
            color = Color(0xFF555555)
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFFE65100)
            )
        ) {
            Text(text = "⬅ Back to Dashboard")
        }
    }
}

@Composable
fun PhotoCompareCard(
    title: String,
    beforeText: String,
    afterText: String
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
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                PhotoBox(
                    label = beforeText,
                    color = Color(0xFFFFCCBC),
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.padding(6.dp))

                PhotoBox(
                    label = afterText,
                    color = Color(0xFFC8E6C9),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun PhotoBox(
    label: String,
    color: Color,
    modifier: Modifier
) {
    Column(
        modifier = modifier
            .height(120.dp)
            .background(color)
            .padding(10.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333)
        )
    }
}

