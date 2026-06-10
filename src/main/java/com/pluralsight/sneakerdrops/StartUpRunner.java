package com.pluralsight.sneakerdrops;

import com.pluralsight.sneakerdrops.data.BrandRepository;
import com.pluralsight.sneakerdrops.data.SneakerRepository;
import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class StartUpRunner implements CommandLineRunner {
    private final BrandRepository brandRepository;
    private  final SneakerRepository sneakerRepository;
    @Autowired
    public StartUpRunner(BrandRepository brandRepository, SneakerRepository sneakerRepository) {
        this.brandRepository = brandRepository;
        this.sneakerRepository = sneakerRepository;
    }

    @Override
    public void run(String... args) throws Exception {
    seedData();
        Scanner userScanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
                System.out.println("""
                        === Sneaker Library ===
                        1) List all Games
                        0) Quit
                        =======================
                """);

            switch(userScanner.nextInt()){
                case 1 -> listSneakers();
                case 0 -> running = false;
                default -> System.out.println("Unknown option");
            }

        }

    }
    private void listSneakers() {
        System.out.println(" You have " + sneakerRepository.count() + "Sneakers");
        for (Sneaker s : sneakerRepository.findAll()) {
            System.out.println(s.getId() + " - "  + s.getModel() +  " _ " + s.getReleaseYear() +  " - " + s.getPrice());

        }
    }

    private void seedData(){
        if (brandRepository.count() == 0){
            brandRepository.save(new Brand("Nike"));
            brandRepository.save(new Brand("Jordan"));
            brandRepository.save(new Brand("Adidas"));
            brandRepository.save(new Brand("New Balance"));
        }
        if (sneakerRepository.count() == 0){
            sneakerRepository.save(new Sneaker(1982, 89.99, "Nike Air Force 1"));
            sneakerRepository.save(new Sneaker(1985, 64.99, "Air Jordan 1"));
            sneakerRepository.save(new Sneaker(1950, 100.00, "Samba"));
            sneakerRepository.save(new Sneaker(1988, 74.99, "Men's 574"));
        }
    }
}
