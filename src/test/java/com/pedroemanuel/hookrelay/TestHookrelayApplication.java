package com.pedroemanuel.hookrelay;

import org.springframework.boot.SpringApplication;

public class TestHookrelayApplication {

	public static void main(String[] args) {
		SpringApplication.from(HookrelayApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
