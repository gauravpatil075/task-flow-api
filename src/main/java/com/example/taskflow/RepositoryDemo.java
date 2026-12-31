package com.example.taskflow;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.taskflow.entity.User;
import com.example.taskflow.repository.UserRepository;

@Component
public class RepositoryDemo implements CommandLineRunner {

	private final UserRepository userRepo;
	
	public RepositoryDemo(UserRepository userRepo) {
		this.userRepo=userRepo;
	}
	@Override
	public void run(String... args) throws Exception {
		if(!userRepo.existsByEmail("demo@test.com")) {
			User u = new User();
			u.setName("Demo User");
			u.setEmail("demo@test.com");
			u.setPassword("32753");
			userRepo.save(u);
		}
		
		System.out.println("User in database:" + userRepo.count());
		
		userRepo.findByEmail("demo@test.com").ifPresent(u->System.out.println("Found: "+u.getName()));
		
	}

}
