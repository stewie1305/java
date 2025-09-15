package data;
//RightTriangle: la cai khuon chuyen dung de duc ra hinh tam giac vuong
//t phat hien ra la 2 khua nay giong nhau, co the chung co mqh huyet thong


//khong bt ai la cha, ai la con
// cha con la mqh "is a" 
//Triangle is a RightTriangle(sai)
//RightTriangle is a Triangle(dung)
// con                  cha
//xac dinh cha con thong qua is - a
//Tai sao phai nhan cha con: ban chat thg RightTriangle kh nhan cha co bth kh
//bth nhma code met =)) 
//1. nhg j cha lm tot roi thi minh lay xai, kh viet lai
//extends: mo rong
public class RightTriangle extends Triangle{
    //neu ra cac prop ma cha kh co
    //kh co j khac so vs cha
    
    //constructor
    public RightTriangle(double edgeA, double edgeB) {
        super(edgeA, edgeB, Math.sqrt(edgeA*edgeA + edgeB*edgeB));
    }
    //super: be tren: new Triangle
    //khoi getter va showInfo vi da ke thua thg cha r
    //tui do lai ham cua bo tui de hop voi tui
    @Override
    public void showInfor(){
    String str = String.format("RightTriangle|%5.2f|%5.2f|%5.2f|%5.2f|%5.2f",
                              edgeA, edgeB,edgeC,getPerimeter(), getArea());
        System.out.println(str);
    }
    
    //ta co 2 class cha va con
    //class con ke thua class cha
    //con se ke thua het tat ca nhg j cha co
    //class con >  class Cha 
    //trong constructor cua con, thi no goi constructor cua cha
    //bang tu khoa super
    // = > tuc la muon tao con thi phai tao cha trc 
    //          trong con co cha
    // con lon hon cha 
    //Override: la hien tuong chi xuat hien trong mqh cha con (is a)
    //khi ma thg con muon do lai method cua thg cha
    // no tao ra 1 method co ten giong vs method cua cha
    // giong | khac parameter va body 
    
    //Overload: hien tuong dien ra kh can mqh
    //dien ra khi ma method nay trung ten method kia va khac parameter
}
  
    
    

   

