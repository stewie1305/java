/*
2 object co the so sanh = nhg cach nao
==: so sanh dia chi
- ta co .equalTo(): boolean va .compareTo(): int 
chi van hanh vs Wrapper class va String 
- neu muon so sanh 2 sinh vien thi .equalTo() va .compareTo() se kh dap ung
- ban chat cua so sanh object la vi 1 doi tuong dc mo ta rat nhieu props
phuc tap nen kh the nhin qua loa r noi ai hon ai dc, minh phai quy tu object
phuc tap ve thanh so sanh String hoac primitive 
- sort: sap xep
comparable: tinh do ki va comparator: anh trong tai
*/
package runtime;

import data.StudentV1;
import data.StudentV2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Program {

    public static void main(String[] args) {
       //sortV1();//call
       sortV2();//call
       
    }
    
    
    public static void sortV1(){//build
        //tao ra ds sinh vien
        ArrayList<StudentV1> stuList = new ArrayList<>();
        stuList.add(new StudentV1("SE001", "Le", "An", 6));
        stuList.add(new StudentV1("SE005", "Nguyen", "Binh", 9.2));
        stuList.add(new StudentV1("SE002", "Ly", "Cuong", 8.5));
        stuList.add(new StudentV1("SE004", "Tran", "Dung", 7));
        stuList.add(new StudentV1("SE003", "Vo", "Em", 9.9));
        /*
        stuList luc nay la 1 cai mang chua rat nhieu StudentV1 la nhung dua
        sinh vien kh co tinh canh tranh do ki tuc la bon chung kh co xu huong 
        muon so sanh lan nhau, vay nen se kh the tu sap xep dc 
        
        luc nay can 1 anh trong tai(Comparator) dung ra giup minh so sanh 2
        sv bat ki
        
        Vay Comparator la gi?
            + ve mat hieu: Comparator la 1 anh trong tai dung o giua 2 object
                anh se dua vao yeu to nao do(do dai, mau da) de dua ra qdinh 
                ai lon hon ai
            + ve mat li thuyet: Comparator la 1 interface co 1 method duy nhat
              la compare(): minh phai implement 1 tieu chi ma minh muon so sanh
              vo day, neu thoa dk thi return 1 (lon) con kh thi return -1 (be)
        
        sau khi tao ra anh trong tai thi co the bo vao ds de anh so sanh
        va dan den sap xep 
        Thong qua Collection.sort()
        
        */
        //tao ra anh trong tai
        Comparator ordById = new Comparator<StudentV1>() {
            @Override
            public int compare(StudentV1 t1, StudentV1 t2) {
               if(t1.getId().compareTo(t2.getId()) > 0){
                   return 1; // t1 lon hon t2 
               }
               return -1;//t1 be hon
            }
        };
        //sau khi co anh trong tai r thi bo anh vao ds sinh vien de anh so sanh
        //cho minh tu do dan toi sap xep
        
        //Collections la class chua rat nhieu method phuc vu cho nhg doi tuong
        //thuoc Collection. Collection la tap hop cac loai mang dac biet
        //trong do co ArrayList
        Collections.sort(stuList, ordById);
        /*Collections.sort(stuList, new Comparator<StudentV1>() {
            @Override
            public int compare(StudentV1 t1, StudentV1 t2) {
               if(t1.getId().compareTo(t2.getId()) > 0){
                   return 1; // t1 lon hon t2 
               }
               return -1;//t1 be hon
            }
        */
        //in ra
        for (StudentV1 item : stuList) {
            item.showInfor();
        }
        
                
        
    }

    public static void sortV2(){
        ArrayList<StudentV2> stuList = new ArrayList<>();
        stuList.add(new StudentV2("SE001", "Le", "An", 6));
        stuList.add(new StudentV2("SE005", "Nguyen", "Binh", 9.2));
        stuList.add(new StudentV2("SE002", "Ly", "Cuong", 8.5));
        stuList.add(new StudentV2("SE004", "Tran", "Dung", 7));
        stuList.add(new StudentV2("SE003", "Vo", "Em", 9.9));
        //stuList bay h toan StudentV2 
        //toan nhg thg co tinh do ki ganh dua nen chung kh can anh trong tai nx
        //chung tu so sanh lan nhau
        Collections.sort(stuList);
    }

}
