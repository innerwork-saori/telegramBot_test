@echo off
chcp 65001 > nul

:: ── 請填入你的實際值 ──────────────────────────────────────
set BOT_TOKEN=8519809072:AAFIZEz0mRl32GoODuOqwvglo3vxqQLVvts
set BOT_USERNAME=tester_bot
set CHAT_ID=471358897

:: ── Java 完整路徑（換成你實際的位置）────────────────────────
set JAVA="%USERPROFILE%\.kiro\extensions\redhat.java-1.54.0-win32-x64\jre\21.0.10-win32-x86_64\bin\java.exe"

:: ── JAR 路徑 ─────────────────────────────────────────────
set JAR="C:\Saori's Office\Code\TelegramBot_1.0\target\telegram-afternoon-bot-1.0.0.jar"

:: ── 執行 ─────────────────────────────────────────────────
%JAVA% -jar %JAR%

pause
