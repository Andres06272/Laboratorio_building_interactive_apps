package co.edu.unipiloto.beeradviser;

import java.util.ArrayList;
import java.util.List;

public class ShippingExpert {
    public List<String> getShippingTypes(String category) {
        List<String> types = new ArrayList<>();

        if (category.equals("sobres")) {
            types.add("Sobres tamaño carta");
            types.add("Sobres tamaño oficio");
            types.add("Sobres regalo");
        } else if (category.equals("paquetes")) {
            types.add("Paquetes pequeños (hasta 1kg)");
            types.add("Paquetes medianos (1-5kg)");
            types.add("Paquetes grandes (5-10kg)");
        } else if (category.equals("documentos")) {
            types.add("Documentos urgentes");
            types.add("Documentos normales");
            types.add("Documentos certificados");
        } else if (category.equals("electrónicos")) {
            types.add("Dispositivos pequeños");
            types.add("Dispositivos medianos");
            types.add("Dispositivos frágiles");
        } else {
            types.add("No hay tipos disponibles para esta categoría");
        }

        return types;
    }
}
