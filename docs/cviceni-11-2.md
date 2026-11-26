# Cvičení 11.2 — Tři stavy UI a tři různé chyby

## 1. Bez připojení (`BEZ_PRIPOJENI`)
- **Způsob vyvolání:** Letadlový režim na emulátoru + kliknutí na Obnovit.
- **Snímek:** `cviceni-11-2-bez-pripojeni.png`
- **Logcat:**
  `<-- HTTP FAILED: java.net.ConnectException: Failed to connect to api.open-meteo.com/157.90.83.168:443. https://api.open-meteo.com/v1/forecast?latitude=49.2265&longitude=17.6683&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto (25ms)
2026-11-26 18:18:55.855 20032-20061 OkHttp                  cz.utb.meteodenik                    I  --> GET https://api.open-meteo.com/v1/forecast?latitude=49.1951&longitude=16.6068&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto
2026-11-26 18:18:55.855 20032-20061 OkHttp                  cz.utb.meteodenik                    I  --> END GET
2026-11-26 18:18:55.858 20032-20061 OkHttp                  cz.utb.meteodenik                    I  <-- HTTP FAILED: java.net.UnknownHostException: Unable to resolve host "api.open-meteo.com": No address associated with hostname. https://api.open-meteo.com/v1/forecast?latitude=49.1951&longitude=16.6068&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto (2ms)
2026-11-26 18:18:55.878 20032-20061 OkHttp                  cz.utb.meteodenik                    I  --> GET https://api.open-meteo.com/v1/forecast?latitude=49.8209&longitude=18.2625&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto
2026-11-26 18:18:55.878 20032-20061 OkHttp                  cz.utb.meteodenik                    I  --> END GET
2026-11-26 18:18:55.882 20032-20061 OkHttp                  cz.utb.meteodenik                    I  <-- HTTP FAILED: java.net.UnknownHostException: Unable to resolve host "api.open-meteo.com": No address associated with hostname. https://api.open-meteo.com/v1/forecast?latitude=49.8209&longitude=18.2625&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto (4ms)`

## 2. Server neodpovídá (`SERVER_NEODPOVIDA`)
- **Způsob vyvolání:** Dočasné `readTimeout(1, TimeUnit.MILLISECONDS)` v `Sit.kt`.
- **Snímek:** `cviceni-11-2-timeout.png`
- **Logcat:**
  `<-- HTTP FAILED: java.net.SocketTimeoutException: failed to connect to api.open-meteo.com/157.90.83.168 (port 443) from /10.0.2.16 (port 37198) after 1ms. https://api.open-meteo.com/v1/forecast?latitude=49.2265&longitude=17.6683&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto (44ms)
2026-11-26 18:24:47.110 20586-20616 OkHttp                  cz.utb.meteodenik                    I  --> GET https://api.open-meteo.com/v1/forecast?latitude=49.1951&longitude=16.6068&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto
2026-11-26 18:24:47.112 20586-20616 OkHttp                  cz.utb.meteodenik                    I  --> END GET
2026-11-26 18:24:47.309 20586-20616 OkHttp                  cz.utb.meteodenik                    I  <-- HTTP FAILED: java.net.SocketTimeoutException: failed to connect to api.open-meteo.com/157.90.83.168 (port 443) from /10.0.2.16 (port 37214) after 1ms. https://api.open-meteo.com/v1/forecast?latitude=49.1951&longitude=16.6068&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto (196ms)
2026-11-26 18:24:47.369 20586-20616 OkHttp                  cz.utb.meteodenik                    I  --> GET https://api.open-meteo.com/v1/forecast?latitude=49.8209&longitude=18.2625&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto
2026-11-26 18:24:47.370 20586-20616 OkHttp                  cz.utb.meteodenik                    I  --> END GET
2026-11-26 18:24:47.470 20586-20616 OkHttp                  cz.utb.meteodenik                    I  <-- HTTP FAILED: java.net.SocketTimeoutException: failed to connect to api.open-meteo.com/157.90.83.168 (port 443) from /10.0.2.16 (port 37230) after 1ms. https://api.open-meteo.com/v1/forecast?latitude=49.8209&longitude=18.2625&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto (81ms)`

## 3. Chyba požadavku (`CHYBA_POZADAVKU`, HTTP 404)
- **Způsob vyvolání:** Dočasná změna cesty na `@GET("v1/neexistuje")` v `MeteoApi.kt`.
- **Snímek:** `cviceni-11-2-chyba-404.png`
- **Logcat:**
  `<-- HTTP FAILED: java.net.SocketTimeoutException: failed to connect to api.open-meteo.com/157.90.83.168 (port 443) from /10.0.2.16 (port 37198) after 1ms. https://api.open-meteo.com/v1/forecast?latitude=49.2265&longitude=17.6683&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto (44ms)
2026-11-26 18:24:47.110 20586-20616 OkHttp                  cz.utb.meteodenik                    I  --> GET https://api.open-meteo.com/v1/forecast?latitude=49.1951&longitude=16.6068&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto
2026-11-26 18:24:47.112 20586-20616 OkHttp                  cz.utb.meteodenik                    I  --> END GET
2026-11-26 18:24:47.309 20586-20616 OkHttp                  cz.utb.meteodenik                    I  <-- HTTP FAILED: java.net.SocketTimeoutException: failed to connect to api.open-meteo.com/157.90.83.168 (port 443) from /10.0.2.16 (port 37214) after 1ms. https://api.open-meteo.com/v1/forecast?latitude=49.1951&longitude=16.6068&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto (196ms)
2026-11-26 18:24:47.369 20586-20616 OkHttp                  cz.utb.meteodenik                    I  --> GET https://api.open-meteo.com/v1/forecast?latitude=49.8209&longitude=18.2625&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto
2026-11-26 18:24:47.370 20586-20616 OkHttp                  cz.utb.meteodenik                    I  --> END GET
2026-11-26 18:24:47.470 20586-20616 OkHttp                  cz.utb.meteodenik                    I  <-- HTTP FAILED: java.net.SocketTimeoutException: failed to connect to api.open-meteo.com/157.90.83.168 (port 443) from /10.0.2.16 (port 37230) after 1ms. https://api.open-meteo.com/v1/forecast?latitude=49.8209&longitude=18.2625&current=temperature_2m%2Crelative_humidity_2m%2Cweather_code%2Cwind_speed_10m&timezone=auto (81ms)`

## Proč se chová letadlový režim a nesprávné URL stejně / různě
- **Nesprávná cesta na existujícím serveru** (`@GET("v1/neexistuje")`) dává **odlišnou hlášku** (`CHYBA_POZADAVKU`), protože síť i DNS fungují a server vrátí HTTP kód `404` (`HttpException`).
- **Neexistující doména** (`https://api.open-meteo.invalid/`) dává **stejnou hlášku** jako letadlový režim (`BEZ_PRIPOJENI`), protože v obou případech selže překlad DNS stejnou výjimkou `UnknownHostException` a aplikace z výjimky nerozliší, zda chybí internet, nebo doména neexistuje.