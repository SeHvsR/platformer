public class main {
    public static void main(String[] args) {
        Box a = new Box(0, 0, 10, 10);
        Box b = new Box(5, 5, 10, 10);
        System.out.println(a.contains(3, 3));
        System.out.println(a.intersects(b));

        char[][] map = new char[3][5];
        map[0][2] = '#';
    }
}