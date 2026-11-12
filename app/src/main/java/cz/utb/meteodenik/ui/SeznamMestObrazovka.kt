package cz.utb.meteodenik.ui

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cz.utb.meteodenik.DetailMestaActivity
import cz.utb.meteodenik.R
import cz.utb.meteodenik.ZaznamUlozenReceiver
import cz.utb.meteodenik.model.UKAZKOVA_MESTA

@Composable
fun SeznamMestObrazovka() {
    val context = LocalContext.current

    Column {
        // Volání karty pro polohu
        PolohaKarta(onPolohaPovolena = {})

        // Dynamický titulek s počtem
        val pocet = UKAZKOVA_MESTA.size
        Text(
            text = stringResource(
                R.string.seznam_titulek_pocet,
                androidx.compose.ui.res.pluralStringResource(R.plurals.pocet_zaznamu, pocet, pocet)
            ),
            style = androidx.compose.material3.MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp)
        )

        // Dynamické vykreslení seznamu měst
        UKAZKOVA_MESTA.forEach { mesto ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        // Explicitní intent, který předává data KONKRÉTNÍHO města
                        val intent = Intent(context, DetailMestaActivity::class.java).apply {
                            putExtra(DetailMestaActivity.EXTRA_MESTO, mesto.nazev)
                            putExtra(DetailMestaActivity.EXTRA_TEPLOTA, mesto.teplota)
                        }
                        context.startActivity(intent)
                    }
                    .padding(16.dp)
            ) {
                Text(text = mesto.nazev)
                Text(text = stringResource(R.string.teplota_format, mesto.teplota))
            }
        }

        // Původní tlačítko pro test BroadcastReceiveru z minula
        Button(
            onClick = {
                context.sendBroadcast(
                    Intent(ZaznamUlozenReceiver.ACTION_ZAZNAM_ULOZEN).apply {
                        setPackage(context.packageName)
                        putExtra(ZaznamUlozenReceiver.EXTRA_MESTO, "Zlín")
                    }
                )
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text(stringResource(R.string.poslat_zpravu))
        }
    }
}