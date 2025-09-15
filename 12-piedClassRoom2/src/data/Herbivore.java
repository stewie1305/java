package data;
/*
Herbivore: dong vat an co
Herbivore co nen tro thanh 1 hoi vien cua StudyEnthusiast
neu Herbivore ma tham gia vao clb ham hc thi con bo cx ham hc,
nta kh the noi rang ngu nhu bo dc 
*/
public abstract class Herbivore {
    //props
    protected String name;
    protected int yob;
    protected double weight;
    //constructor
    public Herbivore(String name, int yob, double weight) {
        this.name = name;
        this.yob = yob;
        this.weight = weight;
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
    
    
    //method: thuoc ve class, co ng chiu trach nhiem
    //method: showInfor --> override:toString
    //toString: la ham return ra String(1 chuoi tao tu cac prop cua object)
    //ai goi toString thi co the lay kqua do de sdung(in ra mh)
    //showInfor: la ham tao ra chuoi va in chuoi luon, ai goi thi in ra mh

    @Override
    public String toString() {
        String msg = String.format("%10s|%-20s|%4d|%6.2f","Herbivore", name,
                yob, weight);
         return msg;
    }
       //moi 1 Herbivore thi no se co muc do tiep thu khac nhau
    //vd: ngua thi vua hc vua hu hi :)?
    //    tho thi vua hc vua nhay
    //    khi thi hc kieu bat chuoc (mimic)
    //nen a noi rang study la 1 hdong kh co cong thuc chung 
    //cho tat ca dvat an co -> study se la abstract method voi Herbivore
    
    public abstract double study();
    //vi cach hc khac nhau nen dan den viec moi con vat
    //se hien thi kqua "hc khac nhau"
    public abstract void showLearningOutcomes();
    
   

    

   
}
