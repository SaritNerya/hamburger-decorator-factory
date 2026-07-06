/**
 * A Factory that wraps a given {@link Hamburger} with the topping decorator
 * matching a two-letter menu code (ch / or / sa / fe).
 */
public class ToppingFactory {
    public static Hamburger addTopping(String code, Hamburger hamburger) {
        switch (code) {
            case "ch":
                return new Chips(hamburger);
            case "or":
                return new OnionRings(hamburger);
            case "sa":
                return new Salad(hamburger);
            case "fe":
                return new FriedEgg(hamburger);
            default:
                throw new RuntimeException("wrong Topping");
        }
    }
}
