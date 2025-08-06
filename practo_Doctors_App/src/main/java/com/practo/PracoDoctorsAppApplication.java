package com.practo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.cdimascio.dotenv.Dotenv;


@SpringBootApplication
public class PracoDoctorsAppApplication {

	public static void main(String[] args) {
		
		Dotenv dotenv = Dotenv.configure()
                .filename("config.env") // ✅ important fix
                .ignoreIfMissing()
                .load();

// Set system properties only if not null to avoid NullPointerException
if (dotenv.get("DATASOURCE_URL") != null)
System.setProperty("DATASOURCE_URL", dotenv.get("DATASOURCE_URL"));

if (dotenv.get("DATASOURCE_USERNAME") != null)
System.setProperty("DATASOURCE_USERNAME", dotenv.get("DATASOURCE_USERNAME"));

if (dotenv.get("DATASOURCE_PASSWORD") != null)
System.setProperty("DATASOURCE_PASSWORD", dotenv.get("DATASOURCE_PASSWORD"));

if (dotenv.get("FRONT_URL") != null)
System.setProperty("FRONT_URL", dotenv.get("FRONT_URL"));
		SpringApplication.run(PracoDoctorsAppApplication.class, args);
		
		
	}

}
