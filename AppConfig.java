package com.durga.main.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.durga.main.bean.Student;

@Configuration
public class AppConfig{

  
	@Bean
	public CommandLineRunner cmd() {
		
		return new CommandLineRunner() {
			
			@Override
			public void run(String... args) throws Exception 
			{
				std1().display();
				
				System.out.println("------------");
				std2().display();
				
			}
		};
		
	}
	
	
	@Bean
	public Student std1() 
	{
		return new Student("Mohanty", "Korba", 25);
	}
	
	@Bean
	public Student std2() 
	{
		return new Student("Anubhav", "Dipka", 25);
	}

	

}
