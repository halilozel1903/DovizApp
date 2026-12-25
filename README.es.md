# DovizApp

[![CI](https://github.com/halilozel1903/DovizApp/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/DovizApp/actions/workflows/ci.yml)
![Java 17](https://img.shields.io/badge/Java-17-E76F00)
![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)

[English](README.md) · [Türkçe](README.tr.md)

Una aplicación Android en Java que muestra a cuántos dólares estadounidenses, libras esterlinas, dólares canadienses, dinares kuwaitíes y liras turcas equivale hoy un euro.

| Tipos de hoy | Tema oscuro | En turco | Sin conexión: quedan los últimos tipos |
| :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/rates.png" width="220" alt="Tipos de hoy"> | <img src="docs/screenshots/dark.png" width="220" alt="Tema oscuro"> | <img src="docs/screenshots/turkish.png" width="220" alt="En turco"> | <img src="docs/screenshots/offline.png" width="220" alt="Sin conexión: quedan los últimos tipos"> |

Las capturas se hicieron en un emulador con los tipos de ese día.

## Funciones

- Carga los tipos al abrirse y cada vez que tocas **Actualizar**
- Muestra la fecha de los tipos, porque los bancos no los publican los fines de semana
- Si no hay conexión lo indica y conserva los tipos que ya tiene
- En español, inglés y turco, con los números y las fechas en el formato de tu idioma
- Tema claro y oscuro, con los colores de tu fondo de pantalla en Android 12 o posterior

## Cómo funciona

Los tipos vienen de [Frankfurter](https://frankfurter.dev), un servicio gratuito y de código abierto que reúne los tipos de referencia de los bancos centrales. No necesita clave, así que la aplicación funciona nada más clonarla.

| Archivo | Qué hace |
| --- | --- |
| [`RateService`](app/src/main/java/com/halil/ozel/dovizapp/RateService.java) | Descarga los tipos por HTTPS y lee el JSON |
| [`RatesViewModel`](app/src/main/java/com/halil/ozel/dovizapp/RatesViewModel.java) | Llama al servicio en segundo plano y conserva el resultado al girar la pantalla |
| [`MainActivity`](app/src/main/java/com/halil/ozel/dovizapp/MainActivity.java) | Muestra el estado del view model |

Los tipos de referencia son informativos. Un banco o una casa de cambio te ofrecerá otro.

## Cómo ejecutarla

Abre el proyecto en una versión actual de Android Studio y ejecuta la configuración `app`, o compílalo desde la línea de comandos con JDK 21:

```bash
git clone https://github.com/halilozel1903/DovizApp.git
cd DovizApp
./gradlew installDebug
```

## Apoyo

Si el proyecto te ha servido, puedes [invitarme a un café](https://www.buymeacoffee.com/halilozel1903).

## Licencia

MIT, consulta [LICENSE](LICENSE).
