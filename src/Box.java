public class Box {
    private int width;
    private int height;
    private int x;
    private int y;

    public boolean contains(int px, int py){
        return (px >= this.x && px < this.x + this.width &&
                py >= this.y && py < this.y + this.height);
    }

    public Box(int px, int py, int pwidth, int pheight){
        this.x = px;
        this.y = py;
        this.width = pwidth;
        this.height = pheight;
    }
    public boolean intersects(Box other){
        return (this.x < other.x + other.width && this.x + this.width > other.x &&
                this.y < other.y + other.height && this.y + this.height > other.y);
    }

    public void printMap() {
        char[][] map = new char[3][5];
        map[0][2] = '#';
        
        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++){
                System.out.print(map[row][col]);
            }
            System.out.println();       
        }
    }

}
