package data;
/*
Rectangle ke thua cha de lay lai nhg j no da gui len cho ong
giup no khoi phuc lai trang thai ban dau nhu ch co ke thua 
0. tao class con
1. khai bao dac tinh rieng cua con
2. cho con nhan cha "extends Shape"
3. tao pheu
4. lm phan viec ma cha giao cho neu co
    bo sung code cho cac abs method cua cha: va' lo^?
    do lai ham cua cha neu kh phu hop
    them nhg ham rieng cua con neu co
*/

public class Rectangle extends Shape{
    protected double width;
    protected double height;
    //constructor

    public Rectangle( String owner, String color,double width, double height) {
        super(owner, color);
        this.width = width;
        this.height = height;
    }
    //super: new cha : new Shape
    //super phai la cau lenh dau tien cua cai pheu con

    @Override
    public double getPerimeter() {
        return (width + height) * 2;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public void paint() {
        String str = String.format("%15s|%10s|%10s|%5.2f|%5.2f|%5.2f|%5.2f",
        "RECTANGLE", owner, color,width,height,getPerimeter(),getArea());
        System.out.println(str);
       
    }
    
}
