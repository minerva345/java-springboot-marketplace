package com.example.marketplace;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller; // Нужен именно этот импорт!
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@Controller
public class Main {

    private static final ProductCatalog catalog = new ProductCatalog();

    public static void main(String[] args) {
        catalog.addProduct(new Product(1, "Royal Kludge R65", 120.0, "Механическая клавиатура"));
        catalog.addProduct(new Product(2, "VGN VXE r1", 79.0, "Игровая мышь"));
        catalog.addProduct(new Product(3, "Evolution", 179.0, "Монитор"));

        SpringApplication.run(Main.class, args);
    }


    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("products", catalog.getAllProducts());
        return "index";
    }
}