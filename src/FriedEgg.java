/**
 * A concrete Decorator adding a fried egg to a hamburger.
 */
public class FriedEgg extends HamburgerDecorator {
    public FriedEgg(Hamburger hamburger) {
        super(hamburger);
    }

    @Override
    public String serve() {
        return super.serve() + " with fried egg";
    }
}
