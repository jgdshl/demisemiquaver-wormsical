package com.demisemiquaver.wormsical;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.demisemiquaver.wormsical")
public class WormsicalApplication {

	public static void main(String[] args) {
		SpringApplication.run(WormsicalApplication.class, args);
	}

}
