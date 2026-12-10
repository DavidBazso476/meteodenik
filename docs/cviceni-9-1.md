# Cvičení 9.1 — Důkaz neblokujícího načítání

## 1. Test plynulosti UI
Po klepnutí na tlačítko „Načti historii“ tlačítko zšedlo, zobrazil se indikátor načítání a seznam měst šlo po celé 2 sekundy plynule scrollovat bez zamrznutí UI. Po 2 sekundách se zobrazilo 7 teplot (při opakovaném pokusu i stav „Chyba: Historie není k dispozici“) a tlačítko se opět zpřístupnilo.

## 2. Výpis vláken z Logcatu (`tag:HistorieVlakna`)
```text
2026-12-10 17:40:00.383 27687-27687 HistorieVlakna          cz.utb.meteodenik                    D  ViewModel před voláním: main
2026-12-10 17:40:00.384 27687-27726 HistorieVlakna          cz.utb.meteodenik                    D  withContext začátek: DefaultDispatcher-worker-3
2026-12-10 17:40:02.401 27687-27726 HistorieVlakna          cz.utb.meteodenik                    D  withContext konec: DefaultDispatcher-worker-3