/**
 * Represents a rectangle. This class stores the associated width and height of the rectangle,
 * computes its area, and can scale the rectangle. It can also compare areas with other rectangles.
 */

public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle.
   *
   * @param w width of the rectangle
   * @param h height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of this rectangle.
   *
   * @return the rectangle's area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the factor by which the rectangle is scaled.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether a rectangle has a greater area than {@code other}.
   *
   * @param other another rectangle object.
   * @return whether this rectangle has a greater area than another.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
