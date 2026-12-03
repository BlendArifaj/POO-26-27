package group_02.java_10;

public class Main {
    public static void main(String[] args){
        Circle circle = new Circle(10, "Black");
        circle.printDetails();

        Shape shape = new Circle(10, "Black");

        System.out.println("Area: " + shape.area());
        System.out.println("Length: " + shape.length());
        shape.printDetails();

        shape = new Rectangle(5, 12, "Blue");
        shape.printDetails();

        shape = new Line(0, 0, 10, 10, "Green");
        shape.printDetails();

    }
}
/*
Shape -> Rectangle, Circle, Line, Polygon, ...
 */
abstract class Shape{
    private String color;

    public Shape(String color){
        this.color = color;
    }

    abstract double area();
    abstract double length();
    public void printDetails(){
        System.out.println("Color: " + this.color);
        System.out.println("Area: " + this.area());
        System.out.println("Length: " + this.length());
    }
    public void setColor(String color){
        this.color = color;
    }
    public String getColor(){
        return this.color;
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
        return this.width * this.height;
    }
    public double length(){
        return 2 * (this.width + this.height);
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
        return 0;
    }
    public double length(){
        return Math.sqrt(
                Math.pow(x1-x0, 2) + Math.pow(y1-y0, 2)
        );
    }
}
class Circle extends Shape{
    private double radius;
    public Circle(double radius, String color){
        super(color);
        this.radius = radius;
    }
    public double area(){
        return Math.PI * Math.pow(this.radius, 2);
    }
    public double length(){
        return 2 * Math.PI * this.radius;
    }
}

interface Interface1{
    int VAR_NUM = 10;
    void method1();

    private void method2(){

    }
    default void method3(){
       method2();
       method1();
    }
    static void method4(){

    }
}

abstract class ClassB implements Interface1{

}

class ClassA implements Interface1{

    public void method1(){

    }
}











