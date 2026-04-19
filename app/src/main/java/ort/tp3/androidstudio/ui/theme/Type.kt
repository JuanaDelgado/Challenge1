package ort.tp3.androidstudio.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.Font
import ort.tp3.androidstudio.R

//Armo una nueva fuente de familia
//val poppinFonts = FontFamily(
val poppinsFonts = FontFamily(
    //La agrego como librería. Con R accedo a font y a poppins..
    //Le digo que sea semibold
    Font(R.font.poppins_semi_bold, FontWeight.SemiBold),
    Font(R.font.poppins_regular, FontWeight.Normal)
)


// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        //Aca cambio el por defecto por poppinsFont
        fontFamily = poppinsFonts,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    // Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = poppinsFonts,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
        /*
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
        )
         */
)