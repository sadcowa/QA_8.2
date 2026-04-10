public class ShapeFactory {

    public static Shape createShape(String type, double... params) {
        return switch (type.toLowerCase()) {
            case "circle" -> {
                if (params.length != 1) {
                    throw new IllegalArgumentException("Circle requires 1 parameter (radius)");
                }
                yield new Circle(params[0]);
            }
            case "square" -> {
                if (params.length != 1) {
                    throw new IllegalArgumentException("Square requires 1 parameter (side)");
                }
                yield new Square(params[0]);
            }
            case "triangle" -> {
                if (params.length != 3) {
                    throw new IllegalArgumentException("Triangle requires 3 parameters (a, b, c)");
                }
                yield new Triangle(params[0], params[1], params[2]);
            }
            default -> throw new IllegalArgumentException("Unknown shape type: " + type);
        };
    }
}
