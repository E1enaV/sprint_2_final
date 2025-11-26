import model.*;
import model.constants.Colour;
import service.*;

public class Main {
    public static void main(String[] args) {
        Food meat = new Meat(5, 100.0);
        Food redApple = new Apple(10, 50.0, Colour.RED);
        Food greenApple = new Apple(8, 60.0, Colour.GREEN);

        Food[] products = {meat, redApple, greenApple};

        ShoppingCart cart = new ShoppingCart(products);

        System.out.printf("Общая сумма товаров без скидки: %.2f%n", cart.getTotalPrice());
        System.out.printf("Общая сумма товаров со скидкой: %.2f%n", cart.getTotalPriceDiscount());
        System.out.printf("Сумма всех вегетарианских продуктов без скидки: %.2f%n", cart.getTotalVegetarianPrice());
    }
}
