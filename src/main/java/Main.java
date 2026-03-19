import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        boolean finished = false;

            System.out.println("Please select a language:");
            System.out.println("1. English");
            System.out.println("2. Finnish / Suomi");
            System.out.println("3. Swedish / Svenska");
            System.out.println("4. Japanese / 日本語");
            Scanner scanner = new Scanner(System.in);
            int choice = scanner.nextInt();
            Locale locale;
            switch (choice) {
                case 1:
                    locale = new Locale("en", "US");
                    break;
                case 2:
                    locale = new Locale("fi", "FI");
                    break;
                case 3:
                    locale = new Locale("sv", "SE");
                    break;
                case 4:
                    locale = new Locale("ja", "JP");
                    break;
                default:
                    System.out.println("Invalid choice, defaulting to English.");
                    locale = new Locale("en", "US");
            }
            Service service = new Service(locale);
        while (!finished) {
            ResourceBundle resourceBundle = ResourceBundle.getBundle("LanguageBundle", locale);
            String item = resourceBundle.getString("item");
            System.out.println(item + ": \n");
            System.out.println("1. " + resourceBundle.getString("item1"));
            System.out.println("2. " + resourceBundle.getString("item2"));
            System.out.println("3. " + resourceBundle.getString("item3"));
            System.out.println("0. " + "exit");

            int itemNum = scanner.nextInt();
            switch (itemNum) {
                case 1:
                    Item itemEntity = new Item(resourceBundle.getString("item1"));
                    System.out.println(resourceBundle.getString("price") + ": \n");
                    itemEntity.setPrice(scanner.nextFloat());
                    System.out.println(resourceBundle.getString("quantity") + ": \n");
                    itemEntity.setQuantity(scanner.nextInt());
                    service.addItemToCart(itemEntity);
                    System.out.println(resourceBundle.getString("added") +".");
                    service.calculateTotal();
                    service.printCart();
                    break;
                case 2:
                    Item itemEntity2 = new Item(resourceBundle.getString("item2"));
                    System.out.println(resourceBundle.getString("price") + ": \n");
                    itemEntity2.setPrice(scanner.nextFloat());
                    System.out.println(resourceBundle.getString("quantity") + ": \n");
                    itemEntity2.setQuantity(scanner.nextInt());
                    service.addItemToCart(itemEntity2);
                    System.out.println(resourceBundle.getString("added") +".");
                    //service.calculateTotal();
                    service.printCart();
                    break;
                case 3:
                    Item itemEntity3 = new Item(resourceBundle.getString("item3"));
                    System.out.println(resourceBundle.getString("price") + ": \n");
                    itemEntity3.setPrice(scanner.nextFloat());
                    System.out.println(resourceBundle.getString("quantity") + ": \n");
                    itemEntity3.setQuantity(scanner.nextInt());
                    service.addItemToCart(itemEntity3);
                    System.out.println(resourceBundle.getString("added") +".");
                    //service.calculateTotal();
                    service.printCart();
                    break;
                case 0:
                    finished = true;
                    System.out.printf("%s : %.2f %s\n", resourceBundle.getString("total"),service.calculateTotal(), resourceBundle.getString("currency"));
                    System.out.println(resourceBundle.getString("finish"));
                    service.clearCart();
                    break;
                default:
                    System.out.println(resourceBundle.getString("invalid"));

            }


        }

    }
}
