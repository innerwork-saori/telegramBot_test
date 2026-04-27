package com.example.bot;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        // 從環境變數讀取設定（避免把 token 寫死在程式碼裡）
        String botToken  = System.getenv("BOT_TOKEN");
        String botUsername = System.getenv("BOT_USERNAME");
        String chatId    = System.getenv("CHAT_ID");

        if (botToken == null || botUsername == null || chatId == null) {
            log.error("請設定環境變數：BOT_TOKEN、BOT_USERNAME、CHAT_ID");
            System.exit(1);
        }

        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            AfternoonBot bot = new AfternoonBot(botToken, botUsername, chatId);
            botsApi.registerBot(bot);
            log.info("Bot 已啟動，每天 15:00 會發送午安訊息到 chat {}", chatId);
        } catch (TelegramApiException e) {
            log.error("Bot 啟動失敗", e);
        }
    }
}
