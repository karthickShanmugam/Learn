package org.example;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final DatabaseService databaseService;

    public StartupRunner(DatabaseService databaseService) {
        this.databaseService = databaseService;
    }

    @Override
    public void run(String... args) throws Exception {
        databaseService.testConnection();
    }
}