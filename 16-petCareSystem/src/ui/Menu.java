
package ui;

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
    
            
}
