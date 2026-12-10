package cz.utb.meteodenik.ui.mesta

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.utb.meteodenik.data.DuvodSelhani
import cz.utb.meteodenik.data.MeteoRepository
import cz.utb.meteodenik.data.VysledekSite
import cz.utb.meteodenik.data.nastaveni.JednotkaTeploty
import cz.utb.meteodenik.data.nastaveni.Nastaveni
import cz.utb.meteodenik.model.Mesto
import cz.utb.meteodenik.model.NalezeneMesto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MestaViewModel @Inject constructor(
    private val repository: MeteoRepository,
    private val nastaveni: Nastaveni
) : ViewModel() {

    private data class StavAkce(
        val nacitaSe: Boolean = false,
        val chyba: DuvodSelhani? = null,
        val hledanyText: String = "",
        val navrhy: List<NalezeneMesto> = emptyList()
    )

    private val stavAkce = MutableStateFlow(StavAkce())

    val uiState: StateFlow<MestaUiState> = combine(
        repository.sledujMesta(),   // z Roomu
        nastaveni.jednotka,         // z DataStore
        stavAkce                    // z paměti
    ) { mesta, jednotka, akce ->
        MestaUiState(
            mesta = mesta,
            jednotka = jednotka,
            nacitaSe = akce.nacitaSe,
            chyba = akce.chyba,
            hledanyText = akce.hledanyText,
            navrhy = akce.navrhy
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MestaUiState(nacitaSe = true)
    )

    init {
        obnov()
    }

    fun obnov(vynutit: Boolean = false) {
        viewModelScope.launch {
            stavAkce.update { it.copy(nacitaSe = true, chyba = null) }
            val chyba = repository.obnovPocasi(vynutit)
            stavAkce.update { it.copy(nacitaSe = false, chyba = chyba) }
        }
    }

    fun prepniJednotku() {
        viewModelScope.launch {
            val nova = if (uiState.value.jednotka == JednotkaTeploty.CELSIUS) {
                JednotkaTeploty.FAHRENHEIT
            } else {
                JednotkaTeploty.CELSIUS
            }
            nastaveni.nastavJednotku(nova)
        }
    }

    fun onHledanyTextZmenen(text: String) {
        stavAkce.update { it.copy(hledanyText = text) }
    }

    fun vyhledejMesta() {
        val dotaz = stavAkce.value.hledanyText.trim()
        if (dotaz.length < 2) return
        viewModelScope.launch {
            stavAkce.update { it.copy(nacitaSe = true, chyba = null) }
            when (val vysledek = repository.najdiMesta(dotaz)) {
                is VysledekSite.Uspech -> {
                    stavAkce.update { it.copy(nacitaSe = false, navrhy = vysledek.data) }
                }
                is VysledekSite.Selhani -> {
                    stavAkce.update {
                        it.copy(nacitaSe = false, chyba = vysledek.duvod, navrhy = emptyList())
                    }
                }
            }
        }
    }

    fun pridejMesto(nalezene: NalezeneMesto) {
        viewModelScope.launch {
            // Jen zápis do Roomu – seznam se aktualizuje sám přes Flow, bez volání obnov().
            repository.pridejMesto(nalezene)
            stavAkce.update { it.copy(hledanyText = "", navrhy = emptyList()) }
        }
    }

    fun smazMesto(mesto: Mesto) {
        viewModelScope.launch {
            repository.smazMesto(mesto)
        }
    }
}