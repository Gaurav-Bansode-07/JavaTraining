import java.util.ArrayList;
import java.util.List;

interface Shape {
    double calculateArea();
}

class Circle implements Shape  {
    private double radius;
    Circle(double radius){
        this.radius = radius;
    }

    @Override
    public double calculateArea(){
        return Math.PI * radius * radius;
    }
}

class Rectangle implements Shape {
    private double length;
    private double width;

    Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea(){
        return length * width;
    }

}

public class ShapePractice {
    public static void main(String[] args){
        List<Shape> shapes = new ArrayList<>();



        double radius = 5;
        double length =  10;
        double width = 4;

        Circle c = new Circle(radius);
        Rectangle r = new Rectangle(length, width);

        shapes.add(c);
        shapes.add(r);

        double totalArea = 0;

        for (Shape shape : shapes) {
            double result = shape.calculateArea();
            totalArea += result;
            System.out.printf("%s area: %.2f%n",
                    shape.getClass().getSimpleName(), result);

        }
        System.out.printf("Total area: %.2f%n", totalArea);
    }
}
