package com.bms.bookMyShow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.TimeZone;

@SpringBootApplication
@EnableCaching
@EnableJpaAuditing
public class BookMyShowMovieApplication {

	public static void main(String[] args) {
		// Use Asia/Kolkata so PostgreSQL accepts the timezone (Asia/Calcutta is rejected)
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
		SpringApplication.run(BookMyShowMovieApplication.class, args);
	}

}
