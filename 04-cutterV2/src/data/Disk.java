
package data;
//Disk la cai khuon chuyen duc hinh tron

public class Disk {
    private String color;
    private double radius;
    public final static double PI = 3.14;
    
    //constructor

    public Disk(String color, double radius) {
        this.color = color;
        this.radius = radius;
    }
    //getter

    public String getColor() {
        return color;
    }

    public double getRadius() {
        return radius;
    }
    public double getPerimeter(){
        return 2*radius*PI;
    }
    public double getArea(){
        return PI* Math.pow(radius,2);
    }
    //paint
     public void paint(){
        String str = String.format("disk      |%10s|%5.2f|%5.2f|%5.2f",
                                color,radius, getPerimeter(), getArea());
            System.out.println(str);
        }
}
