/**
 * A simple Factory that builds a base {@link Hamburger} from its two-letter
 * menu code (cl / sp / la / hm).
 */
public class HamburgerFactory {
    public static Hamburger createHamburger(String code) {
        switch (code) {
            case "cl":
                return new ClassicHamburger();
            case "sp":
                return new SpicyHamburger();
            case "la":
                return new LambHamburger();
            case "hm":
                return new HomemadeHamburger();
            default:
                throw new RuntimeException("wrong Hamburger");
        }
    }
}
