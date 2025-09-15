package runtime;

import java.util.Scanner;


public class Program {


    public static void main(String[] args) {
       //I.Regex la gi
       //Regex| Regular expression| pattern| biểu thức chính quy
       //Mẫu chuẩn cho String
       //cách dùng
       
       //SE112344
       //SB233231
       //SC224134
       String str = "SE1234567";
       String regex1 = "^[Ss][Ee]\\d{7}";
        System.out.println(str.matches(regex1));
        //hoc viet
        //1. ki tu co dinh
        checkString("name", "name"); //True
        checkString("nAme", "name"); //False
        //2. khong pbiet hoa- thuong
        checkString("nAme", "(?i)name");//ignoreCase: kh qtam chu hoa
        //va chu thuong => True
        //Metcharacter symbol: dai dien 1 ki tu tuong trung
        //
        //3.1 ky tu bat ki "."// nat ki ki tu nao tru dau xuong hang
        checkString("m0y","m.y");//True
        //True: may,mey, m9y, m y
        //False: maay
        
        //4.lap lai ki tu do tu 0 den nhieu lan: "*"
        checkString("mmmmmmmy", "m*y");//True
        //my mmmy y true
        //m mymy false
        checkString("mererererery","m(er)*y");
        //mery|merererery|true
        //mey|mry: false
        checkString("masdas231 #@$%y", "m.*y");
        //giua m va y co j cx dc tru enter
        
        //5. dc quyen tiep nhan hoac khong: "?"
        checkString("may", "mar?y");
        //may|mary: true
        //marry| my false
        
        //II: regex character set(tap gia tri)
        //1. phan tu bat ki trong set [...]
        checkString("may", "m[aer]y");
        //may|mey|mry| true
        //m9y|muy|mby| false
        checkString("may", "m[^aer]y");
        //may|mey|mry| false
        //m9y|muy|mby| true
       
        
        //2. khop cac chu cai trong day
        //[a-z]: 1 chu thuong
        //[A-Z]: 1 chu in hoa
        //[a-zA-Z]: 1 ky tu tu a- z hoac A - Z
         checkString("may", "m[a-z]y");//lay chu tu a - z
        //may|mey|mry| true
        //m9y|m1y|m2y| false
        
        //3.khop so
        //[0-9]: 1 ky tu tu 0 - 9
        
        //4.gioi han ki tu : {start, end}
        //{3}: bat buoc lap lai 3 lan
        //{2,}: bat buoc lap lai 2 lan tro len
        ////{2,4}: bat buoc lap lai 2 - 4 lan
        //* => {0,}
        //? => {0,1}
        //+ => {1,}
        
        //5. gom nhom ()
        //6. hoac| ket hop ()
        //"toi(co|ko|bla) ngu"
        //toi co ngu: true
        //toi ko ngu: true
        //toi bla ngu: true
        
        //III- shorthand: viet tat
        //1. \w: [a-zA-z0-9]    \W[^a-zA-Z0-9]
        //2. \d: [0-9]          \D[^0-9]
        //3. \s: dau cach       \S ko chap nhan dau space
        //I--------------TryCatch---------------
        //error compilation: loi trong qua trinh bien dich
        //error runtime: loi phat sinh trong qua trinh chay code
        
        //scanner: nguoi chuyen dam nhiem cac vde gan, nhap gia tri
        Scanner sc = new Scanner(System.in);
        //anh nay se dam nhan gia tri tu he thong(tay) truyen vo
        int age = 0;
        boolean demo = true;
        try{
        System.out.println("Nhap tuoi di: ");
            age = sc.nextInt();
            if(age < 10 || age > 30){
                throw new Exception(); //tu nem ra loi, tu chup
            }
        }catch(Exception e){// e: luu loi vao
            System.out.println("May phai nhap so nguyen chu !!!");
        }finally{//sau khi het tat ca thi lm j do, du co loi hay kh loi van chay 
         System.out.println("ahihi1");    
        } 
        System.out.println("ahihi");
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
    //method giúp mình ktra regex
    public static void checkString(String str, String regex){
        System.out.println(str.matches(regex));
    }
    
}
