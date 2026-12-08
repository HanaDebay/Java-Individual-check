package ug.scoops;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args){
        Flavour vanilla = new Flavour("Vanilla", new BigDecimal("2000"));

        System.out.println(vanilla.getName() + " costs " + vanilla.getPrice());
    }

}
/**
 The fields are private to protect the object's data and ensure it can only be accessed through its methods.
 There is no setter for the price because the price should remain valid and unchanged after the object is created.
 */