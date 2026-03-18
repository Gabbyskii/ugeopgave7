package task2_b;

import java.util.ArrayList;

public class Main {

    void main(){
        ArrayList<String>items = new ArrayList<>();
        items.add("bread");
        items.add("buter");
        items.add("pålæg");
        items.add("skyr");

        try {
            System.out.println(getItem(items, 5));
        } catch (IllegalArgumentException e) {
            System.out.println("Ugyldigt: "+ e.getMessage());
        }


    }



    public String getItem(ArrayList<String> items, int index) {
        if (index >= items.size() || index < 0 ){
            throw new IllegalArgumentException("Index " + index +
                    " er uden for range 0-" + (items.size()-1) +"!!!");
        }
        return items.get(index);
    }


}
