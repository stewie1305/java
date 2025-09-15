package data;

import java.util.Random;

/*
khi thi kh cos props j rieng so vs cha, nhg knang tiep thu cua loai khi la 70%
*/
//con khi so chet nen kh tham gia lop hc =)) 
public class Monkey  extends Herbivore {
    //props
    public static final double RECEPTIVE = 70;
    //constructor

    public Monkey(String name, int yob, double weight) {
        super(name, yob, weight);
    }//super: new Cha => new Herbivore
    //method

    @Override
    public double study() {
        return new Random().nextDouble() * RECEPTIVE;
    }

    @Override
    public void showLearningOutcomes() {
         String str = String.format("%10s|%-20s|%4d|%6.2f|%6.2f",
               "Monkey", name, yob, weight, study());
        System.out.println(str);
    }
    
    
   
    
}
