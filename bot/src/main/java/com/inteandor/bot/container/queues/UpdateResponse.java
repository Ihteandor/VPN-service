package com.inteandor.bot.container.queues;

import com.pengrad.telegrambot.model.Update;

import java.util.*;

public class UpdateResponse extends AbstractDialogQueue<Update>{
    public static UpdateResponse of(Update ... updates) {
        UpdateResponse updateResponse = new UpdateResponse();
        Arrays.stream(updates).forEach(updateResponse::add);
        return updateResponse;
    }

    public static UpdateResponse of(Collection<Update> collection) {
        UpdateResponse updateResponse = new UpdateResponse();
        collection.forEach(updateResponse::add);
        return updateResponse;
    }

    public static UpdateResponse empty(){
        return new UpdateResponse();
    }
}
