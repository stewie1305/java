
package ui;

import data.Brand;
import java.util.ArrayList;
import util.Inputter;

/*
menu: la 1 cai khuon chuyen duc ra anh qli ss cac option trong menu
//nhung lua chon la option: minh se luu vao 1 cai mang optionList

*/
public class Menu {
    public ArrayList<String> optionList = new ArrayList<>();
    public String title;
    //constructor
    public Menu(String title){
        this.title = title;
    }
    //addNewOption: them moi 1 option cho menu
    public void addNewOption(String newOption){
        optionList.add(newOption);
        
    }
    //print: in ra ds menu(cac option)
    public void print(){
        int count = 1;
        System.out.println("______" + title +"___________");
        for (String item : optionList) {
            System.out.println(count+"."+item);
            count++;
        }
    }
    //method get choice: lay lua chon nguoi dung co bound
    public int getChoice(){
        int choice = Inputter.getAnInteger("Input your choice: ",
                    "Your choice must between 1 and" + optionList.size(),
                    1,optionList.size());
        return choice;
    }
    
    
    //ham nhan vao ds cac brand(brandList)
    //hien thi ds kem so ke ben de ng dung chon lua
    //cho phep chon va return ra doi tuong ho da chon
    public Brand ref_getChoice(ArrayList<Brand> brandList){
        //in ra ds brandList(cac dong xe)
        int count = 1;
        for (Brand brand : brandList) {
            System.out.println(count +"." + brand);//toString
            count++;
        }
        //moi chon
        int choice = Inputter.getAnInteger("Input SEQ of Brand:",
                         "SEQ must be between 1 and " + brandList.size(),1,
                            brandList.size());
        //sau khi chon xong thi return Brand tuong ung ra ngoai
        return brandList.get(choice - 1);
    }
            
}
