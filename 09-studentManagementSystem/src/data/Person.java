package data;

import java.util.Scanner;

public class Person {
    //props
    private String name;
    private String gender;
    private int yob;
    //constructor day du
    public Person(String name, String gender, int yob) {
        this.name = name;
        this.gender = gender;
        this.yob = yob;
    }
    //overload: dien ra o bat ki dau
    //constructor rong, constructor nay la default
    public Person() {
        
    }
    //constructor rong se co neu nhu class kh co constructor nao ca
  //neu nhu class co 1 constructor thi constructor default se mat, phai tao lai
    
    //getter

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getYob() {
        return yob;
    }
    
    
    //ham nay giup ng dung nhap gia tri cho object Person
    //method nhap ttin ng dung
    //thuong di chung vs constructor rong
    public void inputInfor(){
        Scanner sc = new Scanner(System.in);//tho nhap
        //Nhap name
        System.out.println("Nhap ten: ");
        this.name = sc.nextLine();//nhap chuoi
        //Nhap gender
        System.out.println("Nhap gioi tinh: ");
        this.gender = sc.nextLine();
        //Nhap Yob
        System.out.println("Nhap nam sinh: ");
        this.yob = sc.nextInt();//nhap so
        
    }
    public void showInfor(){
        String str = String.format("|%s|%s|%d", name, gender, yob);
        System.out.printf(str);
    }
    
    
}
/*
trong chuong trinh nay toi muon co Person class
bao gom name, gender, yob
co pheu co doi so, va kh co doi so
co getter va kh dc co setter
mot method showIn4
method nhap thong tin ng dung
*/