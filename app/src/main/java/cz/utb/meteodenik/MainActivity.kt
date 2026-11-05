package cz.utb.meteodenik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cz.utb.meteodenik.ui.theme.MeteoDenikTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeteoDenikTheme { // Pokud ti tohle svítí červeně, použij název tvé Theme (např. MeteodenikTheme)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // 4. Zapojení
                    MeteoObrazovka(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// 3. Vlastní composable funkce
@Composable
fun MeteoObrazovka(modifier: Modifier = Modifier) {
    // 5. Stav - pamatuje si, jestli už uživatel kliknul.
    // POZOR: Pokud ti 'by' svítí červeně, klikni na něj a dej Alt+Enter -> Import 'getValue' a 'setValue'
    var zapsano by remember { mutableStateOf(false) }

    Column(modifier = modifier.padding(16.dp)) {
        Text(
            // 6. Výběr textu podle stavu (bez natvrdo napsaných textů)
            text = if (zapsano) {
                stringResource(R.string.text_po_kliknuti)
            } else {
                stringResource(R.string.uvodni_text)
            },
            // 7. Barva z motivu (bez HEX kódu)
            color = MaterialTheme.colorScheme.primary
        )

        Button(
            // Při kliknutí se stav změní na true a obrazovka se sama překreslí
            onClick = { zapsano = true }
        ) {
            Text(text = stringResource(R.string.akce_zmen_text))
        }
    }
}

// Úprava náhledu (Preview)
@Preview(showBackground = true)
@Composable
fun MeteoObrazovkaPreview() {
    MeteoDenikTheme { // Stejně jako nahoře, použij název tvé Theme
        MeteoObrazovka()
    }
}