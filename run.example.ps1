# ── 請填入你的實際值 ──────────────────────────────────────
$env:BOT_TOKEN    = "your_bot_token_here"
$env:BOT_USERNAME = "your_bot_username_here"
$env:CHAT_ID      = "your_chat_id_here"

# ── Java 完整路徑（換成你實際的位置）────────────────────────
$java = "C:\Path\To\Your\java.exe"

# ── JAR 路徑（固定指向專案位置，不需要切換目錄）──────────────
$jar  = "C:\Path\To\Your\telegram-afternoon-bot-1.0.0.jar"

# ── 執行 ─────────────────────────────────────────────────
& $java -jar $jar
