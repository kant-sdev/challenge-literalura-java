package com.example.challenge_literalura;

import com.example.challenge_literalura.views.PrincipalView;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChallengeLiteraluraApplication implements CommandLineRunner {

	private final PrincipalView principalView;

	public ChallengeLiteraluraApplication(PrincipalView principalView){
		this.principalView = principalView;
	}

	public static void main(String[] args) {
		SpringApplication.run(ChallengeLiteraluraApplication.class, args);
	}

	@Override
	public  void run(String... args){
		principalView.run();
	}
}
