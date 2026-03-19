import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class Service {
    private Locale locale;
    private List<Item> shoppingCart = new java.util.ArrayList<>();
    public Service(Locale locale) {
        this.locale = locale;
    }
    public void addItemToCart(Item item) {
        shoppingCart.add(item);
    }
    public List<Item> getShoppingCart() {
        return shoppingCart;
    }
    public double calculateTotal() {
        double total = 0;
        for (Item item : shoppingCart) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    public void clearCart() {
        shoppingCart.clear();
    }
    public void printCart() {
        ResourceBundle resourceBundle = ResourceBundle.getBundle("LanguageBundle", locale);

        System.out.println(resourceBundle.getString("shoppingCart") + ":");
        for (Item item : shoppingCart) {
            System.out.printf("%s - %s : %.2f, %s : %d\n",item.getName(),resourceBundle.getString("priceText"),item.getPrice(),resourceBundle.getString("quantityText"),item.getQuantity());
        }
    }
}

