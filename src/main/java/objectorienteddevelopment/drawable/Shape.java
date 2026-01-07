package objectorienteddevelopment.drawable;

import java.awt.*;

abstract public class Shape implements Drawable {
    double x;
    double y;
    private String color;

    Shape(double x, double y, String color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    Shape(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    abstract public String toString();

    abstract double getDistanceAround();

    abstract double getArea();

    public double getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

}

class Circle extends Shape {
    double radius;

    Circle(double x, double y, String color, double radius){
        super(x, y, color);
        this.radius = radius;
    }

    @Override
    public double getDistanceAround() {
        return 2 * Math.PI * getRadius();
    }

    @Override
    public double getArea() {
        return Math.PI * Math.pow(getRadius(), 2);
    }

    @Override
    public String toString() {
        return "Type: Circle\n Area: " + getArea() + "\n Circumference:" + getDistanceAround();
    }

    @Override
    public void draw(Graphics object) {
        object.drawOval((int)getX(), (int)getY(), (int)getRadius(), (int)getRadius());
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}


class Rectangle extends Shape {
    double width;
    double height;

    Rectangle(double x, double y, String color, double width, double height) {
        super(x, y, color);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getDistanceAround() {
        return ((getWidth()*2) + (getHeight()*2));
    }

    @Override
    public double getArea() {
        return getHeight() * getWidth();
    }

    @Override
    public String toString() {
        return "Type: Rectangle\n Area: " + getArea() + "\n Perimeter:" + getDistanceAround();
    }

    @Override
    public void draw(Graphics object) {
        object.drawRect((int)getX(), (int)getY(), (int)getWidth(), (int)getHeight());
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}

//class ShapeTester {
//    public static void main(String[] args) {
//        Rectangle rect = new Rectangle(10,20, "green", 10, 20);
//        System.out.println(rect.getArea());
//        System.out.println(rect.getDistanceAround());
//
//        Circle circ = new Circle(30, 100, "red", 5);
//        System.out.println(circ.getArea());
//        System.out.println(circ.getDistanceAround());
//    }
//}