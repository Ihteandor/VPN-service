package com.inteandor.bot.container.queues;

import com.pengrad.telegrambot.request.BaseRequest;

import java.util.Arrays;
import java.util.Collection;

public class ResultResponse extends AbstractDialogQueue<BaseRequest<?, ?>>{
    public static ResultResponse of(BaseRequest<?, ?> ... updates) {
        ResultResponse queue = new ResultResponse();
        Arrays.stream(updates).forEach(queue::add);
        return queue;
    }

    public static ResultResponse of(Collection<BaseRequest<?, ?>> collection) {
        ResultResponse queue = new ResultResponse();
        collection.forEach(queue::add);
        return queue;
    }

    public static ResultResponse empty(){
        return new ResultResponse();
    }
}
