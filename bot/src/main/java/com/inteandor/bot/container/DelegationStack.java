package com.inteandor.bot.container;

import com.inteandor.bot.container.queues.ResultResponse;
import com.inteandor.bot.container.queues.UpdateResponse;
import com.inteandor.bot.handling.Handler;

import java.util.Stack;

public class DelegationStack {
    private final Stack<Handler> stack;

    public DelegationStack(Handler start) {
        this.stack = new Stack<>();
        stack.add(start);
    }

    public void delegate(Handler handler){ stack.push(handler); }
    public void refund(){
        if(stack.size() <= 1) throw new RuntimeException("Can't refund start handler.");
        stack.pop();
    }
    public void refund(int steps){
        if(steps < 0) throw new RuntimeException("Steps amount can't be less than zero.");
        for(int i = 0; i < steps; i++){
            refund();
        }
    }

    public ResultResponse handle(UpdateResponse updates){
        return stack.peek().handle(updates);
    }
}
