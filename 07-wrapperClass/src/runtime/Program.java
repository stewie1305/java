
package runtime;


public class Program {

   
    public static void main(String[] args) {
        int a = 10;// primitive datatypes, 4 byte
        //32 bit so nguyen
        //a co dung lg rat nho, primitive dc xem la 
        //unit nho nhat, a kh the tach nho hon dc nx 
        //a. cham cai j ?
        
        //WrapperClass
        Integer b = new Integer(10);
        //new Integer(10) goi cai pheu cua cai khuon Integer
        //va bo 10 vao ngan cua khuon, duc ra dc 1 object
        //sau do b la 1 con tro (stack) se tro vao object do 
        //Object dc tao tu Integer nay co j ben trong
        //xet ve mat kich thuoc thi a < b rat nhieu
        //ban chat cau lenh: goi 1 con so nguyen = 10 vao 1 object => boxing
        //boxing xay ra khi Wrapper = primitive
        //gan primitive vao Wrapper class
        
        System.out.println("a ne " + a);// 10
        System.out.println("b ne" + b);//doan: dia chi | thuc te: 10
        System.out.println("b ne" + b.toString());
        //auto unboxing: tu mo hop lay gia tri
        //b khong = 10, b la dia chi
        //minh in ra 10 vi sout mac dinh se goi toString()
        //toString() se in ra cac gia tri cua prop trong object
        //ma b chi co 1 gtri duy nhat la 10
        int c = b;
        
        //primitive = wrapperClass;
        //dung thi phai la c dc gan dia chi ma b dang luu
        //nhg vi auto unboxing nen b dang mo object lay core = 10
        //dua cho c
        //c. cai qq =)) 
        
        //shorthand
        //Integer d = new Integer(2000);
        //hoac
        Integer d = 2000;//wrapper = primitive boxing
        //goi so 2000 vao 1 object
        System.out.println("d ne" + d);//auto unboxing
        System.out.println("Sum ne" + (a + d));//2010
        d = 2000;//wrapper
        b = 2000;//wrapper
        c = 2000;//primitive
        if(d == b){
            System.out.println("Bang nhau"); 
        }else{
            System.out.println("kh bang nhau");
        }
        //so primitive va primitive thi "=="
        //so primitive va wrapper thi "==" vi auto boxing
        //so wrapper va wrapper thi kh co auto unboxing => so dia chi => kh bang
        //giai phap: .equal(b)      .compareTo(b)
        
        
        
        
        
        
        
        
        
        
    }
    
    
}
