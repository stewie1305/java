package runtime;

import data.Herbivore;
import data.Horse;
import data.Hunter;
import data.Monkey;
import data.StudyEnthusiasts;
import java.util.ArrayList;

public class Program {
    public static void main(String[] args) {
      Monkey m1 = new Monkey("Rafiki", 1998, 210);
        Monkey m2 = new Monkey("Abu", 1994, 30);
        Horse h1 = new Horse("Rarity", 2015, 9,"none");
        Herbivore h2 = new Horse("Roach", 2019, 170, "Grey");
        Hunter hunt1 = new Hunter("Tho san vuon", 1999, 65, "no");
        ArrayList<StudyEnthusiasts> stuList = new ArrayList<>();
        stuList.add(h1);
        stuList.add((Horse)h2);//ep kieu h2 la Herb nhma dc tao boi ngua 
        //nen kh add vo dc, nhma minh ep kieu dc =)) 
        stuList.add(hunt1);
        //hnay da thay dc su tien bo cua mng
        //nhma co 1 con luoi (sloth) den lop hc, tuong la hs moi, nhung hoa
        //la 1 b hc cu vi no chinh la con vat da chum kin mit
        
        //1. tao con luoi = Herbivore thi kh luu vao stuList (sai )
        //2. tao class Sloth, va chi Sloth gia nhap StudyEnthusiasts
        //Class Sloth ma implements StudyEnthusiast thi con luoi nao cx ham hoc 
        //oke nhma phi logic
        //3. dung anonymous do chinh interface StudyEnthusiasts
        //
        StudyEnthusiasts xxx = new StudyEnthusiasts() {
          @Override
          public double studyHard() {
            return 80 * 1.5; 
          }

          @Override
          public void showProfile() {
              String str = String.format("%-20s|%-20s|%4d|%6.2f|%6.2f",
                      "Sloth", "Flash", 2019, 120f, studyHard());
              System.out.println(str);
          }
      };
    }
    
}
