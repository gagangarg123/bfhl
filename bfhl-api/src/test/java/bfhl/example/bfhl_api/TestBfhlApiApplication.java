package bfhl.example.bfhl_api;

import org.springframework.boot.SpringApplication;

public class TestBfhlApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(BfhlApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
