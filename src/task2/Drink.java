package task2;

public class Drink {
    private double price;

    public Drink(double price) {
        this.price = price;
    }

    public double setPrice(double price){
        if (price < 0){
            throw new IllegalArgumentException("Pris skal være over 0! Ikke: "+ price);
        }
        return price;
    }

    @Override
    public String toString() {
        return "Drink price: "+ price;
    }
}
