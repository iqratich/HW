# №13. AsyncTask

Нажмите Start. Статус Pending сменится на Running. Каждая из 100 итераций
делает паузу в 300 мс и передаёт процент через publishProgress.
Интерфейс обновляется в onProgressUpdate. Примерно через 30 секунд
появятся Finished и 100%.

Повторите запуск и нажмите Cancel. Задача прервётся, останется последний
показанный процент и статус Finished. Start запускает новую задачу с нуля.
Поворот экрана сохраняет текущую задачу.

AsyncTask устарел с API 30 и используется здесь по условию задания.

## Сборка

Откройте эту папку в Android Studio с JDK 21, Android SDK 35 и Build-Tools 35.0.0.
Минимальная версия устройства — Android 8.0. Из папки проекта выполните

```sh
./gradlew assembleDebug lintDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```
