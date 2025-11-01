package com.Alex.WineCellar;

import com.Alex.WineCellar.model.Wine;
import com.Alex.WineCellar.model.WineRepository;
import com.Alex.WineCellar.model.WineType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WineCellarApplication {

	public static void main(String[] args) {
		SpringApplication.run(WineCellarApplication.class, args);
	}
    @Bean
	CommandLineRunner seed(WineRepository repo){
		return args ->{
			if (repo.count() == 0){
				repo.save(new Wine(null, "Chianti Classico", 2019, WineType.RED, 13.5, "Tuscany", 6));
				repo.save(new Wine(null, "Moscato d'Asti", 2021, WineType.DESSERT, 5.5, "Piedmont", 3));
				repo.save(new Wine(null, "Pizzolato Organic", 2021, WineType.SPARKLING, 11, "Venice", 12));
				repo.save(new Wine(null, "Mateus", 2023, WineType.ROSE, 11, "Portugal", 10));
				repo.save(new Wine(null, "Marie d'Alsace Biecher", 2023, WineType.WHITE, 12.5, "Alsace", 12));
			}
		};
	}
}
