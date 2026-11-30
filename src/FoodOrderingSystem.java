

abstract class FoodOrder {

    abstract void calculateBill();

    abstract void prepareOrder();
}

// Child class 1
class PizzaOrder extends FoodOrder {

    void calculateBill() {
        int price = 250;
        int quantity = 2;

        System.out.println("Pizza Bill: " + (price * quantity));
    }

    void prepareOrder() {
        System.out.println("Preparing Pizza with cheese and toppings");
    }
}

// Child class 2
class BurgerOrder extends FoodOrder {

    void calculateBill() {
        int price = 120;
        int quantity = 3;

        System.out.println("Burger Bill: " + (price * quantity));
    }

    void prepareOrder() {
        System.out.println("Preparing Burger with vegetables and cheese");
    }
}

// Child class 3
class BiryaniOrder extends FoodOrder {

    void calculateBill() {
        int price = 180;
        int quantity = 2;

        System.out.println("Biryani Bill: " + (price * quantity));
    }

    void prepareOrder() {
        System.out.println("Preparing Biryani with rice and spices");
    }
}

// Main class
public class FoodOrderingSystem {

    public static void main(String[] args) {

        PizzaOrder p = new PizzaOrder();
        BurgerOrder b = new BurgerOrder();
        BiryaniOrder br = new BiryaniOrder();

        System.out.println("----- Pizza Order -----");
        p.calculateBill();
        p.prepareOrder();

        System.out.println();

        System.out.println("----- Burger Order -----");
        b.calculateBill();
        b.prepareOrder();

        System.out.println();

        System.out.println("----- Biryani Order -----");
        br.calculateBill();
        br.prepareOrder();
    }
}
