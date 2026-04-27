@echo off
chcp 65001 > nul

:: ── 請填入你的實際值 ──────────────────────────────────────
set BOT_TOKEN=your_bot_token_here
set BOT_USERNAME=your_bot_username_here
set CHAT_ID=your_chat_id_here

:: ── Java 完整路徑（換成你實際的位置）────────────────────────
set JAVA="C:\Path\To\Your\java.exe"

:: ── JAR 路徑 ─────────────────────────────────────────────
set JAR="C:\Path\To\Your\telegram-afternoon-bot-1.0.0.jar"

:: ── 執行 ─────────────────────────────────────────────────
%JAVA% -jar %JAR%

pause
