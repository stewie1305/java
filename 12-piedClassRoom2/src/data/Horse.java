package data;
//Horse dc xem la 1 dvat an co: Herbivore
//khi ma Horse ke thua Herbivore nghia la no dg lay lai nhg j da cho cha giu 

import java.util.Random;
//ngua dg bth, nhung ngua tham gia vao clb nay thi ngua se ham hoc
//tham gia vao day ngua dc j
//ngua se kh nhan dc thuoc tinh j ca
//ngua nhan dc 2 lo thung (abstract method ) 

public class Horse extends Herbivore implements StudyEnthusiasts{
    //props cua rieng con
    private String colorSaddle;
    //con ngua vua hc vua hu hi nen kha nang tiep thu rat kem
    public static final double RECEPTIVE = 30;//do tiep thu 
    //constructor

    public Horse( String name, int yob, double weight, String colorSaddle) {
        super(name, yob, weight);
        this.colorSaddle = colorSaddle;
    }//super: new Cha => new Herbivore(name, yob, weight)
    
    //getter

    public String getColorSaddle() {
        return colorSaddle;
    }

    @Override
    public double study() {
      //va lo thung study, vi ngua hc hu hi, tiep thu kha kem nen
      //du hc nhu nao thi cx kho qua dc 30 diem
      //Random rd = new Random();
      //rd.nextDouble() * RECEPTIVE;
        return new Random().nextDouble() * RECEPTIVE;
      
    }

    @Override
    public void showLearningOutcomes() {
       //show ra kqua htap cho dep, doi vs ngua thi phai show them yen ngua 
       //cung diem ms dep
       String str = String.format("%10s|%-20s|%4d|%6.2f|%6.2f|%s",
               "Horse", name, yob, weight, study(), colorSaddle);
        System.out.println(str);
    }

    @Override
    public double studyHard() {
        return study() * 2.5;
      }

    @Override
    public void showProfile() {
        String str = String.format("%10s|%-20s|%4d|%6.2f|%6.2f|%s",
               "Horse", name, yob, weight, studyHard(), colorSaddle);
        System.out.println(str);
        }
    
    
    
    
}
