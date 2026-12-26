# Material Trim

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0+-7F52FF?logo=kotlin)](https://kotlinlang.org/)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
[![Android](https://img.shields.io/badge/Android-24+-3DDC84?logo=android)](https://developer.android.com/)
[![FFmpegKit](https://img.shields.io/badge/FFmpegKit-8.1.9%20GPL-red)](https://github.com/ffmpegkit-maintained/ffmpeg-kit)
[![Add to Obtainium](https://img.shields.io/badge/Obtainium-Add%20app-3DDC84?logo=android)](https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.samovarsky.materialtrim%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2FSamovarsky%2FMaterialTrim%22%2C%22author%22%3A%22Samovarsky%22%2C%22name%22%3A%22Material%20Trim%22%7D)

An offline audio & video editor for Android, built with Jetpack Compose and FFmpegKit. Trim, merge, convert, apply effects, edit metadata, export GIFs — all on device. No ads,no network.

> [Читать на русском языке ↓](#material-trim-русский)

## Features

| Category | What it does |
|---|---|
| **Audio trim** | Trim with fade in/out, 5-band parametric EQ (60/230/910/3600/14000 Hz), volume and speed control, output format and bitrate selection. Presets from the current start position. Undo/Redo (30 snapshots). |
| **Lossless audio trim** | Stream-copy cut — instant, no re-encode, source format and quality preserved. |
| **Video trim** | Lossless cut (keyframe-aligned, no re-encode) and re-encode mode. Preview with seek-closest on API 26+. |
| **Video tools** | GIF export with a visual range timeline and mm:ss.ms fields (palettegen/paletteuse, lanczos); single-frame PNG extraction; transform (scale, rotate 0/90/180/270, separate horizontal & vertical flip, speed); frame crop with −1 centering; compression (H.264 / H.265 / VP9, CRF or bitrate, encoding preset); replace or strip the audio track. |
| **Merge** | Concat with optional `acrossfade` crossfade. Keeps the source format when all inputs match, re-encodes only when formats differ. Free reordering of inputs. |
| **Convert** | MP3, WAV, M4A, OGG, FLAC with selectable bitrate (128/192/256/320 kbps). Single-file mode and batch mode into a chosen folder. |
| **Split** | Split one file into two at any point, preserving the source format (mp3, m4a, ogg, flac, wav). |
| **Extract audio** | Pull the audio track out of any video into MP3 / WAV / M4A. |
| **Effects** | Reverse (`areverse`), loop N times (`-stream_loop`), denoise (`afftdn`), loudness normalize (`loudnorm`, EBU R128). Output keeps the source format instead of forcing MP3. |
| **Metadata** | Batch-edit tags (title, artist, album, year/date) and embedded cover art. Smart prefill from current tags, per-field dirty tracking. |
| **History** | Last 20 operations with timestamps. |
| **Progress & cancel** | Live processed-time overlay on long operations, global cancel, operations queued instead of racing. |
| **Share intake** | Receive one or many audio/video files from any app through the system share sheet. Single-instance: repeat shares add to the same session. |
| **App shortcuts** | Long-press the launcher icon: Trim audio, Video tools, Extract audio, History. |
| **Customization** | 7 Material 3 palettes plus a custom accent color (HSV sliders, HEX input, quick swatches) that generates the whole palette; Material You wallpaper colors on Android 12+; corner rounding (small / medium / large); per-operation defaults (format, bitrate, codec, CRF, preset, GIF fps and width); reorderable home tools. Adaptive icon with system recolor. |
| **Localization** | Full ru/en interface, English default on first launch, persisted per-app. |

## Tech stack

- **Kotlin 2.0+**, **Jetpack Compose**, **Material 3**
- **FFmpegKit** — `dev.ffmpegkit-maintained:ffmpeg-kit-full-gpl:8.1.9`
- GPL encoders: libx264, libx265, xvid, vidstab. LGPL: libmp3lame, libvorbis, libvpx, opus, flac, aac, pcm_s16le.
- **AndroidX**: Lifecycle (ViewModel + StateFlow), DocumentFile (SAF), Activity Compose contracts
- **MediaMetadataRetriever** for tag reading, **MediaPlayer** / **VideoView** for preview
- `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## Build

```bash
git clone https://github.com/Samovarsky/MaterialTrim.git
cd MaterialTrim
./gradlew assembleDebug
```

The FFmpegKit AAR ships **arm64-v8a and x86_64 only** (~35 MB for both). 32-bit ABIs (`armeabi-v7a`, `x86`) are not published upstream, so the app runs on 64-bit devices.

## Dependencies
| Library | License |
|---|---|
| FFmpegKit (maintained GPL build) | GPL-3.0 |
| libx264 / libx265 | GPL-2.0+ |
| libvpx | BSD-3-Clause |
| libmp3lame | LGPL-2.0 |
| libvorbis / opus | BSD-3-Clause |
| FLAC | BSD-3-Clause |
| Jetpack Compose, Material 3 | Apache-2.0 |
| AndroidX (Lifecycle, DocumentFile, Activity) | Apache-2.0 |

## Development / AI assistance

This project was developed with the assistance of a generative AI coding
assistant for code generation and diagnostics. Architecture, debugging,
design decisions, testing and final verification were performed by the
human maintainer. The AI was used as a tool, not as an author; all shipped
code was reviewed, corrected and validated by hand before each release.

## License

This project is licensed under the **GNU General Public License v3.0** — see [LICENSE](LICENSE) for the full text.

---

# Material Trim (русский)

Оффлайн-редактор аудио и видео для Android на Jetpack Compose и FFmpegKit: обрезка, склеивание, конвертация, эффекты, метаданные, экспорт GIF — всё прямо на устройстве. Без рекламы и сети.
 
## Возможности

| Категория | Что умеет |
|---|---|
| **Обрезка аудио** | Обрезка с fade in/out, 5-полосный эквалайзер (60/230/910/3600/14000 Гц), громкость, скорость, выбор формата и битрейта. Пресеты от текущей позиции начала. Отменить/Повторить (30 снимков). |
| **Обрезка без потерь** | Обрезка копированием потока — мгновенно, без перекодирования, формат и качество исходника сохраняются. |
| **Обрезка видео** | Обрезка по ключевым кадрам без перекодирования и режим перекодирования. Предпросмотр с точным seek на API 26+. |
| **Видео-инструменты** | Экспорт GIF с визуальным таймлайном диапазона и полями мм:сс.мс (palettegen/paletteuse, lanczos); извлечение одного кадра в PNG; трансформация (масштаб, поворот 0/90/180/270, отдельные зеркала по горизонтали и вертикали, скорость); обрезка кадра (crop) с центрированием по −1; сжатие (H.264 / H.265 / VP9, CRF или битрейт, preset); замена и удаление аудиодорожки. |
| **Склеивание** | Конкатенация с опциональным кроссфейдом `acrossfade`. Формат источника сохраняется, если все входы одного формата; перекодирование только при разных. Свободный порядок дорожек. |
| **Конвертация** | MP3, WAV, M4A, OGG, FLAC, битрейт 128/192/256/320 kbps. Одиночный режим и пакетный в выбранную папку. |
| **Разделение** | Разрез файла на две части в любой точке с сохранением исходного формата (mp3, m4a, ogg, flac, wav). |
| **Извлечение аудио** | Извлечение аудиодорожки из любого видео в MP3 / WAV / M4A. |
| **Эффекты** | Реверс (`areverse`), зацикливание N раз (`-stream_loop`), шумоподавление (`afftdn`), нормализация громкости (`loudnorm`, EBU R128). Результат сохраняет формат источника, а не превращается в MP3. |
| **Метаданные** | Пакетные теги (название, исполнитель, альбом, год/дата) и встроенная обложка. Предзаполнение из текущих тегов, отслеживание изменений по полям. |
| **История** | Последние 20 операций с временными метками. |
| **Прогресс и отмена** | Живой индикатор обработанного времени на долгих операциях, общая отмена, операции выполняются по очереди. |
| **Приём через «Поделиться»** | Один или несколько аудио/видео файлов из любого приложения через системное меню. Одноэкземплярное окно: повторный share добавляет в ту же сессию. |
| **Ярлыки** | Долгое нажатие на иконку: Обрезать аудио, Видео-инструменты, Извлечь, История. |
| **Кастомизация** | 7 палитр Material 3 плюс свой акцентный цвет (слайдеры HSV, HEX, быстрые образцы), из которого строится вся палитра; цвета обоев Material You (Android 12+); скругление углов (малое / среднее / большое); значения по умолчанию (формат, битрейт, кодек, CRF, preset, FPS и ширина GIF); изменяемый порядок инструментов. Адаптивная иконка с системной перекраской. |
| **Локализация** | Полный ru/en интерфейс, английский по умолчанию при первом запуске, сохраняется для приложения. |

## Сборка

Требования: Android Studio Ladybug+, JDK 17, AGP 9.x. Команды клонирования и сборки — в английской секции выше (`./gradlew assembleDebug`).

## Зависимости

| Библиотека | Лицензия |
|---|---|
| FFmpegKit (maintained GPL build) | GPL-3.0 |
| libx264 / libx265 | GPL-2.0+ |
| libvpx | BSD-3-Clause |
| libmp3lame | LGPL-2.0 |
| libvorbis / opus | BSD-3-Clause |
| FLAC | BSD-3-Clause |
| Jetpack Compose, Material 3 | Apache-2.0 |
| AndroidX (Lifecycle, DocumentFile, Activity) | Apache-2.0 |

## Разработка / помощь ИИ

Проект создавался с использованием генеративного ИИ-ассистента для
генерации кода и диагностики ошибок. Архитектура, отладка, проектные
решения, тестирование и финальная проверка выполнены человеком-мейнтейнером.
ИИ использовался как инструмент, а не как автор: весь публикуемый код
проходил ручную ревизию, исправления и валидацию перед каждым релизом.

## Лицензия

Проект распространяется под **GNU General Public License v3.0** — полный текст в файле [LICENSE](LICENSE).
