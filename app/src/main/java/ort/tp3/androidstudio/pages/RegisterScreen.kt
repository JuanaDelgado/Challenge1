package ort.tp3.androidstudio.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ort.tp3.androidstudio.R
import ort.tp3.androidstudio.components.ButtonSignIn
import ort.tp3.androidstudio.components.ButtonSignUp
import ort.tp3.androidstudio.components.InputConfirmPassword
import ort.tp3.androidstudio.components.InputEmail
import ort.tp3.androidstudio.components.InputPassword
import ort.tp3.androidstudio.components.SocialButton
import ort.tp3.androidstudio.ui.theme.poppinsFonts

@Composable
fun RegisterScreen (){
    Column (
        modifier = Modifier.fillMaxSize().padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = "Create Account",
            fontFamily = poppinsFonts,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F41BB)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "Create an account so you can explore all the \nexisting jobs",
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
            fontFamily = poppinsFonts,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.width(50.dp))
        InputEmail()
        Spacer(modifier = Modifier.width(20.dp))
        InputPassword()
        Spacer(modifier = Modifier.width(20.dp))
        InputConfirmPassword()
        Spacer(modifier = Modifier.width(30.dp))
        ButtonSignUp()
        Spacer(modifier = Modifier.width(40.dp))
        Text(
            text = "Already have an account",
            fontFamily = poppinsFonts,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.width(30.dp))
        Text(
            text = "Or continue with",
            fontFamily = poppinsFonts,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1F41BB)
        )
        Spacer(modifier = Modifier.width(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            SocialButton(iconRes = R.drawable.google_image) { }
            Spacer(modifier = Modifier.width(10.dp))
            SocialButton(iconRes = R.drawable.apple_image) { }
            Spacer(modifier = Modifier.width(10.dp))
            SocialButton(iconRes = R.drawable.facebook_image) { }
        }
    }
}