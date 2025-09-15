
package util;

import java.util.Scanner;

/*
Inputter la 1 cai khuon, nhg kh dung de duc object ma chua cac ham
dung de ho tro nhap
nhg java thi kh co function => minh phai dung static method
*/
public class Inputter {
    //props
    public static Scanner sc = new Scanner(System.in);
    
    //method nhap so nguyen
    public static int getAnInteger(String inpMsg, String errMsg){
        System.out.println(inpMsg); //hthi dong moi nhap
        while(true){
            try{
                int number = Integer.parseInt(sc.nextLine());
                return number; //nem so vua nhap ra ben ngoai su dung
            }catch(Exception e){
                System.out.println(errMsg);//chui neu nhap sai
            }
        }
    }
    
    //method nhap so nguyen trong khoang
    public static int getAnInteger(String inpMsg, String errMsg,
            int lowerBound, int upperBound){
        if(lowerBound > upperBound){
            int tmp = lowerBound;
            lowerBound = upperBound;
            upperBound = tmp;
        }
        System.out.println(inpMsg); //hthi dong moi nhap
        while(true){
            try{
                int number = Integer.parseInt(sc.nextLine());
                if(number < lowerBound || number > upperBound){
                    throw new Exception();
                }
                return number; //nem so vua nhap ra ben ngoai su dung
            }catch(Exception e){
                System.out.println(errMsg);//chui neu nhap sai
            }
        }
    }
    //method nhap so thuc
    public static double getADouble(String inpMsg, String errMsg){
        System.out.println(inpMsg); //hthi dong moi nhap
        while(true){
            try{
                double number = Double.parseDouble(sc.nextLine());
                return number; //nem so vua nhap ra ben ngoai su dung
            }catch(Exception e){
                System.out.println(errMsg);//chui neu nhap sai
            }
        }
    }
    
    //method nhap so thuc trong khoang
    public static double getADouble(String inpMsg, String errMsg,
            double lowerBound, double upperBound){
        if(lowerBound > upperBound){
            double tmp = lowerBound;
            lowerBound = upperBound;
            upperBound = tmp;
        }
        System.out.println(inpMsg); //hthi dong moi nhap
        while(true){
            try{
                double number = Double.parseDouble(sc.nextLine());
                if(number < lowerBound || number > upperBound){
                    throw new Exception();
                }
                return number; //nem so vua nhap ra ben ngoai su dung
            }catch(Exception e){
                System.out.println(errMsg);//chui neu nhap sai
            }
        }
    }
    
    //ham nhap chuoi cam rong
    public static String getString(String inpMsg, String errMsg){
        System.out.println(inpMsg);
        while(true){
            try{
                String str = sc.nextLine();
                if(str.isEmpty()){
                    throw new Exception();
                }
                return str;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
    //ham nhap chuoi theo regex
     public static String getString(String inpMsg, String errMsg, String regex){
        System.out.println(inpMsg);
        while(true){
            try{
                String str = sc.nextLine();
                if(str.isEmpty() || !str.matches(regex)){
                    throw new Exception();
                }
                return str;
            }catch(Exception e){
                System.out.println(errMsg);
            }
        }
    }
    
    //ham nhap ngay tahng nam co chuan format
            
}
