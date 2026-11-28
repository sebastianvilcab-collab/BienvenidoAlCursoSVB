package com.example.bienvenidoalcursosvb

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bienvenidoalcursosvb.ui.theme.BienvenidoAlCursoSVBTheme

private val fondoSVB = Color(0xFFD2E8D4)
private val verdeSVB = Color(0xFF006D3B)
private val textoSVB = Color(0xFF101C13)

@Composable
fun TarjetaPresentacionSVB(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoSVB)
            .then(modifier)
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = (-42).dp)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.logo_android_svb),
                contentDescription = "Logotipo de Android",
                modifier = Modifier.size(120.dp)
            )

            Text(
                text = "Sebastian Vilca Banda",
                color = textoSVB,
                fontSize = 46.sp,
                lineHeight = 56.sp,
                fontWeight = FontWeight.Light,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Android Developer Extraordinaire",
                color = verdeSVB,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(start = 16.dp, end = 16.dp, bottom = 46.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            ContactoSVB(Icons.Default.Phone, "+51 928 741 028")
            ContactoSVB(Icons.Default.Share, "@AndroidDev")
            ContactoSVB(Icons.Default.Email, "sebas.vilca.b@android.com")
        }
    }
}

@Composable
private fun ContactoSVB(icono: ImageVector, dato: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = verdeSVB,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(24.dp))
        Text(
            text = dato,
            color = textoSVB,
            fontSize = 15.sp
        )
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 800)
@Composable
fun TarjetaPresentacionPreviewSVB() {
    BienvenidoAlCursoSVBTheme {
        TarjetaPresentacionSVB()
    }
}