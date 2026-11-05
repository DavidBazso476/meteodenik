# Lekce 05 – tabulka životního cyklu

| Scénář | Můj předpoklad | Skutečnost z Logcatu | Proč se to liší |
|---|---|---|---|
| 1. Start aplikace z ikony | onCreate -> onStart -> onResume | onCreate (savedInstanceState = null) -> onStart -> onResume | Předpoklad byl správný. Aplikace startuje čistá, instance se vytváří úplně od nuly (proto je Bundle null). |
| 2. Rotace displeje | onPause -> onStop | onPause -> onStop -> onDestroy (isFinishing = false) -> onCreate (savedInstanceState = Bundle[...]) -> onStart -> onResume | Čekal bych, že se obrazovka jen otočí. Systém ale starou instanci zcela zničí (aby mohl nahrát jiné UI rozvržení) a ihned vytvoří novou. Proto `isFinishing = false` a nová aktivita dostane dříve uložený stav (Bundle není null). |
| 3. Stisk Home | onPause -> onStop -> onDestroy | onPause -> onStop | Aktivita se neničí (bez onDestroy). Jde pouze na pozadí do stavu Stopped a proces stále žije v paměti. |
| 4. Návrat do aplikace | onCreate -> onStart -> onResume | onRestart -> onStart -> onResume | Aktivita celou dobu žila na pozadí, takže se nevolá onCreate (nestaví se od nuly), ale probouzí se přes onRestart. |
| 5. Stisk Zpět na MainActivity | onPause -> onStop -> onDestroy | onPause -> onStop | Od Androidu 12 stisk Zpět na kořenové (hlavní) aktivitě aplikaci nezabíjí, ale přesune ji na pozadí stejně jako tlačítko Home. Tím se urychluje její další spuštění. |
| 6. adb shell am kill na pozadí + návrat | Zavolá se onDestroy a pak znovu onCreate. | Při zabití nepřišlo ŽÁDNÉ onDestroy. Po návratu: onCreate (savedInstanceState = Bundle[...]) -> onStart -> onResume | Zabití procesu systémem je násilné (došla paměť), takže nezbyl čas na spuštění callbacku onDestroy. Při opětovném otevření ale systém obnoví obrazovku z uloženého stavu (Bundle není null). |