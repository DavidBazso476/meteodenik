package cz.utb.meteodenik.ui.detail

import android.content.res.Configuration
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.utb.meteodenik.R
import cz.utb.meteodenik.model.MeteoZaznam
import cz.utb.meteodenik.model.Mesto
import cz.utb.meteodenik.model.StavPocasi
import cz.utb.meteodenik.ui.ObrazekMestaViewModel
import cz.utb.meteodenik.ui.VyberObrazkuProMesto
import cz.utb.meteodenik.ui.popisStavu
import cz.utb.meteodenik.ui.theme.MeteoDenikTheme
import kotlinx.coroutines.flow.flowOf
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private val formatCasu: DateTimeFormatter = DateTimeFormatter.ofPattern("d. M. yyyy HH:mm")

@Composable
fun DetailObrazovka(
    onZpet: () -> Unit,
    viewModel: DetailViewModel = hiltViewModel(),
    obrazekVm: ObrazekMestaViewModel = hiltViewModel()
) {
    val stav by viewModel.uiState.collectAsStateWithLifecycle()
    val mestoId = stav.mesto?.id
    val adresa by remember(mestoId) {
        if (mestoId != null) obrazekVm.adresa(mestoId) else flowOf(null)
    }.collectAsStateWithLifecycle(initialValue = null)

    DetailObsah(
        stav = stav,
        obrazekAdresa = adresa,
        onObrazekVybran = { uri ->
            if (mestoId != null) obrazekVm.uloz(mestoId, uri.toString())
        },
        onZpet = onZpet
    )
}

@Composable
private fun DetailObsah(
    stav: DetailUiState,
    obrazekAdresa: String?,
    onObrazekVybran: (Uri) -> Unit,
    onZpet: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(modifier = modifier.fillMaxSize()) { insety ->
        Column(
            modifier = Modifier
                .padding(insety)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            val mesto = stav.mesto
            if (mesto == null) {
                Text(
                    text = stringResource(R.string.mesto_nezname),
                    style = MaterialTheme.typography.headlineMedium
                )
            } else {
                Text(
                    text = mesto.nazev,
                    style = MaterialTheme.typography.headlineMedium
                )

                val pocasi = stav.pocasi
                if (pocasi != null) {
                    val popis = stringResource(pocasi.stav.popisStavu())
                    Text(
                        text = stringResource(R.string.mesto_teplota_a_stav, pocasi.teplotaC, popis),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.detail_vlhkost, pocasi.vlhkostProcent),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = stringResource(R.string.detail_vitr, pocasi.rychlostVetruKmH),
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Text(
                        text = stringResource(R.string.detail_cas_mereni, pocasi.cas.format(formatCasu)),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                } else {
                    Text(
                        text = stringResource(R.string.teplota_chybi),
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                VyberObrazkuProMesto(
                    ulozenaAdresa = obrazekAdresa,
                    onVybrano = onObrazekVybran
                )
            }

            Button(
                onClick = onZpet,
                modifier = Modifier.padding(top = 24.dp)
            ) {
                Text(stringResource(R.string.zpet))
            }
        }
    }
}

@Preview(name = "Detail — světlá", showBackground = true)
@Preview(name = "Detail — tmavá", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun DetailObsahPreview() {
    MeteoDenikTheme {
        DetailObsah(
            stav = DetailUiState(
                mesto = Mesto(id = 1, nazev = "Zlín", sirka = 49.2265, delka = 17.6683),
                pocasi = MeteoZaznam(
                    cas = LocalDateTime.of(2026, 11, 26, 14, 15),
                    teplotaC = 24.3,
                    vlhkostProcent = 58,
                    rychlostVetruKmH = 12.4,
                    stav = StavPocasi.POLOJASNO
                )
            ),
            obrazekAdresa = null,
            onObrazekVybran = {},
            onZpet = {}
        )
    }
}

@Preview(name = "Detail — neexistující město", showBackground = true)
@Composable
private fun DetailObsahNeznamePreview() {
    MeteoDenikTheme {
        DetailObsah(
            stav = DetailUiState(mesto = null),
            obrazekAdresa = null,
            onObrazekVybran = {},
            onZpet = {}
        )
    }
}