
package data;


public class Rectangle {
      protected String color;
        protected double width;
        protected double height;
    //constructor

    public Rectangle(String color, double width, double height) {
        this.color = color;
        this.width = width;
        this.height = height;
    }
    //getter
    public double getHeight() {
        return height;
    }
     public String getColor(){
            return color;
        }

    public double getWidth() {
        return width;
    }


    public double getPerimeter() {
        return (width + height) * 2;
    }
        public double getArea(){
            return width * height;
        }
        
        //method
        public void paint(){
        String str = String.format("Rectangle |%10s|%5.2f|%5.2f|%5.2f|%5.2f",
                                color,width, height, getPerimeter(), getArea());
            System.out.println(str);
        }
        
}
