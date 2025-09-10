package co.edu.unipiloto.beeradviser;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.TextView;
import java.util.List;

public class FindBeerActivity extends Activity {
    private BeerExpert beerExpert = new BeerExpert();
    private ShippingExpert shippingExpert = new ShippingExpert();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_beer);
    }

    // Called when the beer button gets clicked
    public void onClickFindBeer(View view) {
        // Get a reference to the TextView
        TextView brands = (TextView) findViewById(R.id.beer_brands);

        // Get a reference to the Spinner
        Spinner color = (Spinner) findViewById(R.id.beer_color);

        // Get the selected item in the Spinner
        String beerType = String.valueOf(color.getSelectedItem());

        // Get recommendations from BeerExpert
        List<String> brandsList = beerExpert.getBrands(beerType);
        StringBuilder brandsFormatted = new StringBuilder();

        for (String brand : brandsList) {
            brandsFormatted.append(brand).append("\n");
        }

        // Display the selected item
        brands.setText(brandsFormatted.toString());
    }

    // Called when the shipping button gets clicked
    public void onClickFindShipping(View view) {
        // Get a reference to the TextView
        TextView types = (TextView) findViewById(R.id.shipping_types);

        // Get a reference to the Spinner
        Spinner category = (Spinner) findViewById(R.id.shipping_category);

        // Get the selected item in the Spinner
        String shippingCategory = String.valueOf(category.getSelectedItem());

        // Get recommendations from ShippingExpert
        List<String> typesList = shippingExpert.getShippingTypes(shippingCategory);
        StringBuilder typesFormatted = new StringBuilder();

        for (String type : typesList) {
            typesFormatted.append(type).append("\n");
        }

        // Display the selected item
        types.setText(typesFormatted.toString());
    }
}
