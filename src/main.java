import java.util.ArrayList;

public class Main {
        public static void main(String[] args) {
        ArrayList<Box> boxes = new ArrayList<>();
        boxes.add(new Box(0, 0, 10, 10));
        boxes.add(new Box(5, 5, 10, 10));
        boxes.add(new Box(50, 50, 5, 5));

        Box first = boxes.get(0);
        for (Box b : boxes) {
            if (first.intersects(b)) {
                System.out.println("пересекается с первой");
            }
        }
        char[][] map = new char[3][5];
        map[0][2] = '#';
    }
}