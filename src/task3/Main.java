package task3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    void main() {

        /* opgave 3 metodekald i main: try {
            ArrayList<String> files = readLines("unvalid.txt");
            for (String f : files) {
                System.out.println(f);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Filen findes ikke: " + e.getMessage());
        }*/

        // opgave 3b metodekald med throws og try catch i main
        try {
            ArrayList<String> lines = readLines("tester.txt");
            for (String l: lines) {
                System.out.println(l);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Filen findes ikke!");
        }


    }


    // opgave 3b metode
    public ArrayList readLines(String path) throws FileNotFoundException {
        ArrayList lines = new ArrayList<>();
        Scanner scan = new Scanner(new File(path));

        while (scan.hasNextLine()) {
            lines.add(scan.nextLine());
        }
        scan.close();

        return lines;
    }


   /* opgave 3 metode: public ArrayList<String> readLines(String path) throws FileNotFoundException {
        ArrayList<String> lines = new ArrayList<>();
        Scanner scan = new Scanner(new File(path));

            while (scan.hasNextLine()) {
                lines.add(scan.nextLine());
            }
            scan.close();
       return lines;
   }*/




}


