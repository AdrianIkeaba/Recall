package com.ghostdev.recall.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ghostdev.recall.ui.theme.dmSansFontFamily
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun BaseFilledButton(
    modifier: Modifier = Modifier,
    text: String,
    buttonColor: Color,
    enabled: Boolean,
    isLoading: Boolean = false,
    onClick: () -> Unit
) {
    Button(
        onClick = { onClick() },
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = buttonColor,
            disabledContainerColor = Color(0xFF9E9E9E),
            disabledContentColor = Color.White,
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(6.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color = Color.White,
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))
        }

        Text(
            modifier = Modifier,
            text = text,
            style = TextStyle(
                color = Color.White,
                fontSize = 16.sp,
                fontStyle = FontStyle.Normal,
                fontFamily = dmSansFontFamily()
            )
        )
    }
}

@Preview
@Composable
fun BaseFilledButtonPreview() {
    BaseFilledButton(
        text = "Continue with Google",
        buttonColor = Color.Black,
        enabled = true,
        onClick = { }
    )
}