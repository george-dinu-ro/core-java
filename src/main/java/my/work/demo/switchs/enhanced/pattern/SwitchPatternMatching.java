package my.work.demo.switchs.enhanced.pattern;

public class SwitchPatternMatching {
    static void main() {
        computeCirclePerimeter();
        computeRectanglePerimeter();
        computeNull();
    }

    private static void computeCirclePerimeter() {
        System.out.println("\ncomputeCirclePerimeter");
        Shape shape = new Circle(5);

        computePerimeterUsingInstanceOf(shape);
        computePerimeterUsingSwitchPattern(shape);
    }

    private static void computeRectanglePerimeter() {
        System.out.println("\ncomputeRectanglePerimeter");
        Shape shape = new Rectangle(3, 4);

        computePerimeterUsingInstanceOf(shape);
        computePerimeterUsingSwitchPattern(shape);
    }

    private static void computeNull() {
        System.out.println("\ncomputeNull");
        computePerimeterUsingInstanceOf(null);
        computePerimeterUsingSwitchPattern(null);
    }

    private static void computePerimeterUsingInstanceOf(Shape shape) {
        System.out.println("\ncomputePerimeterUsingInstance");

        if (shape == null) {
            System.out.println("Shape is null");

        } else if (shape instanceof Circle(int radius)) {
            System.out.println(2 * Math.PI * Math.pow(radius, 2));

        } else if (shape instanceof Rectangle(int length, int width)) {
            System.out.println((double) (2 * length * width));

        } else {
            System.out.println("Shape is not a Circle or Rectangle" + shape);
        }
    }

    private static void computePerimeterUsingSwitchPattern(Shape shape) {
        System.out.println("\ncomputePerimeterUsingSwitchPattern");

        try {
            double perimeter = switch (shape) {
                case Circle(int radius) -> 2 * Math.PI * Math.pow(radius, 2);
                case Rectangle(int length, int width) -> 2 * length * width;
                case null -> throw new IllegalArgumentException("Shape is null");
                default -> throw new IllegalStateException("Shape is not a Circle or Rectangle: " + shape);
            };

            System.out.println(perimeter);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

}
