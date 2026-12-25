# DovizApp

[![CI](https://github.com/halilozel1903/DovizApp/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/DovizApp/actions/workflows/ci.yml)
![Java 17](https://img.shields.io/badge/Java-17-E76F00)
![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)

[English](README.md) · [Español](README.es.md)

Bir euronun bugün kaç ABD doları, İngiliz sterlini, Kanada doları, Kuveyt dinarı ve Türk lirası ettiğini gösteren, Java ile yazılmış bir Android uygulaması.

| Bugünün kurları | Koyu tema | Türkçe | Çevrimdışı: son kurlar kalır |
| :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/rates.png" width="220" alt="Bugünün kurları"> | <img src="docs/screenshots/dark.png" width="220" alt="Koyu tema"> | <img src="docs/screenshots/turkish.png" width="220" alt="Türkçe"> | <img src="docs/screenshots/offline.png" width="220" alt="Çevrimdışı: son kurlar kalır"> |

Ekran görüntüleri bir emülatörde, o günün kurlarıyla alındı.

## Özellikler

- Kurları açılışta ve **Yenile** düğmesine dokununca yükler
- Kurların tarihini gösterir, çünkü bankalar hafta sonu kur yayımlamaz
- Bağlantı yoksa bunu söyler ve elindeki kurları ekranda tutar
- Türkçe, İngilizce ve İspanyolca; sayılar ve tarihler dilinin biçiminde yazılır
- Açık ve koyu tema; Android 12 ve üzerinde duvar kağıdının renklerini kullanır

## Nasıl çalışır

Kurlar, merkez bankalarının referans kurlarını toplayan ücretsiz ve açık kaynaklı [Frankfurter](https://frankfurter.dev) servisinden gelir. Anahtar istemediği için uygulama, depoyu klonlar klonlamaz çalışır.

| Dosya | Görevi |
| --- | --- |
| [`RateService`](app/src/main/java/com/halil/ozel/dovizapp/RateService.java) | Kurları HTTPS ile indirir ve JSON'u okur |
| [`RatesViewModel`](app/src/main/java/com/halil/ozel/dovizapp/RatesViewModel.java) | Servisi arka planda çağırır, ekran döndüğünde sonucu korur |
| [`MainActivity`](app/src/main/java/com/halil/ozel/dovizapp/MainActivity.java) | View model'in durumunu gösterir |

Referans kurlar bilgi amaçlıdır. Bankalar ve döviz büroları farklı bir kur uygular.

## Çalıştırma

Projeyi güncel bir Android Studio'da açıp `app` yapılandırmasını çalıştır ya da JDK 21 ile komut satırından derle:

```bash
git clone https://github.com/halilozel1903/DovizApp.git
cd DovizApp
./gradlew installDebug
```

## Destek

Proje işine yaradıysa bana [bir kahve ısmarlayabilirsin](https://www.buymeacoffee.com/halilozel1903).

## Lisans

MIT, bkz. [LICENSE](LICENSE).
