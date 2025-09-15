
package data;
public class Cat extends Pet {
    private String ribbon;
    //constructor

    public Cat( String id, String owner, String color,
            double weight, String ribbon) {
        super(id, owner, color, weight);
        this.ribbon = ribbon;
    }
    //getter

    public String getRibbon() {
        return ribbon;
    }
    //setter

    public void setRibbon(String ribbon) {
        this.ribbon = ribbon;
    }
    
    @Override
    public void showInfor() {//tao ra chuoi dep, in ra mh, kh dung dc 
        String str = String.format("%4s|%-12s|%-12s|%6.2f|%s",
                id, owner, color, weight, ribbon);
        System.out.println(str);//in ra mh
        
    }
    //.toString

    @Override
    public String toString() {//toString: tao ra chuoi dep, dung de nem ra ben ngoai
        String str = String.format("%4s|%-12s|%-12s|%6.2f|%s",
                id, owner, color, weight, ribbon);
        return str;//nem chuoi dep ra ben ngoai, ai thic thi xai, tuy y
    }
    
    
    
  
    
}
