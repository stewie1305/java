
package runtime;
//Be Na hoc lop 5
//Be Na can luu rat nhieu hinh tam giac co du loai

import data.RightTriangle;
import data.Triangle;


public class Program {
    public static void main(String[] args) {
        Triangle tr1 = new Triangle(4, 7.5, 10);
        //new Triangle: goi cai pheu
        tr1.showInfor();
        
        RightTriangle rit = new RightTriangle(3, 4);
        rit.showInfor();
        
    }
}
