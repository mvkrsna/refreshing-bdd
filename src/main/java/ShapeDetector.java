public class ShapeDetector {

    public String detectShape(int sides) {
        return switch (sides) {
            case 3 -> "Triangle";
            case 4 -> "Quadrilateral";
            case 5 -> "Pentagon";
            case 6 -> "Hexagon";
            case 7 -> "Heptagon";
            case 8 -> "Octagon";
            case 9 -> "Nonagon";
            case 10 -> "Decagon";
            default -> "Unknown shape";
        };
    }
}
