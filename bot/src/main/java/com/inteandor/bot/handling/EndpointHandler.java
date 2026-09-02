package com.inteandor.bot.handling;

import com.inteandor.bot.container.queues.ResultResponse;
import com.pengrad.telegrambot.model.Update;

@FunctionalInterface
public interface EndpointHandler {
    ResultResponse handle(Update update);
}
