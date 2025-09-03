package mx.uacj.demo.mi_priemra_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import mx.uacj.demo.mi_priemra_app.ui.theme.Mi_priemra_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Mi_priemra_appTheme {
                Saludar("La Nacha")
            }
        }
    }
}

@Composable
fun Saludar(nombre: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello ${nombre}!",
        modifier = modifier
    )
    Text(
        text = "Esto es un segundo texto"
    )
}

@Composable
fun DistibucionColumna(texto: String){
    Column {
        Text(text = "Esto es un texto de ejemplo con ${texto}")
        Text(text = "Esto es un texto de ejemplo con ${texto}")
        Text(text = "Esto es un texto de ejemplo con ${texto}")
    }
}

@Composable
fun DistribucionFila(texto: String){
    Row {
        Text(text = "Esto es un texto de ejemplo con ${texto}")
        Text(text = "Esto es un texto de ejemplo con ${texto}")
        Text(text = "Esto es un texto de ejemplo con ${texto}")
    }
}

@Preview(showBackground = true)
@Composable
fun PrevisualizacionDistribucionFila(){
    Mi_priemra_appTheme {
        DistribucionFila("La Nacha")
    }
}

@Preview(showBackground = true)
@Composable
fun PrevisualizacionDistribucionColumna(){
    Mi_priemra_appTheme {
        DistibucionColumna("La Nacha")
    }
}

@Preview(showBackground = true)
@Composable
fun TelefonoPreview() {
    Mi_priemra_appTheme {
        Saludar("La Nacha")
    }
}