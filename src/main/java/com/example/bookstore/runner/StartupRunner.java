package com.example.bookstore.runner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(StartupRunner.class);
    private final ApplicationContext context;

    public StartupRunner(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(String... args) {
        logger.info("Application started with {} beans loaded.", context.getBeanDefinitionCount());
    }
}
