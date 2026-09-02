package com.inteandor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vit4liy.it72h.lib.config.Config;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Application {
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);
    private static final Config CONFIG = new Config("config.yml");
    private static final ExecutorService EXECUTOR_SERVICE = Executors.newVirtualThreadPerTaskExecutor();

    public static void main(String[] args) {
        System.out.println("Application started!");
    }

    public static Logger getLogger() {
        return LOGGER;
    }

    public static Config getConfig() {
        return CONFIG;
    }

    public static ExecutorService getExecutorService() {
        return EXECUTOR_SERVICE;
    }
}