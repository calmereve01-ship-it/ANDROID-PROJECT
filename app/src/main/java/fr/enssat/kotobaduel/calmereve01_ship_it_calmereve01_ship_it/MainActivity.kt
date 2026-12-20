package fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.data.repository.DemoGameRepository
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.ui.GameViewModel
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.ui.KanjiDuelApp
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.ui.theme.KanjiDuelTheme

class MainActivity : ComponentActivity() {
    private val gameViewModel: GameViewModel by viewModels {
        GameViewModel.Factory(DemoGameRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KanjiDuelTheme {
                KanjiDuelApp(viewModel = gameViewModel)
            }
        }
    }
}
