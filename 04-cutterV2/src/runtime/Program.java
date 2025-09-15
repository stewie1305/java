package runtime;
//Be Na muon quan li tiep
//muon luu hinh vuong va hinh chu nhat

import data.Circle;
import data.Disk;
import data.Rectangle;
import data.Square;

//hinh chu nhat(color, ... cac canh)

public class Program {
    public static void main(String[] args) {
        
           
        Rectangle re1 = new Rectangle("tim", 2, 5);
        Square sq1 = new Square("do", 3);
        Rectangle re2 = new Square("Vang", 2);
        //Square sq2 = new Rectangle("hong", 3, 9);
        //khai bao cha xong new con thi bth
         //khai con ma new cha thi k dc 
        Rectangle ds[] = new Rectangle[3];
        ds[0] = sq1;
        ds[1] = re1;// mang hinh vuong kh nhet hcn vo dc 
        ds[2] = re2;
        //mang hcn thi nhet dc hinh vuong
        Disk d1 = new Disk("Vang", 3);
        //new Disk: la goi cai pheu cua class Disk
        //nhan du lieu rot vao tung ngan(prop) cua Disk
        //tao ra object va dua vao con tro d1
        //in ra mh
        //for(int i = 0; i <= ds.length - 1; i++){
           // ds[i].paint();
//        }
         for (Rectangle item : ds) {
            item.paint();
            //iterable: tinh kha duyet
            //khong dung lai neu gap break
        }
    }
}
    
//}
//disk: hinh tron