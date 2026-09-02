package com.inteandor.bot.endpoint;

import com.inteandor.Application;
import com.inteandor.bot.abstracts.AbstractLoop;
import com.inteandor.bot.container.DelegationStack;
import com.inteandor.bot.container.queues.UpdateResponse;
import com.inteandor.bot.handling.Handler;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class SessionProcess extends AbstractLoop {
    private final SessionProfile session;
    private final Queue<UpdateResponse> updates;
    private final DelegationStack delegationStack;

    public SessionProcess(SessionProfile session, Handler startHandler) {
        this.session = session;
        this.updates = new ConcurrentLinkedQueue<>();
        this.delegationStack = new DelegationStack(startHandler);
    }

    public void provideUpdate(UpdateResponse updateResponse){
        updates.add(updateResponse);
    }

    public void provideUpdates(Queue<UpdateResponse> updateResponses){
        this.updates.addAll(updateResponses);
    }

    @Override
    protected void iteration() {

    }

    @Override
    protected long loopSleepMillis() {
        return Math.round(Application.getConfig().getDouble("sleep.profile-loop", 0) * 1000L);
    }

    @Override
    public String toString() {
        return "EndpointProcess of %s".formatted(session.toString());
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        SessionProcess that = (SessionProcess) object;
        return Objects.equals(session, that.session);
    }

    @Override
    public int hashCode() {
        return Objects.hash(session, updates);
    }
}
