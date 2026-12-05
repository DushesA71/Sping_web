package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(UserRepository userRepository) {
		return args -> {
		    if (userRepository.count() == 0){
				User user = new User();
				user.setLogin("Bob");
				user.setAge(22);
				user.setEmail("sobaka@mail.ru");
				userRepository.save(user);
			}
		};
	}

}
