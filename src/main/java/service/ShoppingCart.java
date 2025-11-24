package service;

import model.Food;

public class ShoppingCart {

    private Food[] products;

    public ShoppingCart(Food[] products) {
        this.products = products;
    }

    // Получить общую сумму товаров в корзине без скидки
    public double getTotalPrice() {
        double result = 0.0;
        for (Food products : products) {
            result += products.getAmount() * products.getPrice();
        }
        return result;
    }

    // Получить общую сумму товаров в корзине со скидкой
    public double getTotalPriceDiscount() {
        double result = 0.0;
        for (Food products : products) {
            double priceWithoutDiscount = products.getAmount() * products.getPrice();
            double discount = products.getDiscount();
            priceWithoutDiscount *= 1 - discount / 100;
            result += priceWithoutDiscount;
        }
        return result;
    }

    // Получить общую сумму всех вегетарианских продуктов в корзине без скидки
    public double getTotalVegetarianPrice() {
        double result = 0.0;
        for (Food products : products) {
            if (products.isVegetarian()) {
                result += products.getAmount() * products.getPrice();
            }
        }
        return result;
    }
}
