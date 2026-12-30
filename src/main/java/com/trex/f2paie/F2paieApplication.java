package com.trex.f2paie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class F2paieApplication {
/*
extends SpringBootServletInitializer

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(F2paieApplication.class);
	} */

	public static void main(String[] args) {
		SpringApplication.run(F2paieApplication.class, args);
	}
}
