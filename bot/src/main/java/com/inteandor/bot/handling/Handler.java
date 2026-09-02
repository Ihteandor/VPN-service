package com.inteandor.bot.handling;

import com.inteandor.bot.container.queues.ResultResponse;
import com.inteandor.bot.container.queues.UpdateResponse;
import com.pengrad.telegrambot.model.Update;

public interface Handler {
    ResultResponse handle(UpdateResponse updateResponse);
    ResultResponse handle(Update update);
}
