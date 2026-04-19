package ort.tp3.androidstudio.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun SocialButton(
    iconRes: Int,
    onClick: () -> Unit
){
    Surface (
        onClick = onClick,
        modifier = Modifier.size(width = 60.dp, height = 44.dp),
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFFECECEC)
    ){
        Box(
            //Para que todo el contenido quede centrado
            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}