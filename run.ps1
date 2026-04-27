# ── 請填入你的實際值 ──────────────────────────────────────
$env:BOT_TOKEN    = "8519809072:AAFIZEz0mRl32GoODuOqwvglo3vxqQLVvts"
$env:BOT_USERNAME = "tester_bot"
$env:CHAT_ID      = "471358897"

# ── Java 完整路徑（換成你實際的位置）────────────────────────
$java = "C:\Program Files\Java\jdk-17\bin\java.exe"

# ── JAR 路徑（固定指向專案位置，不需要切換目錄）──────────────
$jar  = "C:\Saori's Office\Code\TelegramBot_1.0\target\telegram-afternoon-bot-1.0.0.jar"

# ── 執行 ─────────────────────────────────────────────────
& $java -jar $jar
