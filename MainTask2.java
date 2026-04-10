import java.io.IOException;
import java.util.List;

public class MainTask2 {
    public static void main(String[] args) {
        String inputFile = "shapes.txt";
        String outputFile = "results.txt";

        try {
            System.out.println("\nReading shapes from " + inputFile);
            List<Shape> shapes = ShapeManager.readShapesFromFile(inputFile);

            if (shapes.isEmpty()) {
                System.out.println("No shapes were created");
                return;
            }

            System.out.println("\nCreated shapes:");
            for (int i = 0; i < shapes.size(); i++) {
                System.out.printf("%d) %s\n", i + 1, shapes.get(i));
            }

            ShapeManager.saveResultsToFile(outputFile, shapes);
            System.out.println("\nResults saved to: " + outputFile);
        } catch (IOException e) {
            System.err.println("File error: " + e.getMessage());
        }
    }
}
