package com.example.marketplace;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class ProductCatalog {
    private Map<Integer, Product> productsMap = new HashMap<>();

    public void addProduct(Product product){
        productsMap.put(product.getId(), product);
        System.out.println("Товар " + product.getName() + " добавлен в каталог.");
    }

    public List<Product> getAllProducts(){
        return new ArrayList<>(productsMap.values());
    }

    public Product findById(int id){
        return productsMap.get(id);
    }
    public List<Product> filterByPrice(double minPrice, double maxPrice){
        return productsMap.values()
                .stream()
                .filter(p -> p.getPrice() >= minPrice  && p.getPrice() <= maxPrice)
                .toList();
    }

}
