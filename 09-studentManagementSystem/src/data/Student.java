package data;

import java.util.Scanner;

public class Student extends Person {
    //props
    private String id;
    private float gpa;
    private String email;
    //constructor

    public Student( String name, String gender, int yob,
                    String id, float gpa, String email) {
        super(name, gender, yob);
        this.id = id;
        this.gpa = gpa;
        this.email = email;
    }//super: new cha => new Person(name, gender, yob)
    
    public Student(){
        
    }
    //getter

    public String getId() {
        return id;
    }

    public float getGpa() {
        return gpa;
    }

    public String getEmail() {
        return email;
    }
    //setter thong minh
    //setter nay thong minh o cho la no se valid data trc khi
    //gan vao object, neu ma gia tri invalid thi se chui, va kh cho gan gtri
    public boolean setId(String id) {
        if(id.length() == 0){
            System.err.println("Vui long dien thong tin");
            return false;
        }
        if(!id.matches("SE\\d{7}")){
            System.err.println("Id phai co dang SEYYYYYYY voi Y la so");
            return false;
        }
        //neu vuot qua het
        this.id = id;
        return true;
    }

    public boolean setGpa(float gpa) {
        if(gpa < 0 || gpa > 10){
            System.err.println("GPA khong hop le, nhap lai");
            return false;
        }
        this.gpa = gpa;
        return true;
    }

    public boolean setEmail(String email) {
        if(!email.contains("@")){
            System.err.println("Email khong hop le");
            return false;
        }
        this.email = email;
        return true;
    }
    @Override
    public void inputInfor(){
        Scanner sc = new Scanner(System.in);
        super.inputInfor();//nho ba nhap dum name, yob, gender
        //id
//        while(true){
//        System.out.println("Nhap StudentID: ");
//        String inpId = sc.nextLine();
//        boolean isValid = this.setId(inpId);
//        if(!isValid) break;
//        }
        System.out.println("Nhap StudentID: ");
        while(!setId(sc.nextLine()));
        //gpa
        System.out.println("Nhap GPA: ");
        while(!setGpa(Float.parseFloat(sc.nextLine())));
        //email
        System.out.println("Nhap email: ");
        while(!setEmail(sc.nextLine()));
    }
    //showIn4
     public void showInfor(){
        super.showInfor();
        String str = String.format("|%s|%f|%s|\n", id, gpa, email);
        System.out.printf(str);
     }
     
     public boolean hasScholarship(){    
         return this.gpa > 8;
     }
    
}
/*
Student class
    su dung ke thua de co dc name, gender, yob cua Person
    rieng Student thi muon co them id, gpa, email
    pheu co doi so va kh co doi so
    getter va kh co setter
    showIn4

*/