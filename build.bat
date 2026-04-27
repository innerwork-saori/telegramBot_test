@echo off
chcp 65001 > nul
echo 正在編譯...

"C:\MAVEN\apache-maven-3.3.9 1\apache-maven-3.3.9\bin\mvn.cmd" clean package -f "C:\Saori's Office\Code\TelegramBot_1.0\pom.xml"

echo.
echo 完成！按任意鍵關閉。
pause
