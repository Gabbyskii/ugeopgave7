package task1;

import java.util.Scanner;

public class Main {
    Scanner scan = new Scanner(System.in);

     void main() {
         int result = promptNumber("Indtast et tal:");
         System.out.println("Tastede: " + result);


    }


    public int promptNumber(String msg) {
        System.out.println(msg);
        try {
            return Integer.parseInt(scan.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Indtast et tal!!");
            return promptNumber(msg);
        }
    }



}
