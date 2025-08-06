package com.practo;


import org.springframework.stereotype.Component;
import io.github.cdimascio.dotenv.Dotenv;
import jakarta.annotation.PostConstruct;

@Component
public class DotenvLoader {

    @PostConstruct
    public void init() {
        Dotenv dotenv = Dotenv.configure()
                              .ignoreIfMissing()
                              .load();

        dotenv.entries().forEach(entry ->
            System.setProperty(entry.getKey(), entry.getValue())
        );
    }
}
