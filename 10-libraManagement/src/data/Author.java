
package data;

import java.util.ArrayList;
import java.util.Scanner;

public class Author {
   //props
    private String name;
    private String nickname;
    private int yob;
    //constructor
    //pheu rong + inputInfor(auList): nhap nicknam, name,yob
    public Author() {
    }
    
    //pheu day du
    public Author(String name, String nickname, int yob) {
        this.name = name;
        this.nickname = nickname;
        this.yob = yob;
    }
    
    //pheu chi co nickname + inputInfor(): nhap name, yob
    public Author(String nickname) {
        this.nickname = nickname;
    }
    
    //getter

    public String getName() {
        return name;
    }

    public String getNickname() {
        return nickname;
    }

    public int getYob() {
        return yob;
    }
    
    //ham inputInfor(): ham kh nhan vao j, nhap ttin cho tac gia name, yob
    public void inputInfor(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ten cua tac gia");
        this.name = sc.nextLine();
        System.out.println("Nhap nam sinh cua tac gia");
        this.yob = Integer.parseInt(sc.nextLine());
    }
    
    public void inputInfor(ArrayList<Author> aulist){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap but danh(nickname): ");
        while(true){
            String inputNickname = sc.nextLine();//nhap nickname muon tao
            boolean isDup = false;
            for (Author author : aulist) {
                if(author.getNickname().equals(inputNickname)) isDup = true;   
            }
            if(isDup) System.out.println("Nickname da co ng su dung");
            else{
                this.nickname = inputNickname;
                break;
            }
        }
        this.inputInfor();//nhap name va yob;
    }
    
    public void showInfor(){
        System.out.printf("%-30s|%-30s|%4d\n", name, nickname, yob);
    }
    
    
    

    
    
}
/*Author
    name nickname old birthday;
    tạo phểu hàm không đối số
    tạo phểu có đối số 
    tạo phểu có đối số là nickname
    tạo getter không tạo setter
    tạo hàm nhập thông tin tác giả
    nhưng nếu tác giả đã tồn tại trong danh sách thì k cho
    ép nhập lại
    tạo hàm showInfor
*/