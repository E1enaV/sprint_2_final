package model;

public class Meat extends Food {

    public Meat(int amount, double price) {
        super(amount, price, false);
    }
    // Класс Meat возвращает скидку в 0% (так как в задании не указано иное)
}