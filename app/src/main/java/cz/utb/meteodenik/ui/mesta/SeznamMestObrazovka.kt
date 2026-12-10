package cz.utb.meteodenik.ui.mesta

import android.content.ContentUris
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.utb.meteodenik.R
import cz.utb.meteodenik.data.MestaKontrakt
import cz.utb.meteodenik.prace.Planovac

@Composable
fun SeznamMestObrazovka(
    onMestoKliknuto: (Int) -> Unit,
    viewModel: MestaViewModel = hiltViewModel(),
    providerVm: ProviderTestViewModel = hiltViewModel()
) {
    val stav by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Scaffold { insety ->
        Column(modifier = Modifier.padding(insety)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.mesta_titulek),
                    style = MaterialTheme.typography.headlineSmall
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    TlacitkoExportCsv(mesta = stav.mesta)
                    TextButton(onClick = viewModel::prepniJednotku) {
                        Text(stringResource(R.string.prepnout_jednotky))
                    }
                    TextButton(onClick = { viewModel.obnov(vynutit = true) }) {
                        Text(stringResource(R.string.akce_obnovit))
                    }
                }
            }
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = { Planovac.naplanujDenniAktualizaci(context) }) {
                    Text("Naplánovat aktualizaci")
                }
                Button(onClick = { Planovac.aktualizujHned(context) }) {
                    Text("Aktualizovat hned")
                }
            }
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = { providerVm.otestuj() }) {
                    Text("Provider: vše")
                }
                Button(onClick = {
                    providerVm.otestuj(ContentUris.withAppendedId(MestaKontrakt.URI_MESTA, 2L))
                }) {
                    Text("ID 2")
                }
                Button(onClick = {
                    providerVm.otestuj("content://cz.utb.meteodenik.provider/pocasi".toUri())
                }) {
                    Text("Chybné URI")
                }
            }
            HistorieSekce()
            SeznamMestObsah(
                stav = stav,
                onHledanyTextZmenen = viewModel::onHledanyTextZmenen,
                onVyhledej = viewModel::vyhledejMesta,
                onPridejMesto = viewModel::pridejMesto,
                onSmazMesto = viewModel::smazMesto,
                onZkusitZnovu = { viewModel.obnov(vynutit = true) },
                onMestoKliknuto = onMestoKliknuto
            )
        }
    }
}