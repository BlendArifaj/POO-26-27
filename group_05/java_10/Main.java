package group_05.java_10;

/*

Shape -> Circle, Rectangle, Line, Polyline, Polygon, ...

 */
public class Main {
    public static void main(String[] args){
        Circle circle = new Circle(10.5, "Blue");
        Shape shape = new Circle(10.2, "Black");
        calculatePrice(circle);

        shape = new Rectangle(5, 8, "Green");
        calculatePrice(shape);

        shape = new Line(0,0, 10, 10, "Black");
        calculatePrice(shape);
    }

    public static double calculatePrice(Shape shape){
        return 2 * shape.area();
    }

    public static double calculateInt(Interface1 obj){
        obj.method1();
        obj.method3();

        return 1;
    }
}

abstract class Shape{
    private String color;

    public Shape(String color){
        this.color = color;
    }

    abstract public double area();
    abstract public double length();

    public void setColor(String color){
        this.color = color;
    }
    public String getColor(){
        return this.color;
    }
}

class Circle extends Shape{
    private double radius;
    public Circle(double radius, String color){
        super(color);
        this.radius = radius;
    }

    @Override
    public double area(){
        return Math.PI * Math.pow(this.radius, 2);
    }

    @Override
    public double length(){
        return 2 * Math.PI * this.radius;
    }
}

class Line extends Shape{
//    private int x0, y0, x1, y1;
    private int x0;
    private int y0;
    private int x1;
    private int y1;
    public Line(int x0, int y0, int x1, int y1, String color){
        super(color);
        this.x0 = x0;
        this.y0 = y0;
        this.x1 = x1;
        this.y1 = y1;
    }
    public double area(){
        return 0.0;
    }
    public double length(){
        return Math.sqrt(
                Math.pow(x1 - x0, 2) + Math.pow(y1 - y0, 2)
        );
    }
}

class Rectangle extends Shape{
    private double width;
    private double height;
    public Rectangle(double width, double height, String color){
        super(color);
        this.width = width;
        this.height = height;
    }
    public double area(){
        return this.height * this.width;
    }
    public double length(){
        return 2 * (this.height + this.width);
    }
}


interface Interface1{
    int VAR_NUM = 5;
    void method1();
    private void method2(){

    }
    default void method3(){
        method2();
    }
}

class ClassA implements Interface1{
    public void method1(){
        this.method3();
    }
}
abstract class ClassB implements Interface1{

}


interface Drivable{
    void speed();
}






