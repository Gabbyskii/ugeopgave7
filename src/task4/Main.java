package task4;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    void main(){

        ArrayList<String> data = new ArrayList<>();
        data.add("Espresso, En kraftfuld og koncentreret kaffe, 25.0");
        data.add("Latte, Espresso med dampet mælk, 45.0");
        data.add("Cola, Kold og brusende, 30.0");
        //opg. 5 udvidelse med parseDouble
        data.add("Vand, Stille kildevand, gratis");


        for (String d: data){

            String[] values = d.split(",");
            String itemName = values[0].trim();
            String descript = values[1].trim();
            try { // putter try catch over parseDouble
                double price = Double.parseDouble(values[2].trim());
                System.out.println(itemName + ": " + descript + " (" + price + " kr)");
            } catch (NumberFormatException e) {
                System.out.println(itemName + " - kunne ikke læse pris: '" + values[2].trim()+"' ");
            }

        }


    }




}
