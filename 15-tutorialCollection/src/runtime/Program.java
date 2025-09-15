/*
 tutorialCollection
 */
package runtime;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;


public class Program {
    public static void main(String[] args) {
       playWithArrayList();//call
       playWithQueue();//call
    }
    public static void playWithArrayList(){//build
        /*
        ArrayList la 1 mang dac biet, la class trien khai cua interface List
        ArrayList rat giong primitive Array (mang cui ben C)
        nhma primitive Array la co dinh 
        con ArrayList lai la mang dong (co kha nang co gian)
        */
        int arrPrimitive[] = new int[10];//thieu 10 la bug
        //tao ra mang cui co 10 ptu, muon them cx kh dc ma xai it hon cx kh cho
        //arrPrimitive se luu dc j ? primitive datatype, wrapper class, object
        
       //ArrayList: la 1 mang co kha nang co gian, nhung chi chs voi object
       
        ArrayList<Integer> arrInList = new ArrayList<>();
        //cac Collection (bao gom ArrayList) thi kh chs voi primitive datatype
        //nen phai dung Wrapper class 
        //ngoai ra ta co the khai bao ntn
        List<Integer> arrInListV2 = new ArrayList<>();
        //khai cha new con
        //cac method cua ArrayList
        //.add(value): them 1 value vao trong list
        arrInList.add(new Integer(3));//vi minh luu Integer k phai int
        arrInList.add(new Integer(2));
        arrInList.add(4);//dc vi no co auto unboxing
        System.out.println(arrInList);//[3 2 4]
        
        //.clear(): xoa het cac ptu trong mang
        arrInList.clear();
        System.out.println(arrInList);//mang rong []
        
        //.add(index, value): "nhet" value vao vi tri index
        arrInList.add(0,3);
        arrInList.add(1,5);
        arrInList.add(2,4);
        arrInList.add(1,4);
        
        //.addAll(index, arrayList)
        arrInListV2.add(9);
        arrInListV2.add(12);
        arrInList.addAll(2,arrInListV2); //nhet [9,12] vao vi tri so 2
        
        System.out.println(arrInList);// [ 3 4 9 12 5 4 ]
        
        //gia su can phai thao tac truy xuat = mang cui, roi sau do muon qlai
        //xai mang ArrayList de co the co gian thi lm sao ?
        Integer arrDemo[] = {3, 5, 7};//mang cui 3 ptu
        
        //Arrays la class chua method ho tro array
        //Arrays.asList() bien array thanh list
        ArrayList<Integer> arrList = new ArrayList<>(Arrays.asList(arrDemo));
        //arrList la pban ArrayList cua arrDemo
        //arrList se co gian dc, nhg truy xuat cham
        //.toArray() bien List thanh array primitive
        
        //1. tao mang cui
        Integer numList[] = new Integer[arrList.size()];
        //lay size cua mang xin, de tao array primitive, vi no can co kich thuoc 
        //luc khoi tao
        
        //2.nap gia tri tu mang xin vao array primitive
        arrList.toArray(numList);//numList dc nap gia tri tu arrList
        
        //3.in ra xem thu
        System.out.println(numList);//kh dc, vi toString ch dc xu li
        //phai chay for de in ra dc array primitive
        
        //.get(index): lay ra ptu o vtri index
        //arrList[3 5 7]
        //lay ptu o vi tri so 1 ra xem
        System.out.println(arrList.get(1));//5
        
        //.set(index, value): doi gtri o vi tri index = value
        arrList.set(1,9);//3 9 7
        
        //thu thach swap 3 va 7 trong mang 
        Integer tmp = arrList.get(0);//tmp = 3;
        arrList.set(0, arrList.get(2));
        arrList.set(2, tmp);
        //vay la arrList se la [ 7 9 3 ]
        
        //iterable: tinh kha lap (kha duyet)
        //iterator: 1 object co kha nang dinh nghia dc trinh tu va gtri
        //co the tra ra cho gan goi tiep theo
        //mo ta nhg j dien ra trong fore
        //khi ma minh muon fore thg arrList, minh se tao ra iterator tu arrList
        Iterator<Integer> it = arrList.iterator();
        //it la iterator cua arrList va fore se dung it de duyet thay vi chay
        //for tu 0 -> size - 1
        System.out.println(it.hasNext()); // con: true, kh con: false
        System.out.println(it.next());//lay ra ptu tiep theo 7
        System.out.println(it.next());//lay ra ptu tiep theo 9
        System.out.println(it.next());//lay ra ptu tiep theo 3
        //System.out.println(it.next());//het r nen bi loi
        
        //.remove (index) xoa ptu nam o vi tri index trong list
        arrList.remove(1);//xoa so 9
        //arrList[7 3]
        
        //.removeAll(list): xoa het cac ptu trong list
        arrList.add(5);
        arrList.add(9);
        arrList.add(2);
        arrList.add(12);
        //arrList[7 3 5 9 2 12]
        //arrListV2[9, 12]
        arrList.removeAll(arrInListV2);//xoa het cac so 9 va 12
        System.out.println(arrList);//[7 3 5 2] da xoa 9 va 12
        
        //.size(): lay kich thuoc
        //.clone(0: tao ra 1 List ms co cung ptu, kich thuoc dung luong
        ArrayList<Integer> demoClone = (ArrayList)arrList.clone();
        //clone la shallow copy: copy nhma ch cat het day mo re ma
        //deep copy: cat het day mo re ma
        
        //contain(key): tim key trong ds(boolean)
        //notifyCapacity():gian han luu tru
        //isEmpty(): co rong hay kh ? boolean
        //indexOf(key): tim key o vi tri nao
        //trimToSize(): thu nho den kich thuoc that
        
        
         
        
    }

    
    public static void playWithQueue(){//build
        Queue<Integer> numList = new LinkedList<>();
        //khai cha new con
        //.add nhet pt vao tail cua dsach (true/ illigal exception)
        numList.add(3);//kh co.add(index, value); vi neu xai la chen hang
        
        //.offer(): nhet ptu vao dsach (true/false)
        numList.offer(1);
        numList.offer(5);
        numList.offer(4);
        //numList: head [ 3 1 5 4] tail
        //hang doi thi kh co get() => kh the lay ra ptu bat ki 
        
//.element(): lay ra "Xem" ptu dau tien trong hang doi(pt/ null Pointer exception)
        System.out.println(numList.element());// 3
        //.peek(): nhin trom, lay ptu dau tien ra " xem" (pt/ null)
        System.out.println(numList.peek());//3
        System.out.println(numList.peek());//3
        
        //.remove(): lay ptu o dau ra va xoa khoi ds(pt/ null Pointer Exception)
        
        System.out.println(numList.remove());//3 [1 5 4]
         System.out.println(numList.remove());//1 [ 5 4]
         //.poll(): lay pt o dau ra va xoa khoi ds (pt/ null)
         System.out.println(numList.poll());//5 [ 4 ]
         
         //nhet them vai so 
         numList.offer(5);
         numList.offer(1);
         numList.offer(2);
         //numList [ 4 5 1 2 ]
         
         //thuong thi khi ho dung skill nta se kh qtam den trong do chua j 
         //so luong bn, chi qtam la thg tiep theo con hay kh
         //kh con thi ket thuc 
         //mo phong xu li hang doi 
         while(true){
             Integer tmp = numList.poll();//lay thg dau hang
             if(tmp == null) break;
             //do sth
             System.out.println("Ahihi" + tmp + "la dua bi xu li tiep theo");
         }
         //sau khi lm xong thi numList se la []
         
         //Priority Queue: hang doi uu tien (min heap | max heap)
         Queue<Integer> numListV2 = new PriorityQueue<>();
         numListV2.offer(3);
         numListV2.offer(1);
         numListV2.offer(5);
         numListV2.offer(9);
         numListV2.offer(2);
         
         System.out.println(numListV2);//1 2 5 9 3
         System.out.println(numListV2.poll());//1
         System.out.println(numListV2.poll());//2
         System.out.println(numListV2.poll());//3
         System.out.println(numListV2.poll());//5
         System.out.println(numListV2.poll());//9
         
         //ArrayBlockingQueue, hang doi limit
         Queue<Integer> numListV3 = new ArrayBlockingQueue<>(3);//co 3 ms dc 
         //hang nay chi chua 3 thg, neu cung luc chua 4 thi kh dc
         //.add loi | offer false
         
         //ArrayDeque
         Deque<Integer> numDeque = new ArrayDeque<>();
         //front(first) ... rear(last) 
         //.add()| .offer(): se nhet vao rear
         //.addLast() | .offerLast(): nhet vao rear
         //.addFirst()| .offerFirst(): nhet vao front
         
         //nhin
         //.elementFirst() | .peekFirst(): nhin o front
         //.elementLast() | . peekLast(): nhin o rear
         
         //lay ra
         //.remove | .removeLast()| .poll()| . pollLast(): lay ra va xoa o ds rear
         //.removeFirst() | pollFirst(): lay ra va xoa o  ds front
         
         //muon dung  arrayDeque de mo ta 1 queue FIFO(vao tail ra head)
         //front(first) va rear(last)
         //quy uoc:
         //them: offerLast()
         //nhin: peekFirst()
         //lay: pollFirst()
         
         
         //muon dung  arrayDeque de mo ta 1 queue LIFO(vao tail ra tail)
         //front(first) va rear(last)
         //quy uoc:
         //them: offerLast()
         //nhin: peekLast()
         //lay: pollLast()
                 
         
         
         
         
         
        
        
        
                
        
        
    }

}
