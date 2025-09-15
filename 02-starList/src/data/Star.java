
package data;
//Star: la cai khuon(class) dung de duc ra cac ca si| ng noi tieng(object)
//tat ca nhg ng noi tieng deu phai dc tao ra tu cai khuon nay
public class Star {
    //properties| field| attribute: thuoc tinh
    public String name;
    public int yob;
    public String gender;
    public String hotSong;
    
    //static la khong phan tan, chi co duy nhat 1 thg nay
    //am chi vc prop hay method nay thuoc class(khuon), kh thuoc ve object
    //  cac object phai dung chung vs prop, method do
    //method|function: phuong thuc
    //constructor: cai pheu: ham giup phan phoi gia tri vao dung ngan
        //pheu phai cung ten vs class chua no
        //pheu kh dc quy dinh dau ra 
        //pheu phai public 
        //this: class dg chua no
        
    public Star(String name, int yob,
           String gender, String hotSong){
        this.name = name;
        this.yob = yob;
        this.gender = gender;
        this.hotSong = hotSong; 
    }
    public void showInfor(){
        System.out.printf("Toi la " + name +
                          ", Gioi tinh " + gender + 
                          ", sinh nam " + yob + 
                          ", anh da hat " + hotSong);
    }
    //get
    public String getName(){
        return name;
    }
    //set
    public void setName(String newName, int pwd){
        name = pwd == 5071994 ?newName : name;
    }
}
