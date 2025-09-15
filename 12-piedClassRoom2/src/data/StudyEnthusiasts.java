/*
StudyEnthusiasts: nhg ng rat dam me hc tap 
Neu bac tho san cua e den hc ma kh nhin "con ngua" nao ca, chi 
tap trung cho viec hoc -> me hc hon ca an uong, thi bac la 1 StudyEnthusiasts
neu ngua va khi den hc du co bac tho san o do, kh mang den tinh mang ma van hc 
                        => me hc hon ca mang song, thi ngua va khi la StudyEnth

neu e la 1 ng bth, nhung tham gia vao StudyEnthusiasts thi lap tuc e se 
so huu 1 method :"Hoc bo qua tat ca"

StudyEnthusiasts: la 1 hoi nhom gom nhg nguoi dam me hc hon tat ca
kh qtam b la loai j, con j, hc the nao, mien la b muon dc hc ma kh can qtam j ca
thi den day, vao day
du ngua, khi, bac tho san khac nhau ve mat sinh hc, nhung chi can ho muon 
tro thanh ng" hc kqtam j ca" thi co the tro thanh hoi vien cua clb StudyEnthusiasts

Interface: la 1 class chi co method ma th, kh qtam den props
        o day chi qtam den hc ma th, con hc ntn thi tuy b 

*/
package data;


public interface StudyEnthusiasts {
    //ai cx co the tro thanh 1 StudyEnthusiasts
    //chi can muon "hoc kqtam gi ca" thi co the tro thanh
    //ho kh qtam e hc lop nao, o dau, trg nao -> kh qtam thuoc tinh
    //neu ma co tinh tao 1 prop trong nay thi se lam sao
    //int FAN = 3; mt van hieu do la public static final int FAN = 3;
    //du la dung cach khai bao nao thi FAN van la hang so xai chung 
    //cua cac instance
    //tat ca cac prop trong interface deu se la hang so => final =>
    //phai co gtri san
    //tom lai trong interface thi kh co props nao, neu co thi prop do dung chung
    //va co san gia tri luc khoi tao
    //=> kh can pheu nx => no se dung pheu mac dinh ( pheu rong )
    //
   
    //StudyEnthusiast la clb nhg ng ham hc, ai vao day deu se hc cham chi hon
    //so vs bth, nhma hc nhu nao thi tuy moi ng nx 
    //tat ca cac method trong interface deu dc hieu la abstract method
    public double studyHard();
    
    public void showProfile();
    
    //thuc te thi 1 interface kh nen so huu 2 method
    
}
