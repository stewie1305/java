
package runtime;


public class Program {
    public static void main(String[] args) {
        // comment: ghi chu
        //datatype
        //trong java co 2 dang datatype
        //1. primitive datatype: kieu du lieu nguyen thuy
        // 1 vung nho nho dc su dung de luu tru 1 gia tri
        // va vi no qua nho nen kh the tadch nho hon duoc nua
        //1 - byte          1 byte(8 bit)   so nguyen rat rat nho
        //luu dc 7 so 1, 1 so de lam +-
        // 2 - short        2 byte(16 bit)  so nguyen rat nho
        //3 - int           4 byte(32 bit)  so nguyen nho
        //4 - long          8 byte(64 bit)  so nguyen lon
        // 5 - float        4 byte(32 bit)  so thuc nho
        //6 - double        8 byte(64 bit)  so thuc lon
        //7 - char          2 byte(16 bit)  ky tu
        //8 - boolean       1 bit           true false
        
        //gia tri mac dinh trong java kh phai rac 
        //Default value cua cac bien la 0
        //char la 0 '\0' null
        //boolean 0 la false
        byte numByte = 127;
        int numInt = 259;
        float numFloat = 123.3F;
        float numF; //? 0 hoac la 0.0F
        //java uu tien hieu so thuc la double 
        double numDouble = 123.4F;
        //numInt = numByte;
        //numByte = numInt; bug do vi numByte < numInt; bien dang du lieu
        // khong dc nhet cai j do qua to vao cai j do qua nho
        
        
        //2. Object datatype | reference datatype
        //la kieu du lieu do ng dung dung cac primitive datatype 
        // de dinh nghia
        //Student(name-char-string,yob-int,gpa-float)
        
        long money = 10_000_000_000L;
        //trong java mac dinh hieu so nguyen la int
        int num1 = 0xFA; //prefix: tien to // 250;
        //0x : hex
        num1 = 076;//0:prefix cua octal // 62
        System.out.printf("number 1 ne = %d\n", num1);
        System.out.println("number 1 ne" + num1);//line new
        
        //Operator: toan tu
        //trong java co it nhat 10 loai toan tu
        //1. athrimetic: toan tu toan hang
        // + - * / % ++ -- -= += *= /= %=
        int a = 10;
        int b = a++ + ++a - --a - a--;
        System.out.println(b);
        //2. comparision: toan tu so sanh
        // > < >= <= == !=
        //3. logical: toan tu logic
        //And(&&) Or(||)
        //  & va  |
        //&& tim false, gap false ket luan false roi ngung luon
        // || tim true gap true ket luan true roi ngung luon
        //4. toan tu 3 ngoi
        
        //5. toan tu 1 ngoi: unary
        
        //6. comma: dau phay
        //7.shift bit: toan tu dich bit
        //<< >>
        int num2 = 8;
        num2 = num2 << 2;
        System.out.println(num2);
        //n >> x: n / (2^x)
        // n << x: n * (2^x)
        
 // 0 0 0 0 1 0 0 0 
 //<< day vo trong 2 thi them 2 so 0 o cuoi 1000 << 2 => 100000
 //>> day ra ngoai 2 thi bo 2 so o o cuoi 1000 => 10
 
        //8. bit wise: (| & ^ ~)
        //|: tim 1
        //& tim 0 neu la 0 thi ket luan 0
        //^: giong la 0, lech la 1
        //~: not, phu dinh (lat nguoc lai)
        // 1 1 0 1 0 0
        
        // 1 0 1 1 0 1
    }
}
