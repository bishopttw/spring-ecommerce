package com.bishopttw.mms_spring_welcome.data;

import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;

public class ProductData {

    private static Faker faker = Faker.instance();

    public static List<Product> getProducts(){
        List<Product> products = new ArrayList<>();

        for (int i = 0; i < 12; i++){
            Product product = new Product();
            product.setId(faker.number().randomDigit());
            product.setPrice(faker.number().randomDigit());
            product.setDescription(faker.commerce().department());
            product.setName(faker.commerce().productName());
            product.setImage("https://picsum.photos/seed/" + i + "/200/200");
            product.setQuantity(faker.number().randomDigit());

            products.add(product);
        }

        return products;
    }

}
