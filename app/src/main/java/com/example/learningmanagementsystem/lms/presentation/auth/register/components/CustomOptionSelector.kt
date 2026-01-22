package com.example.learningmanagementsystem.lms.presentation.auth.register.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learningmanagementsystem.ui.theme.ErrorRed
import com.example.learningmanagementsystem.ui.theme.PrimaryBlue
import com.example.learningmanagementsystem.ui.theme.SecondaryBlueLight
import com.example.learningmanagementsystem.ui.theme.TextSecondary


@Composable
fun CustomOptionSelector(
    label  : String,
    selected: Boolean?,
    onSelectedChange: (Boolean) -> Unit,
    error: String? = null
) {
    Card(
        modifier = Modifier
            .padding(12.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SecondaryBlueLight)
    ) {
        Column{
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
            ) {
                Text(
                    modifier = Modifier
                        .padding(start = 14.dp, top = 14.dp),
                    text = label,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = TextSecondary
                )
                Spacer(Modifier.weight(1f))
                TextButton(
                    onClick = {onSelectedChange(true)}
                ) {
                    Text(
                        text = "Yes",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp,
                        color = if (selected == true) PrimaryBlue else TextSecondary
                    )
                }
                TextButton(
                    onClick = {onSelectedChange(false)}
                ) {
                    Text(
                        text = "No",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp,
                        color = if (selected == false) PrimaryBlue else TextSecondary
                    )
                }
            }
            error?.let {
                Text(
                    modifier = Modifier
                        .padding(start = 14.dp),
                    text = it,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = ErrorRed
                )
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun PreviewOptionSelector(modifier: Modifier = Modifier) {
    CustomOptionSelector(
        label = "canStudy ?",
        selected = null,
        onSelectedChange = {},
        error = "Choose one"
    )
}