package com.gain.fight_ops_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
//It enables Spring Data JPA repositories and instructs Spring to scan repository interfaces and create their implementations automatically at runtime.
public class FightOpsServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FightOpsServiceApplication.class, args);
	}

}
