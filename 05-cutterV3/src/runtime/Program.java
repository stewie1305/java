package runtime;

import data.Disk;
import data.Rectangle;
import data.Shape;
import data.Square;

/*be Na muon quan li hinh vuong tron, chu nhat, tam giac, hinh thoi
ma muon qli dong do thi phai bo vao cung 1 mang
nhung muon vao cung 1 mang thi phai chung minh no cung 1 loai
v nen ta cung nhau chung minh

*/

public class Program {

    
    public static void main(String[] args) {
        //tao mang de luu tat ca cac hinh hoc
        Shape ds[] = new Shape[5];
        ds[0] = new Disk("Tia", "purple", 2.0);
        ds[1] = new Rectangle("Huong", "Pink", 2, 3);
        ds[2] = new Square("Anh Sau", "Green", 5);
        Disk d1 = new Disk("Anh Lan", "Blue", 7);
        ds[3] = d1;
        /*
muon tao ra 1 object thi ta can cbi j ?
    1. cai khuon (class)
    2. cai pheu (constructor)
    3. bien con tro
        
        Dog chiquaqua = new Dog(?, ? , ? );
        goi cai pheu Dog bo nguyen lieu vao de rot vao cac ngan cua khuon
        tao thanh doi tuong Dog, sau do dua cho chiquaqua dieu khien
        neu anh co class con thi object dc tao ra co giong nhu tren kh
        van giong v 
        Square sq1 = new Square(?, ?, ?)
     Tuy nhien neu minh nhin nhan vao sau ben trong vung nho cua con ta se
        thay rang 
        Vung new Con se chua vung new Cha (super)
    y nghia: 
        + giup thg con co tat ca nhg j cha co
        + ban than thg con von co the doc lap, nhg vi nhan cha nen da
         dua cho cha nhg phan chung, ke thua la cach no khoi phuc lai trang thai 
            nhu luc ch ke thua 
        +thua huong nhg j ng khac da lm tot roi 
        
        Square = new Square();
                     new Rectangle() + ham cua rieng con
        con = new cha +         code cua rieng con
                inherit         
                super               extend(vung bien di)
                ke thua
                di truyen
        object dc tao tu abstract class thi sao
        con = new cha + code rieng con + code va lo
        
        minh hieu rang
        abs class la 1 cai khuon bi thung
        muon tao object phai thong qua 1 class trung gian
        cu the la Rectangle , Square, Disk
        
        neu muon tao object tu abs class ma kh thong qua 1 class trung gian vi
        luoi, kh bt dat ten j, kh dam noi ten thi co the
        sdung ki thuat anonymous: muon gio be mang
        anonymous: la khong thong qua class, dung abstract class vua do gia tri
        vua va luon
        
        uu diem kh can class trung gian, kh can dat ten, lm thu cong, nhanh gon
        nhuoc diem: kh nhan ban dc, phai copy
        */
        Shape xxx = new Shape("Be Na", "7 color") {
            @Override
            public double getPerimeter() {
                return 50;
            }
            
            @Override
            public double getArea() {
                return 15;
            }
            
            @Override
            public void paint() {
                 String str = String.format("%15s|%10s|%10s|%5.2f|%5.2f",
        "XXX", owner, color,getPerimeter(),getArea());
        System.out.println(str);
            }
        };
        
        ds[4] = xxx;
        for (Shape item : ds) {
            item.paint();
        }
        
        //Drift: parse type: ep kieu 
        Rectangle r1 = new Rectangle("r1", "Pink", 10, 23);
        Square s1 = new Square("s1", "Tim", 5);
        r1.paint();
        s1.paint();
        //hv la hcn, trong luc tao hcn nta new hv co dc kh ? => duoc 
        Rectangle r2 = new Square("r2", "Yellow", 20);
        //r2 dc tao boi cai khuon Square => co so huu ham draw
        //nhg vi doi lot Rectangle nen soi day con tro kh du dai
        //de toi dc ham draw
        //cach su dung
        Square tmp = (Square)r2;
        tmp.drawTextTilte();
        
        
        ((Square)r2).drawTextTilte();
        r2.paint();
        //neu minh khai cha new con => object van cham dc vao cac ham con da do
        //nhg kh cham dc cac ham cua rieng con du ben trong co so huu
        //muon cham vao thi phai dung Drift: ep kieu
        
    }
    
}
