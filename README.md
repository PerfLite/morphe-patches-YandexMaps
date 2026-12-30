<div align="center">

<img src="assets/banner.svg" alt="Yandex Maps Patches" width="100%">

<p>
  <img src="https://img.shields.io/github/v/release/PerfLite/morphe-patches-YandexMaps?style=flat-square" alt="release">
  <img src="https://img.shields.io/github/license/PerfLite/morphe-patches-YandexMaps?style=flat-square" alt="license">
  <img src="https://img.shields.io/github/languages/top/PerfLite/morphe-patches-YandexMaps?style=flat-square" alt="language">
  <img src="https://img.shields.io/github/stars/PerfLite/morphe-patches-YandexMaps?style=flat-square" alt="stars">
  <img src="https://img.shields.io/github/downloads/PerfLite/morphe-patches-YandexMaps/total?style=flat-square" alt="downloads">
</p>

<p>
  <a href="https://github.com/PerfLite/morphe-patches-YandexMaps/releases/latest"><b>⬇️ Скачать</b></a> ·
  <a href="https://github.com/PerfLite/morphe-patches-YandexMaps/releases">📦 Все релизы</a>
</p>

</div>

## ⬇️ Скачать

| Файл | Описание | Ссылка |
|---|---|---|
| `patches-1.0.0.mpp` | Бандл патчей Morphe для Яндекс Карт и Навигатора | [Скачать](https://github.com/PerfLite/morphe-patches-YandexMaps/releases/latest/download/patches-1.0.0.mpp) |

> Старые версии и список изменений: [Релизы](https://github.com/PerfLite/morphe-patches-YandexMaps/releases)

---

Источник патчей [Morphe](https://morphe.software/) для приложений **Яндекс Карты** (`ru.yandex.yandexmaps`) и **Яндекс Навигатор** (`ru.yandex.yandexnavi`).

## Возможности

- **Отключение рекламы:** Отключает георекламу (билборды, брендированные пины, баннеры маршрута и при остановке, промо-объекты) через встроенный механизм подписки и блокирует автоинициализацию Yandex Mobile Ads SDK.
- **Отключение подмены номеров (Call Tracking):** Запрещает подмену телефонов организаций на трекинговые номера Яндекс Директа — звонки идут напрямую на реальный номер.
- **Отключение телеметрии и аналитики:** Отключает сбор и отправку данных в AppMetrica, AppsFlyer, Firebase Crashlytics, RuStore Metrics и тихие трекинговые пуши.
- **Отключение скрытой слежки:** Блокирует модули AppMetrica для детекта скриншотов, служб Accessibility, синхронизации ID (`idsync`/`identitylight`), замеров сети (`networkquality`/`egress`), фоновой геолокации AppMetrica, а также трекер физической активности и проверку Root (RootBeer).
- **Отключение проверки VPN:** Отключает фоновую проверку статуса VPN в Yandex Passport SDK и блокировщик VPN (`VpnChallengeActivity`) в Яндекс Картах.
- **Отключение GPS в фоне:** Снимает запросы GPS, когда приложение свёрнуто и не ведёт по маршруту. Без патча Карты и Навигатор держат GPS включённым, пока процесс жив. Ведение по маршруту, запись поездки и Android Auto с выключенным экраном работают как прежде.
- **Пропуск онбординга:** Скрывает приветственные экраны при первом запуске («Хорошие места», запрос уведомлений, промо и другие интро-экраны).
- **Обход проверки подписи:** Отключает проверку подписи APK в Yandex Passport SDK и переключает тип аккаунта для входа без конфликта с другими приложениями Яндекса.
- **Исправление конфликта разрешений Яндекса:** Удаляет общее разрешение `com.yandex.permission.READ_CREDENTIALS` и меняет `passport_account_type` на `<имя пакета>.pass` для установки и входа без конфликта с другими приложениями Яндекса.
- **Клонирование приложения:** Меняет имя пакета (по умолчанию добавляет `.morphe`), разрешения и authorities провайдеров для установки рядом с официальным приложением.

## Установка

Добавьте ссылку на репозиторий в **Morphe** (`v2.12.0-dev.4` или новее) в качестве источника патчей (Настройки → Источники → Добавить):

```
https://github.com/PerfLite/morphe-patches-YandexMaps
```

> Целевые приложения: Яндекс Карты `32.1.3` (`739757580`) и Яндекс Навигатор `32.1.3` (`739757570`), `minSdk 26`.

## Сборка

```
./gradlew :patches:buildAndroid
```

## Лицензия

GPL-3.0 — см. [LICENSE](LICENSE).

<p align="right"><a href="#top">↑ Наверх</a></p>
