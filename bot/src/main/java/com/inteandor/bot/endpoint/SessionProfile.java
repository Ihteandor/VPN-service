package com.inteandor.bot.endpoint;

import java.util.Objects;

public class SessionProfile {
    private final long chatId;
    private final long userId;
    private final String username;

    private SessionProfile(long chatId, long userId, String username) {
        this.chatId = chatId;
        this.userId = userId;
        this.username = username;
    }

    public long getChatId() {
        return chatId;
    }

    public long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public String toString() {
        return (chatId == userId ?
                "@%s (%d)".formatted(username, userId) :
                "@%s (%d, chat: %d)".formatted(username, userId, chatId));
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        SessionProfile that = (SessionProfile) object;
        return chatId == that.chatId && userId == that.userId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(chatId, userId);
    }

    public static SessionProfile of(long chatId, long userId, String username){ return new SessionProfile(chatId, userId, username); }
    public static SessionProfile of(long id, String username){ return of(id, id, username); }
    public static SessionProfile of(long id){ return of(id, "Unknown"); }
}
