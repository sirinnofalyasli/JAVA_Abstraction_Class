package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Store {
    public static void main(String[] args) {
       ProductForSale[] products = new ProductForSale[10];

       products[0] = new Bread("Wholemeal", 10.0, "Ekmek", true);
       products[1] = new Chocolate("With nuts", 25.0, "Çikolata", true);
       products[2] = new Coke("Zero", 15, "İçecek", true);
       listProducts(products);
        //listProducts();
    }


    public static void listProducts(ProductForSale[] products) {
        for(ProductForSale product : products) {
            if(product != null) {
                System.out.println(product.showDetails());
            }
        }
    }
}