/*
callback de xai arrow function
*/
package runtime;
/*1 file java co the chau rat nhieu class
nhg chi co 1 class la dc public 
class public do phai cung ten voi file 
*/
public class Program {
    public static void main(String[] args) {
       //dung anonymous de tao object tu interface Human
       Human diep = () -> {
           System.out.println("ahihi do cho");
       };
       diep.show();
       Math m1 = (int a, int b) ->{
           return a + b;
    };
       m1.sum(2,5);
    class A {}
    //class A la innerClass cua class Program
}
class B {}
//Class B la outterClass cua class Program
@FunctionalInterface
interface Human{
    public void show();
}
interface Math{
    public int sum(int a, int b);
}
}
//lambda chi xuat hien sau phien ban SE8
//nvu lon nhat cua lambda la tao object tu interface nhanh hon anonymous, giup 
//code it hon

//lý thuyệt
//1. modifier có mấy loại ?
//2. default trong modifier là gì ?
//3. super là gì ?
//4. this là gì ?
//5. abstract method là gì ?
//6. abstract class là gì ?
//7. khác nhau giữa interface và abstract class ?
//8. ý nghĩa của kế thừa ?
//9. object con so với object cha như nào
//10.so sánh 2 object phải làm sao ?
//11. string pool là gì ?
//12. cho ví dụ thể hiện tính đa hình
//13. phân biệt override và overload đi
//14. cho biết đoạn code này đúng k "float a = 10.5";
//15. default value của boolean là gì ?
//16. interface chuẩn là như thế nào ?
//17. lambda là gì, ý nghĩa ?
//18. extends khác gì với implement ?
//19. implement và implements khác gì nhau ?
//20. giải thích tại sao super lại là lệnh đầu tiên của cst?
//21. kể tên 4 thuộc tính của 1 ngôn ngữ oop ?
//22. kể xong rồi thì biết các thuộc tính trên đại diện là gì
//23. java là đơn hay đa kế thừa, có mấy loại kế thừa ?
//24. static là gì , giải thích đi ?
//25. final ở props, khác gì với final ở method, và final ở class?
//26. nếu con kế thừa cha và có override method của cha, và hàm riêng?
//  thì khi nó khai con new con, nó xài hàm nào
//  khai cha new cha xài hàm nào
//  khai cha new con xài đc hàm nào
//27. khác nhau giữa comparator  và comparable là gì ?
//28. tạo object bằng abstract class hay interface thì phải làm sao ?
//29. thế nào là biến intance thế nào, biến static là biến thế nào