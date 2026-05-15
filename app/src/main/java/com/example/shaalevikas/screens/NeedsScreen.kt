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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shaalevikas.data.getDeskProgress
import com.example.shaalevikas.data.getFirstNeedTitle
import com.example.shaalevikas.data.getLibraryProgress
import com.example.shaalevikas.data.getRoofProgress
import com.example.shaalevikas.data.getSecondNeedTitle
import com.example.shaalevikas.data.getThirdNeedTitle
import com.example.shaalevikas.data.saveProgress

@Composable
fun NeedsScreen(
    context: Context,
    onBack: () -> Unit
) {
    var roofProgress by remember {
        mutableFloatStateOf(getRoofProgress(context))
    }

    var deskProgress by remember {
        mutableFloatStateOf(getDeskProgress(context))
    }

    var libraryProgress by remember {
        mutableFloatStateOf(getLibraryProgress(context))
    }

    val firstNeedTitle = getFirstNeedTitle(context)
    val secondNeedTitle = getSecondNeedTitle(context)
    val thirdNeedTitle = getThirdNeedTitle(context)

    var firstNeedStatus by remember {
        mutableStateOf("Need open for alumni support")
    }

    var secondNeedStatus by remember {
        mutableStateOf("Need open for alumni support")
    }

    var thirdNeedStatus by remember {
        mutableStateOf("Need open for alumni support")
    }

    fun saveAllProgress() {
        saveProgress(
            context = context,
            roofProgress = roofProgress,
            deskProgress = deskProgress,
            libraryProgress = libraryProgress
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFDE7))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "🧩 Needs Dashboard",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFF57F17)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Current school repair needs with estimated cost",
            fontSize = 16.sp,
            color = Color(0xFF444444)
        )

        Spacer(modifier = Modifier.height(24.dp))

        NeedCard(
            title = firstNeedTitle,
            priority = "High Priority",
            cost = "Estimated Cost: ₹25,000",
            progress = roofProgress,
            status = firstNeedStatus,
            buttonText = "Pledge Support",
            onPledge = {
                roofProgress = (roofProgress + 0.10f).coerceAtMost(1.0f)
                firstNeedStatus = "You pledged support for this need"
                saveAllProgress()
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        NeedCard(
            title = secondNeedTitle,
            priority = "Medium Priority",
            cost = "Estimated Cost: ₹12,000",
            progress = deskProgress,
            status = secondNeedStatus,
            buttonText = "Pledge Support",
            onPledge = {
                deskProgress = (deskProgress + 0.10f).coerceAtMost(1.0f)
                secondNeedStatus = "You pledged support for this need"
                saveAllProgress()
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        NeedCard(
            title = thirdNeedTitle,
            priority = "Low Priority",
            cost = "Estimated Cost: ₹10,000",
            progress = libraryProgress,
            status = thirdNeedStatus,
            buttonText = "Pledge Support",
            onPledge = {
                libraryProgress = (libraryProgress + 0.10f).coerceAtMost(1.0f)
                thirdNeedStatus = "You pledged support for this need"
                saveAllProgress()
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFFF57F17)
            )
        ) {
            Text(text = "⬅ Back to Dashboard")
        }
    }
}

@Composable
fun NeedCard(
    title: String,
    priority: String,
    cost: String,
    progress: Float,
    status: String,
    buttonText: String,
    onPledge: () -> Unit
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

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = priority,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFC62828)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = cost,
                fontSize = 15.sp,
                color = Color(0xFF555555)
            )

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF2E7D32),
                trackColor = Color(0xFFC8E6C9)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Collected: ${(progress * 100).toInt()}%",
                fontSize = 14.sp,
                color = Color(0xFF555555)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onPledge,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E7D32),
                    contentColor = Color.White
                )
            ) {
                Text(text = buttonText)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = status,
                fontSize = 14.sp,
                color = Color(0xFF555555)
            )
        }
    }
}
