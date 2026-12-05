/**
 * Exercise Cleanup.
 */

public class Rectangle {
  /**
   * Represents a rectangle with a width and height.
   */
  private double width;
  private double height;

  /**
   * Constructs a rectangle with dimensions w h.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    width = w;
    height = h;
  }

  /**
   * Calculates the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by the specified factor.
   *
   * @param factor the scaling factor
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Checks whether this rectangle is larger than another rectangle.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle has a larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
