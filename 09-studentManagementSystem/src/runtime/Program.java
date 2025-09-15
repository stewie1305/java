package runtime;

import data.Student;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import jdk.nashorn.internal.parser.Lexer;

public class Program {

    public static void main(String[] args) {
       //tao mang luu cac sv de quan li
       //ArrayList la 1 mang xin, co kha nang co gian
        ArrayList<Student> studentList = new ArrayList<>();
        int choose;//luu lua chon cua ng dung
        Scanner sc = new Scanner(System.in);// bo nhap
        do{
            showMenu();
            System.out.println("Vui long nhap lua chon nhe: ");
            choose = Integer.parseInt(sc.nextLine());

            switch(choose){
                case 1:{
                    System.out.println("Them moi sinh vien");
                    Student newStudent = new Student();
                    newStudent.inputInfor();
                    studentList.add(newStudent);//them sinh vien vao danh sach
                    break;
                }
                case 2:{
                    System.out.println("In ra ds sinh vien");
                    if(studentList.isEmpty()){
                        System.out.println("Danh sach sv rong");
                        break;
                    }
                    for (Student student : studentList) {
                        student.showInfor();
                    }
                    break;
                }
                case 3:{
                    System.out.println("Tim svien ga va gioi nhat");
                    //gia dinh
                    float maxPoint = studentList.get(0).getGpa();
                    float minPoint = studentList.get(0).getGpa();
                    //tim diem lon va be nhat
                    for (Student student : studentList) {
                    if(student.getGpa() > maxPoint) maxPoint = student.getGpa();
                    if(student.getGpa() < minPoint) minPoint = student.getGpa();
                    }
                    //chay tu dau den cuoi ai co diem giong maxPoint thi in ra
                    System.out.println("Nhung thg gioi nhat ne: ");
                    for (Student student : studentList) {
                        if(student.getGpa() == maxPoint) student.showInfor();
                    }
                    //nhg thg ga nhat ne
                    System.out.println("Nhung thg ga nhat ne: ");
                    for (Student student : studentList) {
                        if(student.getGpa() == minPoint) student.showInfor();
                    }
                    break;
                }
                case 4:{
                    System.out.println("Tim kiem sinh vien theo id");
                    System.out.println("Nhap ma sinh vien can tim");
                    String keyId = sc.nextLine();//nhap chuoi
                    boolean isFind = false;
                    for (Student student : studentList) {
                        if(student.getId().equals(keyId)){
                            student.showInfor();
                            isFind = true;
                        }
                    }
                    if(!isFind) System.out.println("Khong co sv can tim");
                    break;
                }
                case 5:{
                    System.out.println("Sap xep sinh vien theo ten");
                    //StudentList la 1 mang dac biet cua java
                    //java cung cap 1 bo cong cu giup thao tac voi chiec mang nay
                    //Collections
                    Collections.sort(studentList, new Comparator<Student>() {
                        @Override
                        public int compare(Student t1, Student t2) {
                            if(t1.getName().compareTo(t2.getName()) > 0){
                                return 1;//swap
                            }else{
                                return -1;//kh lm j het
                            }
                        }
                    });
                    //hien thi
                    for (Student student : studentList) {
                        student.showInfor();
                        
                    }
                    break;
                }
                case 6:{
                    System.out.println("In ra sinh vien co hoc bong theo dsc");
                   Collections.sort(studentList, new Comparator<Student>() {
                        @Override
                        public int compare(Student t1, Student t2) {
                            if(t1.getGpa() > t2.getGpa()){
                                return 1;
                            }else{
                                return -1;
                            }
                        }
                    });
                    Collections.reverse(studentList);
                    //trong ds dg giam dan do, in ra nhg thg gpa > 8
                    for (Student student : studentList) {
                        if(student.hasScholarship()) student.showInfor();
                        
                    }
                            
                           
                    
                    break; 
                }
                case 7:{
                    System.out.println("Xin tam biet");
                    break;
                }
                default:{
                    System.out.println("Vui long nhap tu 1 den 7 nhe");
                    break;
                }
            }
        }while(choose != 7);
       
    }
    public static void showMenu(){
            System.out.println("Student manegement Application");
            System.out.println("1. nhap vao 1 sinh vien");
            System.out.println("2. hien thi thong tin sinh vien");
            System.out.println("3. hien thi max, min theo diem trung binh");
            System.out.println("4. tim kiem theo ma sinh vien");
            System.out.println("5. sap xep svien theo ten asc va hien thi");
            System.out.println("6. in ra sv co hbong va hien thi desc");
            System.out.println("7. thoat");
    }
    
}
/*
Quan li ds sinh vien
menu gom cac chuc nang co ban 
1.nhap vao 1 sv
2.hien thi thong tin sv
3.hien thi max, min theo diem trung binh
4.tim kiem theo ma sinh vien 
5.sap xep svien theo ten asc(ascending) va hien thi
6.in ra sv co hbong va hien thi desc(giam dan )
7.thoat 
trong chuong trinh nay toi muon co Person class
bao gom name, gender, yob
co pheu co doi so, va kh co doi so
co getter va kh dc co setter
mot method showIn4
method nhap thong tin ng dung

Student class
    su dung ke thua de co dc name, gender, yob cua Person
    rieng Student thi muon co them id, gpa, email
    pheu co doi so va kh co doi so
    getter va kh co setter
    showIn4


*/