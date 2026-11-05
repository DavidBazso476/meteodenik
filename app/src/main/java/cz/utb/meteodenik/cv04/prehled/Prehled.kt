package cz.utb.meteodenik.cv04.prehled

// 1. Obyčejná třída s private fieldy a gettery/settery -> data class
data class Mesto(val nazev: String, val teplota: Double) {
    // 2. String templates (Místo sčítání přes +)
    fun popis(): String = "$nazev: ${teplota.jakoCelsia()}"
}

// 2. Extension funkce pro formátování (voláme ji jako metodu na jakémkoliv Double)
fun Double.jakoCelsia(): String = "$this C"

// 3. Sealed interface namísto 3 nezávislých (a nebezpečných) booleanů
sealed interface StavPrehledu {
    data object Nacita : StavPrehledu
    data object Chyba : StavPrehledu
    data object Prazdno : StavPrehledu
    data class Hotovo(val mesta: List<Mesto>) : StavPrehledu
}

// 6. Přesunutí seznamu do primárního konstruktoru (immutable List)
class Prehled(private val mesta: List<Mesto>) {

    // Výchozí stav nastavíme na "Hotovo" (v reálné aplikaci by se měnil, zde slouží pro ukázku)
    var stav: StavPrehledu = StavPrehledu.Hotovo(mesta)

    fun textStavu(): String = when (val s = stav) {
        // 3. when bez 'else' větve. Kompilátor ví, že jsme pokryli všechny možnosti.
        is StavPrehledu.Nacita -> "Načítám…"
        is StavPrehledu.Chyba -> "Chyba"
        is StavPrehledu.Prazdno -> "Nic tu není"
        is StavPrehledu.Hotovo -> "Měst: ${s.mesta.size}"
    }

    // 4. Kolekce místo for-cyklu. Hledáme prvek s maximální teplotou, pokud je seznam prázdný, vrátí null.
    fun nejteplejsi(): Mesto? = mesta.maxByOrNull { it.teplota }

    fun vypis() {
        // 5. Žádné indexování s i a žádné .get(i)
        for (m in mesta) {
            println(m.popis())
        }

        println(textStavu())

        // Funkce nejteplejsi() nám může vrátit null (pokud by seznam byl prázdný).
        // Zde si díky 'if (nej != null)' Kotlin udělá "smart cast" a bezpečně ví,
        // že 'nej' uvnitř bloku už null být nemůže, takže nevyžaduje '!!' nebo '?.'.
        val nej = nejteplejsi()
        if (nej != null) {
            println("Nejtepleji: ${nej.nazev} (${nej.teplota.jakoCelsia()})")
        }
    }
}

fun main() {
    // 6. Inicializace přes jediné listOf()
    val p = Prehled(
        listOf(
            Mesto("Zlín", 21.4),
            Mesto("Brno", 23.0),
            Mesto("Otrokovice", 20.9)
        )
    )
    p.vypis()
}