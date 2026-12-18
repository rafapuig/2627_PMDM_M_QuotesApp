package es.rafapuig.pmdm.quotesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import es.rafapuig.pmdm.quotesapp.navigation.NavigationRoot
import es.rafapuig.pmdm.quotesapp.presentation.about.AboutScreen
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            QuotesAppTheme {
                NavigationRoot()
            }
        }
    }
}