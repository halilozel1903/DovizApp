#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
sleep 10
shot rates "Turkish Lira"

adb shell cmd uimode night yes
sleep 5
shot dark "Kuwaiti Dinar"
adb shell cmd uimode night no

adb shell cmd locale set-app-locales "$PKG" --locales tr
sleep 5
shot turkish "Türk lirası"

adb shell cmd connectivity airplane-mode enable
sleep 3
tap "Yenile"
sleep 4
shot offline "Kurlar yüklenemedi"
