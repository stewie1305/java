package data;

import java.util.Random;

/*
bac tho san kh lien quan j den bon an co ca 
*/
/*
muon hunter tap trung vao vc hc, bac hunter la tvien cua clb ham hc
de bac thua huong su ham hc 
*/
public class Hunter implements StudyEnthusiasts{
    //props
    private String name;
    private int yob;
    private double weight;
    private String gear;// sung
    //vi dam me ngam hinh "pho ma" ma hunter hc hanh rat mat tap trung
    public static final double RECEPTIVE = 50;
    //constructor

    public Hunter(String name, int yob, double weight, String gear) {
        this.name = name;
        this.yob = yob;
        this.weight = weight;
        this.gear = gear;
    }
    //getter

    public String getName() {
        return name;
    }

    public int getYob() {
        return yob;
    }

    public double getWeight() {
        return weight;
    }

    public String getGear() {
        return gear;
    }
    //method
    public double study() {
        return new Random().nextDouble() * RECEPTIVE;
    }

    
    public void showLearningOutcomes() {
         String str = String.format("%10s|%-20s|%4d|%6.2f|%6.2f|%s",
               "Hunter", name, yob, weight, study(), gear);
        System.out.println(str);
    }

    @Override
    public double studyHard() {
       return study() * 1.5;
    }

    @Override
    public void showProfile() {
        String str = String.format("%10s|%-20s|%4d|%6.2f|%6.2f|%s",
               "Hunter", name, yob, weight, studyHard(), gear);
        System.out.println(str);
    }
}
