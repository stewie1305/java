
package runtime;

import data.Herbivore;
import data.Horse;
import data.Hunter;
import data.Monkey;
import java.util.ArrayList;

/*
minh co 1 nv la pho cap kien thuc cho muon loai
ma danh trong tam vao vung hoang da,
ngay dau tien a di day thi gap dc cac con vat ra la de thuong 
ngua, khi (Herbivore)

*/
public class Program {

    public static void main(String[] args) {
        //tao khi va ngua
        Monkey m1 = new Monkey("Rafiki", 1998, 210);
        Monkey m2 = new Monkey("Abu", 1994, 30);
        Horse h1 = new Horse("Rarity", 2015, 9,"none");
        Herbivore h2 = new Horse("Roach", 2019, 170, "Grey");
        //bo vao mang de luu
        //mang cui
        //tao ra mang nguyen thuy co size la 4
        //Herbivore stuList [] = {m1, m2, h1, h2};
        
        //mang ArrayList
        ArrayList<Herbivore> stuList = new ArrayList<>();
        stuList.add(m1);
        stuList.add(m2);
        stuList.add(h1);
        stuList.add(h2);
        //in ra ds htap
        for (Herbivore item : stuList) {
            item.showLearningOutcomes();
        }
        
        // ban rieng ve Herbivore
        //trong 1 ngay troi lanh vo cung
        //tuyet roi trang xoa, thi mng dg hc trong 1 cai lanh co ro
        //thi co 1 b thu nho be, cham chap di vao
        //vi troi lanh co ro, nen b mac kin mit, thay b cham chap
        //nen minh tin rang b hien, b nay chi an la cay ma th
        //dich thi b la 1 dvat an co
        //nhg kh bt ro b thuc te la cai con j 
        
        //dung anonymous de mo ta con vat cham chap nay
        Herbivore xxx = new Herbivore("Con cham chap", 2024, 4) {
            @Override
            //b cham chap kh ai chs chung nen chi hc th
            //hc rat tap trung => gioi
            public double study() {
              return 80;
            }
            
            @Override
            public void showLearningOutcomes() {
                String str = String.format("%10s|%-20s|%4d|%6.2f|%6.2f",
               "xxx", name, yob, weight, study());
        System.out.println(str);
            }
        };//dung quen dau ";" o day nha 
        stuList.add(xxx); //XXX la con vat an co nen van nhet vao stuList dc 
        //lp hc co them 1 b ms
        //lp tro nen soi dong
        //lap tuc co 1 ng den hc
        //do la bac tho san, den vi ham hc, den tham gia lp hc cua minh 
        //v thi ta phai luu tru bac tho san
        
        Hunter hun1 = new Hunter("Tho san vuon", 1999, 0, "No");
        Hunter hun2 = new Hunter("Mat dieu hau", 1999, 0, "Cung");
        hun1.showLearningOutcomes();
        hun2.showLearningOutcomes();
        
            
    }
    
}
//minh kh the nao tim ra diem chung cua ng va dvat an co
//ngoai vc bac tho san, khi, ngua ham hc, thich hc thi kh con diem chung nao ca
//nhg minh muon qli thi nghia la muon gom chung ve chung 1 nha, phai giong nhau
//ve mat sinh hc, neu nhu kh the chung vs nhau ve mat sinh hc thi phai cung
//dam me

//on li thuyet
/*
ke thua 
wrapping
unboxing, autoUnboxing
vung nho: stack, heap
*/