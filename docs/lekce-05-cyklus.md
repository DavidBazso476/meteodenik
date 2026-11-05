# Životní cyklus (Předpoklad vs Skutečnost)

| Scénář | Můj předpoklad | Skutečnost z Logcatu (tag:Cyklus) | Proč se to liší / Vysvětlení |
|---|---|---|---|
| 1. Start aplikace | onCreate -> onStart -> onResume | onCreate(savedInstanceState=null) -> onStart -> onResume | Aplikace startuje čistá od nuly. |
| 2. Rotace displeje | onPause -> onStop | onPause -> onStop -> onDestroy(false) -> onCreate(Bundle) -> onStart -> onResume | Stará aktivita je zcela zničena a ihned je postavena nová. Dostane uložený Bundle. |
| 3. Tlačítko Home | onPause -> onStop -> onDestroy | onPause -> onStop | Aktivita jde jen na pozadí, neničí se. |
| 4. Návrat z Home | onCreate -> onStart | onRestart -> onStart -> onResume | Objekt už existuje, onCreate se přeskočí. |
| 5. Zpět (z detailu) | onPause -> onStop | onPause -> onStop -> onDestroy(true) | Uživatel detail cíleně opustil, už ho nebude potřebovat. |
| 6. Zabití procesu | - | (Po návratu): onCreate(Bundle) -> onStart -> onResume | Zabití systému nevyvolá onDestroy. Aplikace startuje znova, ale nese si uložený stav. |