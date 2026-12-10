package cz.utb.meteodenik.ui.mesta

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.work.WorkManager
import cz.utb.meteodenik.prace.Planovac
import java.util.Locale

@Composable
fun HistorieSekce(
    modifier: Modifier = Modifier,
    viewModel: HistorieViewModel = hiltViewModel()
) {
    val stav by viewModel.stav.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val stavyUlohy by remember(context) {
        WorkManager.getInstance(context)
            .getWorkInfosForUniqueWorkFlow(Planovac.JMENO_HISTORIE_AKTUALIZACE)
    }.collectAsStateWithLifecycle(initialValue = emptyList())

    val stavUlohyText = stavyUlohy.firstOrNull()?.state?.name ?: "NENAPLÁNOVÁNO"

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { viewModel.nactiHistorii() },
                enabled = !stav.nacitaSe
            ) {
                Text("Načti historii")
            }
            Button(onClick = { Planovac.naplanujAktualizaciHistorie(context) }) {
                Text("Naplánovat historii")
            }
        }

        Text(
            text = "Stav úlohy: $stavUlohyText",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 6.dp)
        )

        when {
            stav.nacitaSe -> {
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )
            }
            stav.chyba != null -> {
                Text(
                    text = "Chyba: ${stav.chyba}",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            stav.hodnoty.isNotEmpty() -> {
                val textHodnot = stav.hodnoty.joinToString(", ") {
                    String.format(Locale.getDefault(), "%.1f °C", it)
                }
                Text(
                    text = textHodnot,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}