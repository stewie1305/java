package com.practicalexam.student;

import com.practicalexam.student.data.Student;
import util.Inputter;

/**
 *
 * @author FPT University - HCMC
 * Java OOP Practical Exam Template
 */




public class Cabinet {

    //StartList - do not remove this comment!!!
	int count = 0;
	Student ds[] = new Student[10];
    

    // Declare ArrayList or Array here
    
    //EndList - do not remove this comment!!!
    
    public void add() {
        // Print the object details after adding
    	//thu thap, id cam trung
        boolean isDup = false;
        String id;
        do{
            isDup = false; //tin rang ch trung
            id = Inputter.getString("Nhap ma sinh vien",
                    "Ma sinh vien khong dc de trong");
            //dung id ktra xem co trung kh
            isDup = checkDuplicatedId(id);
            if(isDup){
                System.out.println("Ma sinh vien bi trung roi");
            }  
        }while(isDup);//con trung thi con nhap lai
        
            String name = Inputter.getString("Nhap ten sinh vien",
                                "Ten sinh vien kh dc de trong");
            int point = Inputter.getAnInteger("Nhap diem so",
                            "Diem so phai nam khoang tu 0 den 10", 0, 10);
            //tao
            Student nStudent = new Student(id, name, point);
            ds[count] = nStudent;
            count++;
            System.out.println("Them moi sinh vien thanh cong");
            System.out.println("Danh sach sinh vien");
            for(int i = 0; i <= count - 1; i++){
                ds[i].Show();
            }
            
    }

    public boolean checkDuplicatedId(String id) {
        // Your code here
        for(int i = 0; i <= count - 1; i++){
            if(ds[i].getId().equals(id)){
                return true;
            }
        }
        return false;
    }

    public void update() {
        // Print the object details after updating name/model and price
        String keyId = Inputter.getString("Nhap ma sv can cap nhat",
                        "Ma sinh vien kh dc de trong");
        //dung keyId tim vi tri
        int pos = -1; //tin la kh co
        for(int i = 0; i <= count - 1; i++){
            if(ds[i].getId().equals(keyId)){
                pos = i;//luu vi tri tim dc
            }
        }
        if(pos == -1){
            System.out.println("Khong co sv");
        }else{
            System.out.println("Thong tin sv trc khi cap nhat");
            ds[pos].Show();
            System.out.println("Dang cap nhat");
            //thu thap name va diem moi
            String name = Inputter.getString("Nhap ten moi ",
                                "khong dc de trong");
            int point = Inputter.getAnInteger("Nhap diem moi",
                                    "Diem moi phai tu 0 - 10", 0, 10);
            //set
            ds[pos].setName(name);
            ds[pos].setPoint(point);
            System.out.println("Cap nhat sinh vien thanh cong");
            
        }
        //in thong tin
        System.out.println("Danh sach sinh vien");
            for(int i = 0; i <= count - 1; i++){
                ds[i].Show();
            }
        
    }

    public void search() {
        // Print the object details after searching
         String keyId = Inputter.getString("Nhap ma sv can tim",
                        "Ma sinh vien kh dc de trong");
        //dung keyId tim vi tri
        int pos = -1; //tin la kh co
        for(int i = 0; i <= count - 1; i++){
            if(ds[i].getId().equals(keyId)){
                pos = i;//luu vi tri tim dc
            }
        }
        if(pos == -1){
            System.out.println("Khong co sv");
        }else{
            System.out.println("Thong tin sv");
            ds[pos].Show();
        }
    }
    
    public void remove() {
        // Print the list after removing
        String keyId = Inputter.getString("Nhap ma sv can xoa",
                        "Ma sinh vien kh dc de trong");
        //dung keyId tim vi tri
        int pos = -1; //tin la kh co
        for(int i = 0; i <= count - 1; i++){
            if(ds[i].getId().equals(keyId)){
                pos = i;//luu vi tri tim dc
            }
        }
        if(pos == -1){
            System.out.println("Khong co sv");
        }else{
            System.out.println("Thong tin sv");
            ds[pos].Show();
            //xoa
            for(int i = pos; i <= count - 1; i++){
                ds[i] = ds[i + 1];
            }
            count --;
            System.out.println("Xoa sinh vien thanh cong");
            //in thong tin
            System.out.println("Danh sach sinh vien");
                for(int i = 0; i <= count - 1; i++){
                    ds[i].Show();
                }
        }
    }

    public void sort() {
        // Print the object details after sorting
    	for(int i = 0; i <= count - 2; i++){
            for(int j = i + 1; j <= count - 1; j++){
                if(ds[i].getPoint() > ds[j].getPoint()){
                    //swap
                    Student tmp = ds[i];
                    ds[i] = ds[j];
                    ds[j] = tmp;
                }
            }    
        }
        //in thong tin
            System.out.println("Danh sach sinh vien");
                for(int i = 0; i <= count - 1; i++){
                    ds[i].Show();
                }
    }
}
