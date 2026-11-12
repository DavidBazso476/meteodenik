package cz.utb.meteodenik.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import cz.utb.meteodenik.R

private const val TAG = "Cyklus"

@Composable
fun DetailObrazovka(mesto: String, teplota: Double) {
    Column {
        Text(
            text = if (teplota.isNaN()) {
                stringResource(R.string.teplota_chybi)
            } else {
                // Tady předáváme oba parametry najednou
                stringResource(R.string.detail_souhrn, mesto, teplota)
            }
        )
        SdiletTlacitko(mesto, teplota)
    }
}

@Composable
fun SdiletTlacitko(mesto: String, teplota: Double) {
    val context = LocalContext.current
    val text = stringResource(R.string.sdileny_text, mesto, teplota)

    Button(onClick = {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        try {
            context.startActivity(Intent.createChooser(sendIntent, null))
        } catch (e: ActivityNotFoundException) {
            Log.w(TAG, "Na tomto zařízení není nic, co by umělo přijmout text", e)
        }
    }) {
        Text(stringResource(R.string.sdilet_zaznam))
    }
}