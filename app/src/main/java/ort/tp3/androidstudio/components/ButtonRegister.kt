package ort.tp3.androidstudio.components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ort.tp3.androidstudio.ui.theme.poppinsFonts

@Composable
fun ButtonRegister(){
    Button(onClick = {/*TODO*/},
        colors = ButtonDefaults.buttonColors(containerColor = Color.White)
        ) {
        Text(
            text = "Register",
            color = Color.Black,
            fontSize = 20.sp,
            fontFamily = poppinsFonts,
            fontWeight = FontWeight.SemiBold,
        )
    }
}