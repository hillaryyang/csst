import java.util.ArrayList;
import java.util.List;

public class cafeItem {
    private String name;
    private double price;
    private List<String> allergens = new ArrayList<>();

    public cafeItem(String n, double p, List<String> a) {
        name = n; price = p; allergens = a;
    }

    public void addAllergens(String s) { allergens.add(s); }
    public List<String> getAllergens() {return allergens;}

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String toString() {
        String f = String.format("%.2f", price);
        return name + " - $" + f;
    }
}
