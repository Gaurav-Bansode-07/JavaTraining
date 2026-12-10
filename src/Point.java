public class Point {

    public static void main(String[] args){
        Point p = new Point(10, 20);

        System.out.println(p);

        movePoint(p);

        p.display();
    };

    int x;
    int y;

    Point(int x , int y){
           this.x = x;
           this.y = y;
    }

    public void move(int dx, int dy){
        x += dx;
        y += dy;
    }

    public void display(){
        System.out.println(x);
        System.out.println(y);
    }

    public static void movePoint(Point p) {
        p.move(2,2);

    }
}
