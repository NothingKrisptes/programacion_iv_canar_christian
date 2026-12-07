// MainActivity.kt
package com.ute.componentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.ute.componentes.ui.components.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                //EjercicioBasicoTextField()
                //EjercicioTrapecio()
                //EjercicioBasicoTextFieldConteo()
                //ConteoConBoton()
                //EjercicioDescuentoCompra()
                // ◀ CAMBIA AQUÍ para probar cada paso:
                // Paso01_TextFieldScreen()
                // Paso02_CardScreen()
                // EjercicioBasicoLazyColumn()
                // Paso03_LazyColumnScreen()
                // EjercicioBasicoScaffold()
                // Paso04_ScaffoldScreen()
                // Paso05_NavBarScreen()
                Paso06_DialogosScreen()   // ← paso activo
            }
        }
    }
}