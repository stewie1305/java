/*
StudentV2: la 1 cai khuon chuyen dung de duc ra nhg svien co tinh san si do ki

Comparable: tinh do ki, hoi nhung nguoi co tinh do ky va so sanh voi ng khac 
Comparable la 1 interface co 1 method ten la compareTo()
 */
package data;
public class StudentV2 implements Comparable<StudentV2> {
    private String id;
    private String fname;
    private String lname;
    private double score;
    //constructor

    public StudentV2(String id, String fname, String lname, double score) {
        this.id = id;
        this.fname = fname;
        this.lname = lname;
        this.score = score;
    }
    //getter
     public String getId() {
        return id;
    }

    public double getScore() {
        return score;
    }
    //show
    public void showInfor(){
        String str = String.format("%-15s|%-15s|%-15s|%5.2f",
                                     id, fname, lname, score);
        System.out.println(str);
    }

    @Override
    public int compareTo(StudentV2 that) {
       //this so voi that 
       if(this.getId().compareTo(that.getId()) > 0){
           return 1;
       }
       return -1;
    }
}
