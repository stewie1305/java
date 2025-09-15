
package runtime;

import data.Author;
import data.Book;
import java.util.ArrayList;
import java.util.Scanner;


public class Program {

   
    public static void main(String[] args) {
        ArrayList<Author> auList = new ArrayList<>();
        ArrayList<Book> boList = new ArrayList<>();
        
        
        initData(auList, boList);// nap data vao
        int choose;//luu lua chon
        Scanner sc = new Scanner(System.in);
        
        do{
          showMenu();
            System.out.println("Vui long nhap lua chon: ");
            choose = Integer.parseInt(sc.nextLine());
            switch(choose){
                case 1:{
                    System.out.println("Them moi 1 cuon sach: ");
                    Book newBook = new Book();
                    newBook.inputInfor();//nhap bookName, createAt, nickname;
                    //kiem tra xem tac gia cua sach da dc luu chua
                    boolean isDup = false;
                    for (Author author : auList) {
                        if(author.getNickname().equals(newBook.getNickname())) isDup = true;
                    }
                    //neu co thi th, kh co thi tao moi tac gia
                    if(!isDup){
                        //tao tac gia tu nickname cua cuon sach
                        Author newAuthor = new Author(newBook.getNickname());
                        newAuthor.inputInfor();//kh co dau vao, chi nhap them name va yob
                        auList.add(newAuthor);
                    }
                    boList.add(newBook);//them sach vao ds
                    break;
                }
                case 2:{
                    System.out.println("Hien thi cac cuon sach");
                    boolean isFind = false;
                    for (Book book : boList) {
                        book.showInfor();
                        isFind = true;
                    }
                    if(!isFind) System.out.println("Khong co cuon sach nao");
                    break;
                }
                case 3:{
                    System.out.println("Them moi 1 tac gia: ");
                    Author newAuthor = new Author();
                    newAuthor.inputInfor(auList);//nhap 3 ttin check trung
                    auList.add(newAuthor);//them vao ds
                    break;
                }
                case 4:{
                    System.out.println("In ra cac cuon sach dua tren nickname");
                    System.out.println("Nhap nickname cua tac gia ban muon tim sach: ");
                    String key = sc.nextLine();
                    boolean isFind = false;
                    for (Book book : boList) {
                        if(book.getNickname().equals(key)){
                            book.showInfor();
                            isFind = true;
                        } 
                    }
                    if(!isFind) System.out.println("Kh tim dc cuon sach nao");
                    break;
                }
                case 5:{
                    System.out.println("Hen gap lai");
                    break;
                }
                default:{
                    System.out.println("Chi dc nhap tu 1 den 5");
                }
            }
            
        }while(choose != 5);
        
    }
    //ham nhan mang va giup nap gtri vao mang
    public static void initData(ArrayList<Author> auList,
                                ArrayList<Book> boList){
        //nap gia tri cho ds tac gia
        auList.add(new Author("Ngoo Kien Huy", "Huy Quan Hoa", 1997));
        auList.add(new Author("Nguyen Thuy Chi", "ChiPu", 1994));
        auList.add(new Author("Le Muoi Diep", "UncleTen", 1999));
        
        //nap vao cuon sach
        boList.add(new Book("Kho bau noi bien sau", "15-4-2024", "Huy Quan Hoa"));
        boList.add(new Book("Dung lam moi thu phuc tap", "16-4-2024", "ChiPu"));
        boList.add(new Book("Day nguoi giau gia ngheo", "12-4-2024", "UncleTen"));
    }
    
    //ham showMenu
    public static void showMenu(){
        System.out.println("1. Nhap ttin sach in ra mh");
        System.out.println("2. Hien thi thong tin sach ra mh");
        System.out.println("3. Nhap ttin tac gia");
        System.out.println("4. Tim kiem sach theo but danh");
        System.out.println("5. Thoat");
    }
    
}
/*
tạo chương trình quản lý thư viện
gồm 2 class sau
Author
    name nickname old birthday;
    tạo phểu hàm không đối số
    tạo phểu có đối số 
    tạo phểu có đối số là nickname
    tạo getter không tạo setter
    tạo hàm nhập thông tin tác giả
    nhưng nếu tác giả đã tồn tại trong danh sách thì k cho
    ép nhập lại
    tạo hàm showInfor
Book
    bookName createAt nickName
    tạo có đối số và k có đồi số
    tạo getter anh setter
    tạo hàm input//nếu mà sách này có tác giả mà 
    có tên trong danh sách tác giả thì bỏ qua
    nếu tác giả của cuốn sách mà chưa có tồn tại trong ds
    thì thêm mới
program:
    menu
    1.Nhập thông tin sách in ra màn hình
    2.Hiển thị thông tin sách ra màn hình
    3.Nhập thông tin tác giả
    4.Tìm kiếm sách theo bút danh
    5.Thoát
*/