package ort.tp3.androidstudio.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ort.tp3.androidstudio.ui.theme.poppinsFonts

@Composable
fun ButtonSignIn(){
    Button(onClick = {},
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1F41BB))
    ) {
        Text(
            text = "Sign in",
            fontSize = 20.sp,
            fontFamily = poppinsFonts,
            fontWeight = FontWeight.SemiBold
        )
    }
}