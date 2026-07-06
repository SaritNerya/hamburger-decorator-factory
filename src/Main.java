import java.util.Scanner;

/**
 * Interactive console demo for the Hamburger ordering system.
 * <p>
 * Lets the user pick a base hamburger via {@link HamburgerFactory}, then add
 * any number of toppings, in any order, via {@link ToppingFactory} (the
 * Decorator pattern), and finally prints the fully decorated description.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        hamburgerMenu(scanner);
    }

    public static void hamburgerMenu(Scanner scanner) {
        System.out.println("Choose from the following hamburgers:\n" +
                "cl: classic\n" +
                "sp: spicy\n" +
                "la: lamb\n" +
                "hm: homemade");

        // Use the Hamburger Factory to create a Hamburger
        String burgerChoice = scanner.nextLine();
        Hamburger hamburger = HamburgerFactory.createHamburger(burgerChoice);

        String choice = "";
        while (!choice.equals("s")) {
            System.out.println("Choose from the following options:\n" +
                    "a: add topping\n" +
                    "s: serve");
            choice = scanner.nextLine();
            if (choice.equals("a")) {
                hamburger = toppingMenu(scanner, hamburger);
            }
            if (choice.equals("s")) {
                System.out.println(hamburger.serve());
            }
        }
    }

    public static Hamburger toppingMenu(Scanner scanner, Hamburger hamburger) {
        System.out.println("Choose from the following toppings:\n" +
                "ch: chips\n" +
                "or: onion rings\n" +
                "sa: salad\n" +
                "fe: friedEgg");

        // Use the Hamburger-Topping Factory to create a decorated Hamburger
        String toppingChoice = scanner.nextLine();
        return ToppingFactory.addTopping(toppingChoice, hamburger);
    }
}
