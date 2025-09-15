package data;
/*
shape la cha cua moi loai hinh hoc
ban chat cac hinh tron vuong cn... co the ton tai doc lap ma kh can nhan cha con
nhg nhu v thi chung kh ve cung 1 nha dc (mang) => kh qli dc
vay nen chung ms  tim(tao) ra 1 thg cha de chung minh
minh co cung 1 chung loai va ve chung 1 mang
nho rang cha se cho con tat ca nhg j cha cnen cha chi luu nhg diem chung cua cac 
con
neu cha luu 1 dac tinh rieng cua 1 con (radius)
thi cac thg con clai deu so huu radius => vo ly
*/

public abstract class Shape {
    //luu dac tinh chung cua cac con
    protected String owner;
    protected String color;
    //constructor

    public Shape(String owner, String color) {
        this.owner = owner;
        this.color = color;
    }
    //getter

    public String getOwner() {
        return owner;
    }

    public String getColor() {
        return color;
    }
    public abstract double getPerimeter();
    public abstract double getArea();
    public abstract void paint();
           
}
/*
tai sao kh viet cong thuc cho chu vi?
vi kh co cong thuc chung nao cho tat ca cac hinh
neu bo 1 cong thuc vao thi cac hinh phai dung chung, kh phai hinh
nao cx dung
tai sao Shape la abs class vay?
vi no ch abs method
abs method la gi v?
    la 1 method kh dc dinh nghia (k co body), giong nhu 1 lo thung
ma class la 1 cai khuon, 1 class ma chua abs method thi
nghia la no la cai khuon bi thung
abstract class ban than la 1 cai khuon bi thung => kh duc dc object

vay abstract class can lam gi?
se tim 1 class con cua no va nho thg con va cho minh nhg lo thung do
neu va dc thi thg con se co the duc object
con neu kh va dc hoac va kh du thi thg con se tro thanh abs class va cho 1
thg class chau lm tiep

abs class Shape
    abs double getPerimeter();
    abs double getArea();
    abs void paint();
class Rectangle extends Shape(){
    double getPerimeter() (r + d) * 2; => va lo

}


@Override: xuat hien trong mqh cha con khi con dg co do lai cthuc cua cha

*/
