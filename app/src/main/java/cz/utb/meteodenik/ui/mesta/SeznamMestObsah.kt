package cz.utb.meteodenik.ui.mesta

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cz.utb.meteodenik.R
import cz.utb.meteodenik.data.nastaveni.JednotkaTeploty
import cz.utb.meteodenik.model.Mesto
import cz.utb.meteodenik.model.MestoSPocasim
import cz.utb.meteodenik.model.NalezeneMesto

@Composable
fun SeznamMestObsah(
    stav: MestaUiState,
    onHledanyTextZmenen: (String) -> Unit,
    onVyhledej: () -> Unit,
    onPridejMesto: (NalezeneMesto) -> Unit,
    onSmazMesto: (Mesto) -> Unit,
    onZkusitZnovu: () -> Unit,
    onMestoKliknuto: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        if (stav.nacitaSe) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = stav.hledanyText,
                onValueChange = onHledanyTextZmenen,
                label = { Text(stringResource(R.string.hledat_mesto_napoveda)) },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = onVyhledej,
                enabled = stav.hledanyText.trim().length >= 2
            ) {
                Text(stringResource(R.string.akce_hledat))
            }
        }

        if (stav.navrhy.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Column {
                    stav.navrhy.forEachIndexed { index, nalezene ->
                        val podtitul = listOfNotNull(nalezene.kraj, nalezene.stat).joinToString(", ")
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onPridejMesto(nalezene) }
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Text(text = nalezene.nazev, style = MaterialTheme.typography.titleSmall)
                            if (podtitul.isNotEmpty()) {
                                Text(
                                    text = podtitul,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        if (index < stav.navrhy.lastIndex) {
                            HorizontalDivider()
                        }
                    }
                }
            }
        }

        val duvod = stav.chyba
        if (duvod != null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(duvod.textProUzivatele()),
                    modifier = Modifier.weight(1f)
                )
                Button(onClick = onZkusitZnovu) {
                    Text(stringResource(R.string.akce_zkusit_znovu))
                }
            }
        }

        if (stav.mesta.isEmpty() && !stav.nacitaSe) {
            Text(
                text = stringResource(R.string.seznam_prazdny),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn {
                items(stav.mesta, key = { it.mesto.id }) { radek ->
                    MestoKarta(
                        radek = radek,
                        jednotka = stav.jednotka,
                        onSmazat = { onSmazMesto(radek.mesto) },
                        modifier = Modifier.clickable { onMestoKliknuto(radek.mesto.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun MestoKarta(
    radek: MestoSPocasim,
    jednotka: JednotkaTeploty,
    onSmazat: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = radek.mesto.nazev, style = MaterialTheme.typography.titleMedium)
                val pocasi = radek.pocasi
                if (pocasi == null) {
                    Text(stringResource(R.string.teplota_chybi))
                } else {
                    Teplota(stupneC = pocasi.teplotaC, jednotka = jednotka)
                }
            }
            TextButton(onClick = onSmazat) {
                Text(stringResource(R.string.akce_smazat))
            }
        }
    }
}