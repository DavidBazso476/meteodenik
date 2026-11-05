Cvičení 4.1 — Dekompilační protokol
Tabulka konstrukcí Kotlinu
Co jsem napsal v Kotlinu	Generovaný člen (podpis v Javě)	Kolik řádků bych psal v Javě ručně
data class Zapis(val mesto: String, val teplota: Double, val poznamka: String = "")	Zapis(String, double, String), pomocný konstruktor Zapis(String, double, String, int, DefaultConstructorMarker), gettery getMesto(), getTeplota(), getPoznamka(), component1(), component2(), component3(), copy(String, double, String), copy$default(Zapis, String, double, String, int, Object), equals(Object), hashCode(), toString()	Přibližně 50–70 řádků
object Prevody	Singleton INSTANCE, privátní konstruktor Prevody(), konstanta ABSOLUTNI_NULA a metoda naFahrenheita(double)	Přibližně 10–15 řádků
fun Double.zaokrouhlenoNaDesetiny(): Double	public static final double zaokrouhlenoNaDesetiny(double $this$zaokrouhlenoNaDesetiny) ve třídě PitvaKt	Přibližně 3–5 řádků
fun prumer(zapisy: List<Zapis>, vyber: (Zapis) -> Double): Double	public static final double prumer(List zapisy, Function1 vyber) ve třídě PitvaKt	Přibližně 8–12 řádků
suspend fun nactiPoZdrzeni(zapisy: List<Zapis>): List<Zapis>	public static final Object nactiPoZdrzeni(List zapisy, Continuation $completion) ve třídě PitvaKt; pomocná implementace ContinuationImpl s metodou invokeSuspend(Object)	Přibližně 15–25 řádků

Počet ručně psaných řádků v Javě je orientační. Nezahrnuje metadata a pomocný kód přidaný kompilátorem.

Odpovědi na otázky
1. Kolik metod má dekompilovaná třída Zapis a které z nich nemají ve zdrojovém kódu Kotlinu ani náznak?

Třída Zapis obsahuje 11 běžných metod: tři gettery, tři metody componentN(), metodu copy(), pomocnou statickou metodu copy$default(), metody equals(), hashCode() a toString(). Žádnou z těchto metod nemusím ve zdrojovém Kotlinu definovat ručně, protože je kompilátor vytvoří automaticky. Konstruktory počítám zvlášť, jak požaduje zadání.

2. Proč má Zapis v dekompilované podobě konstruktor navíc — ten s parametry int a DefaultConstructorMarker?

Kotlin generuje pomocný konstruktor Zapis(String, double, String, int, DefaultConstructorMarker), aby podporoval výchozí hodnoty parametrů. Parametr int obsahuje bitovou masku, která určuje, které argumenty mají použít výchozí hodnotu, a DefaultConstructorMarker pomáhá odlišit tento konstruktor od běžného. V tomto případě se mechanismus používá pro parametr poznamka, jehož výchozí hodnotou je prázdný řetězec "".

3. Jaký je první parametr metody zaokrouhlenoNaDesetiny a co z toho plyne pro to, jestli je funkce polymorfní?

První parametr se v dekompilátu jmenuje $this$zaokrouhlenoNaDesetiny a má primitivní typ double. Představuje hodnotu, na které je rozšiřující funkce Double zavolána. Funkce se převede na statickou metodu třídy PitvaKt, takže se nejedná o virtuální polymorfní volání a implementace se nevybírá podle skutečného typu objektu za běhu.

4. Jaký typ má druhý parametr funkce prumer a co to prozrazuje o tom, jak JVM reprezentuje funkci jako hodnotu?

Druhý parametr vyber má v dekompilátu typ kotlin.jvm.functions.Function1, tedy funkční rozhraní reprezentující funkci s jedním argumentem. Kompilátor na tomto parametru volá metodu invoke() a její výsledek převádí na Number a následně na double. To ukazuje, že JVM reprezentuje předanou funkci jako objekt implementující funkční rozhraní, nikoliv jako samostatnou nativní funkci.

5. Co se stalo s návratovým typem funkce nactiPoZdrzeni a proč se v ní objevil switch?

Návratový typ List<Zapis> se v JVM signatuře změnil na Object a funkce dostala navíc parametr Continuation, který umožňuje pozastavení a obnovení vykonávání. Kompilátor vytvoř