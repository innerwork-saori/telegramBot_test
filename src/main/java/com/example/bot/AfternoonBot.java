package com.example.bot;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class AfternoonBot extends TelegramLongPollingBot {

    private static final Logger log = LoggerFactory.getLogger(AfternoonBot.class);

    private static final LocalTime SEND_TIME = LocalTime.of(15, 0); // 下午 3:00
    private static final ZoneId ZONE = ZoneId.of("Asia/Taipei");    // 台灣時區

    private final String botUsername;
    private final String chatId;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public AfternoonBot(String botToken, String botUsername, String chatId) {
        super(botToken);
        this.botUsername = botUsername;
        this.chatId = chatId;
        scheduleDaily();
    }

    // ── 排程邏輯 ──────────────────────────────────────────────────────────────

    /**
     * 計算距離今天（或明天）下午 3:00 的秒數，然後每 24 小時重複一次。
     */
    private void scheduleDaily() {
        long initialDelay = secondsUntilNextSendTime();
        log.info("距離下次發送還有 {} 秒（約 {} 分鐘）", initialDelay, initialDelay / 60);

        scheduler.scheduleAtFixedRate(
                this::sendAfternoonGreeting,
                initialDelay,
                TimeUnit.DAYS.toSeconds(1),
                TimeUnit.SECONDS
        );
    }

    /**
     * 計算現在到今天 15:00 的秒數；若已過了今天 15:00，則算到明天 15:00。
     */
    private long secondsUntilNextSendTime() {
        ZonedDateTime now = ZonedDateTime.now(ZONE);
        ZonedDateTime nextSend = now.toLocalDate().atTime(SEND_TIME).atZone(ZONE);

        if (!now.isBefore(nextSend)) {
            // 今天已過，改成明天
            nextSend = nextSend.plusDays(1);
        }

        return ChronoUnit.SECONDS.between(now, nextSend);
    }

    // ── 發送訊息 ──────────────────────────────────────────────────────────────

    private void sendAfternoonGreeting() {
        log.info("發送午安訊息到 {}", chatId);
        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text("午安 ☀️")
                .build();

        try {
            execute(message);
            log.info("午安訊息發送成功");
        } catch (TelegramApiException e) {
            log.error("發送失敗", e);
        }
    }

    // ── 處理收到的訊息（可選：回應使用者指令）────────────────────────────────

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) return;

        String text = update.getMessage().getText();
        String fromChatId = update.getMessage().getChatId().toString();

        log.info("收到訊息：{} from {}", text, fromChatId);

        // 回應 /start 指令
        if ("/start".equals(text)) {
            sendText(fromChatId, "Bot 已啟動！每天下午 3:00 會發送午安訊息。\n你的 Chat ID 是：" + fromChatId);
        }

        // 回應 /test 指令，立即發送一次午安
        if ("/test".equals(text)) {
            sendText(fromChatId, "午安 ☀️（測試）");
        }

        if (text.toLowerCase().contains("hi")) {
            sendText(fromChatId, "Hola!");
        }

    }

    private void sendText(String targetChatId, String text) {
        try {
            execute(SendMessage.builder().chatId(targetChatId).text(text).build());
        } catch (TelegramApiException e) {
            log.error("回覆失敗", e);
        }
    }

    // ── Bot 基本資訊 ──────────────────────────────────────────────────────────

    @Override
    public String getBotUsername() {
        return botUsername;
    }
}
