import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Available Currencies: USD, INR, EUR, GBP");

        System.out.print("Enter Base Currency: ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter Target Currency: ");
        String target = sc.next().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        double rate = getExchangeRate(base, target);

        if (rate == 0) {
            System.out.println("Invalid currency selection!");
        } else {
            double convertedAmount = amount * rate;

            System.out.println("\nConverted Amount: "
                    + getSymbol(target)
                    + String.format("%.2f", convertedAmount));
        }

        sc.close();
    }

    // Exchange rates (example values)
    public static double getExchangeRate(String base, String target) {

        if (base.equals("USD") && target.equals("INR"))
            return 85.50;

        if (base.equals("INR") && target.equals("USD"))
            return 0.012;

        if (base.equals("USD") && target.equals("EUR"))
            return 0.86;

        if (base.equals("EUR") && target.equals("USD"))
            return 1.16;

        if (base.equals("USD") && target.equals("GBP"))
            return 0.74;

        if (base.equals("GBP") && target.equals("USD"))
            return 1.35;

        if (base.equals(target))
            return 1.0;

        return 0;
    }

    // Currency symbols
    public static String getSymbol(String currency) {

        switch (currency) {
            case "USD":
                return "$";

            case "INR":
                return "₹";

            case "EUR":
                return "€";

            case "GBP":
                return "£";

            default:
                return "";
        }
    }
}