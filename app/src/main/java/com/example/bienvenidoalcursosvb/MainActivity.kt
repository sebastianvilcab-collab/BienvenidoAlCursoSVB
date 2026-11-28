package com.example.bienvenidoalcursosvb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.Modifier
import com.example.bienvenidoalcursosvb.ui.theme.BienvenidoAlCursoSVBTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BienvenidoAlCursoSVBTheme {
                TarjetaPresentacionSVB(
                    modifier = Modifier.safeDrawingPadding()
                )
            }
        }
    }
}