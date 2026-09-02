package com.inteandor.bot.abstracts;

public abstract class AbstractLoop implements Runnable {
    private boolean running = true;

    @Override
    public void run() {
        before();
        loop();
        after();
    }

    private void loop(){
        long nextHop = 0;

        while (running){
            if(System.currentTimeMillis() < nextHop) continue;
            iteration();
            nextHop = System.currentTimeMillis() + loopSleepMillis();
        }
    }

    public void stop(){ running = false; }

    public void before(){}
    public void after(){}
    protected abstract void iteration();
    protected abstract long loopSleepMillis();
}
