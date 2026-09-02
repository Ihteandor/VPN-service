package com.inteandor.bot.handling;

import com.inteandor.bot.container.queues.ResultResponse;
import com.inteandor.bot.container.queues.UpdateResponse;
import com.inteandor.bot.handling.trigger.Trigger;
import com.inteandor.bot.handling.trigger.Triggers;
import com.pengrad.telegrambot.model.Update;

import java.util.HashMap;
import java.util.Map;

public abstract class AbstractHandler implements Handler{
    private final Map<Trigger, EndpointHandler> handlers = new HashMap<>();

    public AbstractHandler() {
        onInit();
    }

    @Override
    public final ResultResponse handle(UpdateResponse updateResponse) {
        ResultResponse result = new ResultResponse();

        while(!updateResponse.isEmpty()){
            Update update = updateResponse.poll();
            result.addAll(handle(update));
        }

        return result;
    }

    @Override
    public final ResultResponse handle(Update update){
        Trigger suitable = Triggers.getSuitableTrigger(update);
        EndpointHandler handler = handlers.get(suitable);
        if(handler == null) return ResultResponse.empty();
        return handler.handle(update);
    }

    protected final void registerHandler(Trigger trigger, EndpointHandler handler){
        if(handlers.containsKey(trigger)) return;
        handlers.put(trigger, handler);
    }

    protected abstract void onInit();
}
