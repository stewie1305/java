
package data;


public class Circle {
    private String color;
    private double radius;

    public Circle(String color, double radius) {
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
    public double getCircumference(){
        return radius * 2 * 3.14;
    }
    public double getArea(){
        return 3.14* radius * radius;
    }
    //method
    public void paint(){
        String str = String.format("Circle |%10s|%5.2f|%5.2f|%5.2f",
                        getColor(),getRadius(), getCircumference(), getArea());
            System.out.println(str);
}
}
