public class Square implements Shape {
    private double side;

    public Square(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Square side must be a positive number");
        }
        this.side = side;
    }

    @Override
    public double calculateArea() {
        return side * side;
    }

    @Override
    public double calculatePerimeter() {
        return 4 * side;
    }

    public double getSide() {
        return side;
    }

    @Override
    public String toString() {
        return String.format("Square (side=%.2f, area=%.2f, perimeter=%.2f)",
                side, calculateArea(), calculatePerimeter());
    }
}
