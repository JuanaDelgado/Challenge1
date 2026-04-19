package ort.tp3.androidstudio.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ort.tp3.androidstudio.R
import ort.tp3.androidstudio.components.ButtonLogin
import ort.tp3.androidstudio.components.ButtonRegister
import ort.tp3.androidstudio.ui.theme.poppinsFonts

@Composable
fun WelcomeScreen (){
    Column (
        modifier = Modifier.fillMaxSize().padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Image(
            painter = painterResource(id = R.drawable.welcome_image),
            contentDescription = "Welcome Image"
        )
        Text(
            text = "Discover Your\n Dream Job here",
            textAlign = TextAlign.Center,
            fontFamily = poppinsFonts,
            fontSize = 35.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1F41BB)
        )
        Text(
            text = "Explore all the existing job roles based on your\n interest and study major",
            textAlign = TextAlign.Center,
            fontFamily = poppinsFonts,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
        )
        Row{
            ButtonLogin()
            ButtonRegister()
        }

    }
}