# Žádost o polohu (UX stavy)

| Stav | Vysvětlení chování | Screenshot |
|---|---|---|
| **1. Neznámý (první klik)** | Systém ukáže nativní dialog s žádostí. | `docs/stav1.png` |
| **2. Rationale (vysvětlení)** | Po prvním zamítnutí ukážeme uživateli vlastní text s vysvětlením, proč polohu potřebujeme (k vyhledání města) dřív, než se znovu zavolá dialog. | `docs/stav2.png` |
| **3. Trvalé zamítnutí** | Po druhém zamítnutí už systém dialog neukáže. Zobrazíme text, že aplikace funguje i bez polohy, a nabídneme tlačítko "Otevřít nastavení". | `docs/stav3.png` |
| **4. Povoleno** | Aplikace má oprávnění. Přes LocationManager se načtou a zobrazí souřadnice, případně se ošetří null hodnota. | `docs/stav4.png` |

## Proč ACCESS_COARSE_LOCATION a ne ACCESS_FINE_LOCATION?
Pro aplikaci typu MeteoDeník je důležité znát pouze přibližnou oblast (město), pro kterou chceme stáhnout předpověď počasí. K tomu plně dostačuje `ACCESS_COARSE_LOCATION` s přesností na úroveň bloku domů či města (řádově cca 3 km²). `ACCESS_FINE_LOCATION` (přesnost na metry přes GPS čip) by zbytečně spotřebovávalo víc baterie a znamenalo by větší a neopodstatněný zásah do soukromí uživatele.