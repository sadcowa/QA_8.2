import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ShapeManager {

    public static List<Shape> readShapesFromFile(String filename) throws IOException {
        List<Shape> shapes = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                try {
                    String[] parts = line.split("\\s+");
                    String type = parts[0];

                    double[] params = new double[parts.length - 1];
                    for (int i = 1; i < parts.length; i++) {
                        params[i - 1] = Double.parseDouble(parts[i]);
                    }

                    Shape shape = ShapeFactory.createShape(type, params);
                    shapes.add(shape);
                    System.out.println("Created shape: " + shape);

                } catch (NumberFormatException e) {
                    System.err.println("Error in line " + lineNumber + ": " + line);
                    System.err.println("Reason: Invalid number format - " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.err.println("Error in line " + lineNumber + ": " + line);
                    System.err.println("Reason: " + e.getMessage());
                }
            }
        }

        return shapes;
    }

    public static void saveResultsToFile(String filename, List<Shape> shapes) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Calculation report:\n");
            writer.write("_".repeat(50) + "\n");

            for (int i = 0; i < shapes.size(); i++) {
                Shape shape = shapes.get(i);
                writer.write(String.format("%d. %s\n", i + 1, shape.toString()));
            }

            writer.write("_".repeat(50) + "\n");

            //суммарная площадь фигур
            double totalArea = shapes.stream().mapToDouble(Shape::calculateArea).sum();
            writer.write(String.format("Total area across all shapes: %.2f\n", totalArea));
        }
    }
}
