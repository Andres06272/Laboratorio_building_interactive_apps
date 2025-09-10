package co.edu.unipiloto.beeradviser;

import java.util.ArrayList;
import java.util.List;

public class BeerExpert {
    public List<String> getBrands(String beerType) {
        List<String> brands = new ArrayList<>();

        if (beerType.equals("light")) {
            brands.add("Jail Pale Ale");
            brands.add("Gout Stout");
        } else if (beerType.equals("amber")) {
            brands.add("Jack Amber");
            brands.add("Red Moose");
        } else if (beerType.equals("brown")) {
            brands.add("Brown Bear Beer");
            brands.add("Bock");
        } else if (beerType.equals("dark")) {
            brands.add("Dark Dragon");
            brands.add("Black Raven");
        } else {
            brands.add("No beers found for this type");
        }

        return brands;
    }
}
