import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        boolean finished = false;
        float total = 0;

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
        while (!finished) {
            ResourceBundle resourceBundle = ResourceBundle.getBundle("LanguageBundle", locale);
            String item = resourceBundle.getString("item");
            System.out.println(item + ": \n");
            System.out.println("1. " + resourceBundle.getString("item1"));
            System.out.println("2. " + resourceBundle.getString("item2"));
            System.out.println("3. " + resourceBundle.getString("item3"));
            System.out.println("0. " + "exit");

            int itemNum = scanner.nextInt();
            if (itemNum != 0) {
            System.out.println(resourceBundle.getString("price") + ": \n");
            float price = scanner.nextFloat();
            System.out.println(resourceBundle.getString("quantity") + ": \n");
            int quantity = scanner.nextInt();
            float subTotal = price * quantity;
                System.out.println(resourceBundle.getString("added") +".");
                total += subTotal;
                System.out.println(resourceBundle.getString("subtotal") + ": " + total);
            }
            else{
                finished = true;
                System.out.println(resourceBundle.getString("total") + ": " + total);
                System.out.println(resourceBundle.getString("finish"));
            }


        }

    }
}
