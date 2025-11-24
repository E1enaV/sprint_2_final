import model.Food;
import model.Meat;
import model.Apple;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Food meat = new Meat(5, 100.0);
        Food redApple = new Apple(10, 50.0, "red");
        Food greenApple = new Apple(8, 60.0, "green");

        Food[] products = {meat, redApple, greenApple};

        ShoppingCart cart = new ShoppingCart(products);

        // Выводим суммы на экран
        System.out.println("Общая сумма товаров без скидки: " + cart.getTotalPrice());
        System.out.println("Общая сумма товаров со скидкой: " + cart.getTotalPriceDiscount());
        System.out.println("Сумма всех вегетарианских продуктов без скидки: " + cart.getTotalVegetarianPrice());
    }
}
