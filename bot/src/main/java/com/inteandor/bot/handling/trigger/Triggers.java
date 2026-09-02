package com.inteandor.bot.handling.trigger;

import com.inteandor.Application;
import com.pengrad.telegrambot.model.Update;

import java.lang.reflect.InvocationTargetException;

public class Triggers {
    public static Trigger getSuitableTrigger(Update update){
        try{
            Class<? extends Trigger> clazz = getSuitableTriggerClass(update);
            String value = getSuitableTriggerValue(update);

            return clazz.getConstructor(String.class).newInstance(value);
        }catch (NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException e){
            Application.getLogger().error(e.getLocalizedMessage());
            return null;
        }
    }

    public static Class<? extends Trigger> getSuitableTriggerClass(Update update){
        Class<? extends Trigger> clazz;

        if(update.message() != null) clazz = MessageTrigger.class;
        else if(update.callbackQuery() != null) clazz = CallbackQueryTrigger.class;
        else if(update.inlineQuery() != null) clazz = InlineQueryTrigger.class;
        else if(update.message() != null) clazz = MessageTrigger.class;
        else if(update.message() != null) clazz = MessageTrigger.class;
        else clazz = null;

        return clazz;
    }

    public static String getSuitableTriggerValue(Update update){
        String value;

        if(update.message() != null) value = update.message().text();
        else if(update.callbackQuery() != null) value = update.callbackQuery().data();
        else if(update.inlineQuery() != null) value = update.inlineQuery().query();
        else if(update.message() != null) value = update.message().text();
        else if(update.message() != null) value = update.message().text();
        else value = null;

        return value;
    }
}
