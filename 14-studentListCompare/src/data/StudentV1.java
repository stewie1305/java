/*
 StudentV1 la 1 cai khuon chuyen dung de duc ra nhg sinh vien bth, cac sv kh he
co tinh san si do ki
 */
package data;
public class StudentV1 {
    private String id;
    private String fname;
    private String lname;
    private double score;
    //constructor

    public StudentV1(String id, String fname, String lname, double score) {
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
}
