
package runtime;

import data.Star;
public class Program {
    public static void main(String[] args) {
        Star mtp = new Star("Thanh Tung", 1994,
                            "Nam", "Con Mua Ngang Qua");
        //new Star la goi cai pheu Star
        Star chipuC = new Star("Huyen Chi", 1993,
                                "Nu", "Chiec O");
        //mtp va chipu la object dc tao tu khuon Star
        //nen giong nhau ve method
        mtp.showInfor();
        chipuC.showInfor();
        
        //muốn lấy giá trị của năm sinh của Sơn Tùng: get
        System.out.println("Tùng Sinh Năm " + mtp.yob);
        mtp.yob = 1999; //set lại giá trị của yob;
        System.out.println("Tùng Sinh Năm " + mtp.yob);
        
        System.out.println("Tên của Tùng nè " + mtp.getName());// get
        mtp.setName("Tùng iu Điệp", 5071994); //set
        System.out.println("Tên của Tùng nè " + mtp.getName());
        
        
        //di ho boi
        Star ngocTrinh = new Star("Tran Thi Ngoc Trinh", 1989,"Nu","Eo56");
        ngocTrinh.showInfor();
        
        Star diep = new Star("Le Ho Diep", 1999,"Nam","Thich Go Code");
        diep.showInfor();
        ngocTrinh.showInfor();
        
    }
}
/*
Modifier: bổ nghĩa
1- access modifier
    + default: nghĩa là phạm vi truy cập trong cùng packages
                bên ngoài packages không thể dùng được
    + public: phạm vi truy cap lớn nhất ai cx có thể truy cập và sử dụng
    +private: riêng tư, chỉ mình nó mới thấy chính nó th
    +protected: giong public nhung chi co con ms dc xai thoy

2- non-access modifier
    +final: ap dung cho class, prop, method
        class: van tao dc object nhung kh nhan class khac lam con 
        prop: hang so
        method: van cho ke thua nhung khong Override(vuot mat| do) dc
    +static: tinh lang| dung yen| khong dich chuyen
        ap dung cho prop va method
        prop hay method ma static tuc la khong co nhan ban cho tung object
        khong thuoc so huu cua tung object
        ma chi so huu cua khuon(class), object nao cx phai dung chung
    +abstract: truu tuong
        
//----------------------------
VD:
pks runtime
    class Program
pks data
    public class Student
    private class Car
    class Bike:

Program thấy: student, không ai thấy Program
Student thấy và Bike; ai cx thấy Student
Car: thấy Student và Bike, không ai thấy Car
Bike: thấy student, Student với Car thấy Bike


vd:

class Lam{
    protected People Ba_Noi
}

class Tuan extends Lam{
    protected int money = 1000;
}

class Hung extends Tuan{
    private People Nguoi_yeu;
}
Lam la bo cua Tuan, la Ong noi cua Hung
Tuan la cha cua Hung
Quy tac bat hieu: Cha cho con het nhung gi cha co, con con
                thi khong cho cha cai j het
class: co 1 co che co the nhan 1 class khac la cha| con

//quy tac quan li gom tu
muon quan li nhieu doi tuong (object) thi ta phai dua| nhet tat
ca chung vao 1 cai mang.
nhung mang chi chs vs nhung thg co cung kieu nen !!!
ta phai dat 2 object bat ki len ban can, tim diem chung(hanh dong, thuoc tinh)
gom diem chung lai tao thanh cai khuon(class)
tu do noi rang cai khuon nay la nguon goc cua cac object tren 
cac chung bay deu dc tao ra tu mot cai khuon nay => cung loai 
va cung loai thi bo vao mang dc => quan li dc 


vd: final
final: cuoi cung
    1 class co co che:
        class co the nhan 1 class khac lam con(sinh hoc)
        class co the bo nguyne lieu vao va duc ra object(cong viec)

    neu nhu class co chu final thi sao ?
        class van tao dc object nhg kh cho class khac
        nhan minh lam cha
    final nam trong prop thi ntn
        final int yob = 1999; => thanh hang so
        properties trong class ban chat cx chi la bien ma thoy
        neu dat final o trc prop se lm cho prop do kh dc thay doi gia tri   
        => bien no thanh hang so
    final trong method:

//vd: cau chuyen ban tra sua 
    class Cha{
        protected method: nau_tra_sua(){
             duong, sua, than tre
             duong hoa hoc 
        }

    }
    
    class Con extends Cha{
        @Override: vuot mat
         protected method: nau_tra_sua(){
             sua, than tre
             duong hoa hoc, ma toe
        }
    }
cha co ham nau tra sua rat ngon, con ke thua cha, cx co ham
nau tra sua rat ngon nhung voi cach nau do kh phu hop voi thoi dai cua con
nen thg con phia do che lai cach " nau tra sua"
tuy deu la nau tra sua nhg con nau khac, cha nau khac
=> Override: vuot mat

thoi cua con nau tra sua sieu ngon, sieu chat lg nhu cha nhg d ban dc
vi nta ham re

//vd: abstract: truu tuong
abstract class Cha{
    abstract method: thanh cong()
    abstract method: an trung()
    abstract method: yeu(){

    }
}
moi 1 nguoi dinh nghia thanh cong khac nhau
1 class ma co abstract method thi chac chan la abstract class
nhung 1 abstract class thi khong nhat thiet phai co abstract method

*/


