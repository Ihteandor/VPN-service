package com.inteandor.bot.container.queues;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public abstract class AbstractDialogQueue<T> {
    private final Queue<T> queue;

    protected AbstractDialogQueue() { this.queue = new ConcurrentLinkedQueue<>();}
    protected void add(T item){ queue.add(item);}
    public T poll(){ return queue.poll(); }
    public boolean isEmpty(){ return queue.isEmpty(); }

    public void addAll(AbstractDialogQueue<T> other){
        if(other == null || other.isEmpty()) return;
        while (!other.isEmpty()){
            add(other.poll());
        }
    }
}
