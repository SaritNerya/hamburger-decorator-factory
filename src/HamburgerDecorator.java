/**
 * The abstract Decorator of the design pattern. Wraps another
 * {@link Hamburger} (either a base hamburger or another decorator) and, by
 * default, simply forwards {@link #serve()} to it. Concrete toppings extend
 * this class and append their own text to the result.
 */
public abstract class HamburgerDecorator implements Hamburger {
    protected Hamburger hamburger;

    public HamburgerDecorator(Hamburger hamburger) {
        this.hamburger = hamburger;
    }

    @Override
    public String serve() {
        return hamburger.serve();
    }
}
