# Домашнее задание №1

Среда Android настроена в облачной машине на Linux x86-64.
Компоненты установлены в `/workspace/android-setup`.

| Компонент | Версия |
| --- | --- |
| Android Studio | Rabbit 2, 2026.2.2 Patch 3 |
| JDK | Eclipse Temurin 21.0.10 |
| Android SDK Platform | API 35 |
| SDK Build-Tools | 35.0.0 |
| SDK Platform-Tools | 37.0.3 |
| Android Emulator | 37.3.10 |
| Образ виртуального устройства | Android 15 (API 35), AOSP, x86_64 |

## Настройка Android Studio

На Linux запустите `android-studio/bin/studio.sh` из установленного
дистрибутива. В **Tools → SDK Manager** укажите путь к SDK и установите
Android SDK Platform 35, Platform-Tools, Build-Tools 35.0.0 и Android
Emulator. В **Tools → Device Manager** создайте виртуальное устройство
с образом Android 15 x86_64.

В этой облачной среде SDK находится в `/workspace/android-setup/sdk`.
Для IDE и командной строки можно использовать установленные инструменты:

```bash
source /workspace/android-setup/studio-env.sh
java -version
javac -version
adb version
emulator -list-avds
/workspace/android-setup/android-studio/bin/studio.sh --version
```

Создано виртуальное устройство `Homework_API_35`. В облачной машине
нет `/dev/kvm`, поэтому для запуска используется программная эмуляция:

```bash
ANDROID_I_WANT_MY_TCG=yes emulator -avd Homework_API_35 \
  -accel off -no-window -no-audio -no-snapshot -gpu swiftshader_indirect
```

В другом терминале команда `adb shell getprop sys.boot_completed`
возвращает `1` после завершения загрузки Android.

В облачной среде проверены версии Android Studio, JDK и ADB.
Виртуальное устройство загрузилось до `sys.boot_completed=1`.
На нём установлено и запущено приложение из задания №2.
