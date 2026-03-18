package task2;

public class Main {
    void main() {
        try {
            Drink drink1 = new Drink(-1);
            drink1.setPrice(-1);
        } catch (IllegalArgumentException e){
            System.out.println("Ugyldigt: "+ e.getMessage());
        }

    }

}
