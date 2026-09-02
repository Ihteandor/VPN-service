package com.inteandor.bot.bot;

import com.inteandor.Application;
import com.inteandor.bot.abstracts.AbstractLoop;
import com.inteandor.bot.container.queues.UpdateResponse;
import com.inteandor.bot.endpoint.SessionProcess;
import com.inteandor.bot.endpoint.SessionProfile;
import com.inteandor.bot.handling.Handler;
import com.inteandor.bot.util.Updates;
import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.model.Chat;
import com.pengrad.telegrambot.model.Message;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.model.User;
import com.pengrad.telegrambot.request.GetUpdates;
import com.pengrad.telegrambot.response.GetUpdatesResponse;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BotProcess extends AbstractLoop {
    private final TelegramBot bot;
    private final Map<SessionProfile, SessionProcess> processMap = new ConcurrentHashMap<>();
    private final Handler startHandler;

    private int offset = 0;

    public BotProcess(String token, Handler startHandler) {
        this.bot = new TelegramBot(token);
        this.startHandler = startHandler;
    }

    @Override
    protected void iteration() {
        try{
            GetUpdatesResponse response = bot.execute(
                    new GetUpdates()
                            .limit(100)
                            .timeout(30)
                            .offset(offset)
            );

            for(Update update : response.updates()){
                offset = update.updateId() + 1;
                User user = Updates.extractUser(update);
                Chat chat = Updates.extractChat(update);

                if(user == null || chat == null) continue;
                SessionProfile profile = SessionProfile.of(chat.id(), user.id(), user.username());

                SessionProcess process = getOrCreateSession(profile);
                UpdateResponse updateResponse = UpdateResponse.of(update);
                process.provideUpdate(updateResponse);
            }
        }catch (Exception e){
            e.printStackTrace();
            try{Thread.sleep(3000);} catch (InterruptedException ignored) {}
        }
    }

    @Override
    protected long loopSleepMillis() {
        return Math.round(Application.getConfig().getDouble("sleep.bot-loop", 0) * 1000L);
    }

    protected SessionProcess getOrCreateSession(SessionProfile profile){
        SessionProcess process = new SessionProcess(profile, startHandler);
        if(processMap.containsKey(profile)) return processMap.get(profile);
        else processMap.put(profile, process);
        return process;
    }
}
