package com.pezesha.loanmanager;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class LoanManagerApplication {

	public static void main(String[] args) {SpringApplication.run(LoanManagerApplication.class, args);}

}
