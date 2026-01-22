package com.example.learningmanagementsystem.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learningmanagementsystem.ui.theme.BackGround
import com.example.learningmanagementsystem.ui.theme.PrimaryBlueDark

@Composable
fun ErrorScreen(
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGround),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Something Went Wrong",
        )
        Button(
            onClick = {
                onRetry()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryBlueDark
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .padding(vertical = 12.dp)
        ) {
            Text(
                text = "Retry",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 24.sp,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }

}