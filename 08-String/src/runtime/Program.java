package runtime;

import java.util.StringTokenizer;

public class Program {
    public static void main(String[] args) {
      String lastName = new String("Diep");
      String tmp = lastName;//tmp tham chieu lastName
      String firstName = "Le";//pool
              
      //String la 1 object immutable
      //immutable: la 1 object bat bien, kh the bi tac dong chinh sua
      //cac thao tac tren immutable thuong se tra ve 1 object ket qua 
      
      //lastName.concat(firstName);
      lastName = lastName.concat(firstName);
        System.out.println("lastName ne " + lastName);
        System.out.println("tmp ne " + tmp);
        
        //StringBuffer va StringBuilder
        //2 thg nay la String nhma la mutable
        //mutable object co the dc chinh sua sau khi da dc tao
        StringBuilder lastName2 = new StringBuilder("Diep");
        StringBuilder tmp2 = lastName2;
        StringBuilder firstName2 = new StringBuilder("Le");
        
        lastName2.append(firstName2); //noi
        System.out.println("lastName2 ne " + lastName2);
        System.out.println("tmp2 ne " + tmp2);
        
        //StringTokenizer: split
        String information = "SE123| Diep Dep Trai|2004|9,9";
        StringTokenizer st = new StringTokenizer(information, "|");
        System.out.println(st.countTokens());//4
        System.out.println(st.hasMoreTokens());//true
        
        while(st.hasMoreTokens()){
            System.out.println(st.nextToken());
        }
        System.out.println(st.countTokens());//0
        System.out.println(st.hasMoreTokens());//false
        System.out.println(information);
        
        
        //playWithStringMethod();
        //playStringComparision();
    }
    public static void playWithStringMethod(){
        //khi em dung String em phai luon nho rang String la object immutable
        //moi thao tac deu kh anh huong
      //cac method thuong co xu huong tra ra object ket qua, nen luc xai method
        //phai de i xem no tra ve cai j
        String str1 = "Diep";
        String str2 = " dep trai";
        //str1.concat(str2);//vo nghia 
        str1 = str1.concat(str2).concat("qua").toUpperCase();
        System.out.println("str1 ne " + str1);//Diep dep trai
        
        //
        str1 = "diep dep trai";
        str2 = "dep";
        //tim chuoi trong chuoi
        System.out.println(str1.indexOf(str2));//5
        
        //tim ki tu tu vi tri cho san
        System.out.println(str1.charAt());//t
        //ktra xem co ton tai hay kh
        System.out.println(str1.contains(str2));//true
        
        //
       
        
        
    }
    
    public static void playStringComparision(){
        String s0 = new String("BE HUA HOC HANH CHAM NGOAN");
        String s1 = "BE HUA HOC HANH CHAM NGOAN";//pool
        String s2 = "BE HUA HOC HANH CHAM NGOAN";//pool
        String s3 = "bé hứa học hành chăm ngoan";//pool
        String s4 = new String("BÉ HỨA HỌC HÀNH CHĂM NGOAN");
        String s5 = new String("BÉ HỨA HỌC HÀNH CHĂM NGOAN");
        System.out.println(s0 == s1);//false
        System.out.println(s1 == s2);//true
        System.out.println(s2 == s3);//false
        System.out.println(s3 == s4);//false
        System.out.println(s4 == s5);//false
        //vay chuoi ma so sanh bang dau "==" la so dia chi
        //muon so gia tri thi
        System.out.println(s0.equals(s1));//true
        System.out.println(s3.equalsIgnoreCase(s4));//true
        System.out.println(s1.compareTo(s2));//0; 
    }
    
    //ham xoa 1 ki tu o cuoi
//    public String getSource() {
//    if (source == null || source.isEmpty()) {
//        return "";
//    }
//    return source.substring(0, source.length() - 1);
//}
}
