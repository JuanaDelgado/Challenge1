package ort.tp3.androidstudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import ort.tp3.androidstudio.pages.LoginScreen
import ort.tp3.androidstudio.pages.RegisterScreen
import ort.tp3.androidstudio.pages.WelcomeScreen
import ort.tp3.androidstudio.ui.theme.AndroidStudioTheme
import ort.tp3.androidstudio.ui.theme.poppinsFonts

//Defino una clase que se llama Actividad principal
// : Significa herencia o extencion/implements
//MainActivity implementa o hereda ComponentActivity
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidStudioTheme {
                //Es un objeto que me determina una estructrua de
                //todo lo que puedo poner en una pantalla
                //Es una forma rapida de construir una pantalla
                //El modificador es algo que ya me viene, que lo tienen todos los composables.
                //Es un objeto que contiene un montón de atributos o propiedades de ese composable.
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting( name = "Android",
                        modifier = Modifier.padding(innerPadding) ) }
            }
        }
    }
}

//Mi sistema de diseño
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    WelcomeScreen()
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AndroidStudioTheme {
        Greeting("Android")
    }
}