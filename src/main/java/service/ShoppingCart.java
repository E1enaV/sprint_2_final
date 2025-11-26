package service;

import model.*;

public class ShoppingCart {
    private Food[] products;

    public ShoppingCart(Food[] products) {
        this.products = products;
    }

    // Получить общую сумму товаров в корзине без скидки
    public double getTotalPrice() {
        double result = 0.0;
        for (Food product : products) {
            result += product.getAmount() * product.getPrice();
        }
        return result;
    }

    // Получить общую сумму товаров в корзине со скидкой
    public double getTotalPriceDiscount() {
        double result = 0.0;
        for (Food product : products) {
            double priceWithoutDiscount = product.getAmount() * product.getPrice();
            double discount = product.getDiscount();
            priceWithoutDiscount *= 1 - discount / 100;
            result += priceWithoutDiscount;
        }
        return result;
    }

    // Получить общую сумму всех вегетарианских продуктов в корзине без скидки
    public double getTotalVegetarianPrice() {
        double result = 0.0;
        for (Food product : products) {
            if (product.isVegetarian()) {
                result += product.getAmount() * product.getPrice();
            }
        }
        return result;
    }
}
