/**
 * The Component of the Decorator design pattern: both the base hamburgers
 * and every topping decorator implement this single-method interface, so
 * a decorated hamburger can be treated exactly like a plain one.
 * <p>
 * Supplied by the course staff as part of the exercise skeleton.
 */
public interface Hamburger {
    String serve();
}
