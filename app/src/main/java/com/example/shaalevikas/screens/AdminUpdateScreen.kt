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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shaalevikas.data.getFirstNeedTitle
import com.example.shaalevikas.data.getSecondNeedTitle
import com.example.shaalevikas.data.getThirdNeedTitle
import com.example.shaalevikas.data.saveNeedTitles

@Composable
fun AdminUpdateScreen(
    context: Context,
    onBack: () -> Unit
) {
    var firstNeed by remember {
        mutableStateOf(getFirstNeedTitle(context))
    }

    var secondNeed by remember {
        mutableStateOf(getSecondNeedTitle(context))
    }

    var thirdNeed by remember {
        mutableStateOf(getThirdNeedTitle(context))
    }

    var message by remember {
        mutableStateOf("Edit needs and save updates.")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEDE7F6))
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "📝 Admin Update",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4527A0)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Update school repair needs offline",
            fontSize = 16.sp,
            color = Color(0xFF444444)
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = firstNeed,
            onValueChange = {
                firstNeed = it
            },
            label = {
                Text("First Need")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = secondNeed,
            onValueChange = {
                secondNeed = it
            },
            label = {
                Text("Second Need")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = thirdNeed,
            onValueChange = {
                thirdNeed = it
            },
            label = {
                Text("Third Need")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(22.dp))

        Button(
            onClick = {
                saveNeedTitles(
                    context = context,
                    firstNeed = firstNeed,
                    secondNeed = secondNeed,
                    thirdNeed = thirdNeed
                )

                message = "Needs updated and saved offline."
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4527A0),
                contentColor = Color.White
            )
        ) {
            Text(text = "Save Updates")
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = message,
            fontSize = 16.sp,
            color = Color(0xFF555555)
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFF4527A0)
            )
        ) {
            Text(text = "⬅ Back to Dashboard")
        }
    }
}
