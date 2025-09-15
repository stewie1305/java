
package data;

//Rectangle is a Square
//Square is a rectangle 
// con          cha
public class Square extends Rectangle{
    //liet ke cac diem rieng cua con
    //kh cai j rieng het
     public Square(String color, double edge){
            super(color, edge, edge);
        }

    //super : new cha: new Rectangle
    //do lai
    @Override
    public void paint() {
        String str = String.format("Square    |%10s|%5.2f|%5.2f|%5.2f|%5.2f",
                color,width, height, getPerimeter(), getArea());
        System.out.println(str);
    }
}
