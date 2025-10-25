package mx.edu.utng.scv.security01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import mx.edu.utng.scv.security01.ui.theme.Security01Theme

import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import mx.edu.utng.scv.security01.navigation.NavigationGraph
import mx.edu.utng.scv.security01.navigation.Screen
import mx.edu.utng.scv.security01.ui.theme.Security01Theme
import mx.edu.utng.scv.security01.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    // ViewModel compartido en toda la app
    private val authViewModel: AuthViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
// Instalamos el splash screen del sistema
        installSplashScreen()
        super.onCreate(savedInstanceState)
        /**
         * setContent {} es donde &quot;arranca&quot; Compose
         *
         * IMPORTANTE: Todo lo que esté dentro de setContent
         * será UI declarativa con Compose.
         */
        setContent {
            Security01Theme {
// Surface es el contenedor base
                Surface(
                    modifier = Modifier.fillMaxSize(),

                    color = MaterialTheme.colorScheme.background
                ) {
                    SecurityApp()
                }
            }
        }
    }
}

/**
 * Composable principal de la aplicación
 *
 * ESTRUCTURA:
 * MainActivity -&gt; SecurityApp -&gt; NavigationGraph -&gt; Screens
 *
 * Es como una pirámide: la base (MainActivity) sostiene todo lo demás.
 */
@Composable
fun SecurityApp() {
    val navController = rememberNavController()
    NavigationGraph(
        navController = navController,
        startDestination = Screen.Splash.route
    )
}