// MainActivity.kt
package com.ute.catalogo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.ute.catalogo.model.mascotasDeMuestra
import com.ute.catalogo.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                // ◀ CAMBIA AQUÍ para probar cada paso del refugio de mascotas:
                // (deja SOLO una línea activa; descomenta la que quieras ver)
                //Paso01_ViewModelScreen()
                //TarjetaMascotaSimpleCanar(mascotasDeMuestra.first())
                //Paso02_UiStateScreen()
                Paso03_NavigationCanarScreen()   // ← paso activo (lista, detalle, perfil y especies)
                //Paso04_Preview()
                //Paso04_DetalleScreen()  ← solo para preview, la nav lo llama
                //Paso05_RetrofitScreen()
                //Paso06_CompletoScreen()

            }
        }
    }
}
