
package data;

import java.util.Scanner;



public class Book {
    //props
    private String bookName;
    private String createAt;
    private String nickname;
    
    //constructor
    //pheu rong
    public Book() {
    }
    
    //pheu day du

    public Book(String bookName, String createAt, String nickname) {
        this.bookName = bookName;
        this.createAt = createAt;
        this.nickname = nickname;
    }
    
   
    
    //getter

    public String getBookName() {
        return bookName;
    }

    public String getCreateAt() {
        return createAt;
    }

    public String getNickname() {
        return nickname;
    }
    
 
    //ham nhap full thong tin
    public void inputInfor(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ten quyen sach: ");
        this.bookName = sc.nextLine();
        System.out.println("Nhap ngay xuat ban: ");
        this.createAt = sc.nextLine();
        System.out.println("Nhap but danh (nickname) tac gia: ");
        this.nickname = sc.nextLine();
        
    }
    //ham show
    public void showInfor(){
        System.out.printf("%-40s|%-40s|%-40s\n", bookName, createAt, nickname);
    }
    
}
//Book
//    bookName createAt nickName
//    tạo có đối số và k có đồi số
//    tạo getter anh setter
//    tạo hàm input//nếu mà sách này có tác giả mà 
//    có tên trong danh sách tác giả thì bỏ qua
//    nếu tác giả của cuốn sách mà chưa có tồn tại trong ds
//    thì thêm mới