# DovizApp

[![CI](https://github.com/halilozel1903/DovizApp/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/DovizApp/actions/workflows/ci.yml)
![Java 17](https://img.shields.io/badge/Java-17-E76F00)
![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)

[Türkçe](README.tr.md) · [Español](README.es.md)

An Android app in Java that shows what one euro buys today in US dollars, British pounds, Canadian dollars, Kuwaiti dinars and Turkish lira.

| Today's rates | Dark theme | In Turkish | Offline: the last rates stay |
| :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/rates.png" width="220" alt="Today's rates"> | <img src="docs/screenshots/dark.png" width="220" alt="Dark theme"> | <img src="docs/screenshots/turkish.png" width="220" alt="In Turkish"> | <img src="docs/screenshots/offline.png" width="220" alt="Offline: the last rates stay"> |

The screenshots are taken on an emulator with the rates of that day.

## Features

- Loads the rates when it opens and again when you tap **Refresh**
- Shows the date of the rates, because banks publish none at weekends
- Without a connection it says so and keeps the rates it already has
- In English, Turkish and Spanish, with numbers and dates in the format of your language
- Light and dark theme, with the colors of your wallpaper on Android 12 and newer

## How it works

The rates come from [Frankfurter](https://frankfurter.dev), a free and open source service that collects the reference rates of central banks. It needs no key, so the app runs right after cloning.

| File | What it does |
| --- | --- |
| [`RateService`](app/src/main/java/com/halil/ozel/dovizapp/RateService.java) | Downloads the rates over HTTPS and reads the JSON |
| [`RatesViewModel`](app/src/main/java/com/halil/ozel/dovizapp/RatesViewModel.java) | Calls the service on a background thread and keeps the result when the screen is rotated |
| [`MainActivity`](app/src/main/java/com/halil/ozel/dovizapp/MainActivity.java) | Shows the state of the view model |

Reference rates are for information. A bank or an exchange office will offer you a different one.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/DovizApp.git
cd DovizApp
./gradlew installDebug
```

## Support

If this project helped you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

MIT, see [LICENSE](LICENSE).
