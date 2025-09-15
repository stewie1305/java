package data;
//Triangle la cai khuon(class0 chuyen dung de duc ra
//cac buc tuong(object, tam giac)
//co the noi rang tat ca cac hinh tam giac deu dc tao ra tu cai khuon nay

public class Triangle {
    //props: thuoc tinh
    protected double edgeA;
    protected double edgeB;
    protected double edgeC;
   // double perimeter = edgeA + edgeB + edgeC;//sai =)) 
   //khong nen tao thuoc tinh chu vi hay dien tich
    //1. neu minh tao ra no ng dung co the set gia tri len no
    //va tat nhien co the set gia tri sai so vs 3 canh
    
    //2. cai gi co the tu tinh dc bang nhung cai trc do thi khong nen luu
    //=> tao 1 ham tinh chu vi, ai goi thi minh lay 3 canh ra tinh
    
    //cai pheu: constructor
    
     public Triangle(double edgeA, double edgeB, double edgeC) {
        this.edgeA = edgeA;
        this.edgeB = edgeB;
        this.edgeC = edgeC;
    }
     //getter
     public double getEdgeA() {
        return edgeA;
    }

    public double getEdgeB() {
        return edgeB;
    }

    public double getEdgeC() {
        return edgeC;
    }
    public double getPerimeter(){
        return edgeA + edgeB + edgeC;
    }
    public double getArea(){
        double p = getPerimeter() / 2;
        return Math.sqrt(p * (p - edgeA) * (p - edgeB) * (p - edgeC));
    }
    
    
    //show
    public void showInfor(){
    String str = String.format("Triangle     |%5.2f|%5.2f|%5.2f|%5.2f|%5.2f",
                              edgeA, edgeB,edgeC,getPerimeter(), getArea());
        System.out.println(str);
    }


    

   
}
