package group_01.java_10;

public class Main {
    public static void main(String[] args){
        Shape shape = new Circle("Black", 5.5f);
        shape.printDetails();

        shape = new Rectangle("Blue", 10.0f, 7.5f);
        shape.printDetails();

        shape = new Line("Green", 5, 5, 0, 0);
        shape.printDetails();

        BMW car = new BMW();

        Car car1 = new BMW();
        UserDriving ud = new BMW();
        ud.userPressBreak();
    }
}

/*
Shapes -> Rectangle, Triangle, Circle, Polygon, Polyline, Line
 */

abstract class Shape{
    private String color;

    public Shape(String color){
        this.color = color;
    }
    abstract public float area();
    abstract public float length();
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
    private float x;
    private float y;

    public Rectangle(String color, float x, float y){
        super(color);
        this.x = x;
        this.y = y;
    }
    @Override
    public float area(){
        return x*y;
    }
    @Override
    public float length(){
        return 2 * (x + y);
    }
}

class Line extends Shape{
    private int x0;
    private int y0;
    private int x1;
    private int y1;

    public Line(String color, int x0, int y0, int x1, int y1){
        super(color);
        this.x0 = x0;
        this.y0 = y0;
        this.x1 = x1;
        this.y1 = y1;
    }
    @Override
    public float area(){
        return 0.0f;
    }
    @Override
    public float length(){
        return (float) Math.sqrt(
                (Math.pow(x1-x0, 2) + Math.pow(y1-y0, 2))
        );
    }
}

class Circle extends Shape{
    private float radius;

    public Circle(String color, float radius){
        super(color);
        this.radius = radius;
    }

    @Override
    public float area(){
        return (float) Math.PI * radius * radius;
    }

    @Override
    public float length(){
        return 2 * (float) Math.PI * radius;
    }
}

interface Interface1{
    int VAR_NUM = 20;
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


interface Car{
    void pressBreak();
}

interface UserDriving extends Car{
    default void userPressBreak(){
        System.out.println("User is about to press break...");
        pressBreak();
    }
}

class BMW implements Car, UserDriving{
    public void pressBreak(){
        System.out.println("BMW is stopping ....");
    }
}


