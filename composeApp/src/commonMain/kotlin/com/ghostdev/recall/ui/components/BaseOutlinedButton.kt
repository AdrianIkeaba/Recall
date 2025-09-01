
package com.ghostdev.recall.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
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
fun BaseOutlinedButton(
    modifier: Modifier = Modifier,
    text: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = { onClick() },
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            disabledContainerColor = Color(0xFF9E9E9E),
            disabledContentColor = Color.White,
            contentColor = Color.White,
        ),
        shape = RoundedCornerShape(6.dp),
        border = BorderStroke(1.dp, Color.Black)
    ) {
        Text(
            modifier = Modifier,
            text = text,
            style = TextStyle(
                color = Color.Black,
                fontSize = 16.sp,
                fontStyle = FontStyle.Normal,
                fontFamily = dmSansFontFamily()
            )
        )
    }
}

@Preview
@Composable
fun BaseOutlinedButtonPreview() {
    BaseOutlinedButton(
        text = "Continue with Google",
        enabled = true,
        onClick = { }
    )
}