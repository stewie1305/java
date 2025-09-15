/*
PetManagement la 1 cai hkuon dung de duc ra anh quan li danh sach thu cung
vay nen Petmanagement: se so huu 1 ds thu cung(petList) de qli 
va them 1 dong method giup xu li ds nay nhu: them, xoa, sua, sap xep, tim kiem,in
minh bo het vao day, kh bo vo main nx 
    1. in ra danh sách thú cưng
    2. sắp xếp thú cưng theo trọng lượng
    3. tìm kiếm thú cưng theo tên
        + ham nhan vao id, tra ra vi tri
        + ham nhan vao id, tra ra pet
        + ham xin id, thong bao kqua (client)
    4. update thú cưng theo id
    4. remove thú cưng theo id
    5. Thêm mới 1 con cún
    5. Thêm mới 1 con mèo
    6. save file and quit
*/
package data;

import com.sun.xml.internal.ws.wsdl.parser.InaccessibleWSDLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import data.Pet;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;
import util.Inputter;

public class PetManagement {
    //PetManagement la anh qli ds, nen phai so huu ds
    ArrayList<Pet> petList = new ArrayList<>();
    //PetManagement con luu rat nhieu method ho tro xu li petList
    //method initData(): ham nhet 2 cho, 2 meo vao petList de test code
    public void initData(){
        petList.add(new Dog("D001", "Tuan", "red", 6.5, "I <3 U"));
        petList.add(new Dog("D002", "Toan", "yellow", 2.6, "Yellow"));
        petList.add(new Cat("C001", "Tung", "Nau", 4.2, "My dieu"));
        petList.add(new Cat("C002", "Thong", "Tim", 5.2, "Thong tim"));
    }
    //method showPetList(): ham show ra ds thu cung
    public void showPetList(){
        if(petList.isEmpty()){
            System.out.println("Nothing to print");//tbao
            return;//ngung luon
        }
        //con neu co thi in
        for (Pet item : petList) {
            item.showInfor();
        }
    }
    
    //method sortPetListByWeight(): sap xep thu cung theo trong luong
    public void sortPetListByWeight(){
        //1.tao ra anh trong tai ten 'orderByWeight'
        Comparator orderByWeight = new Comparator<Pet>() {
            @Override
            public int compare(Pet t1, Pet t2) {
               return (t1.getWeight() > t2.getWeight()) ? 1 : -1;
               //return (int) (t1.getWeight() - t2.getWeight())
            }
        };
        //2.sau khi tao anh trong tai thi minh cai vao ds thong qua
        Collections.sort(petList, orderByWeight);            
    }
        //ham nhan vao id, tra ra vi tri
    public int searchPetIndexById(String keyId){
        for(int i = 0; i <= petList.size() - 1; i++){
            if(petList.get(i).getId().equals(keyId)){
                return i;
            }
                 
        }
           return -1;
    }
    //ham nhan vao id, tra ra pet
    public Pet searchPetById(String keyId){
        int pos = searchPetIndexById(keyId);// dung keyId tim vi tri
        
        return pos == - 1 ? null : petList.get(pos);//dung vi tri lay ra con pet
    }
    //ham xin id, thong bao kqua (client)
    public void searchPetById(){
        //ham di xin keyId
        //dua vao keyId tim con pet
        //tbao kqua tim kiem
        //overload vs thg o tren 
        String keyId = Inputter.getString("Input pet id u wanna find",
                                            "That field is required");
        //dua tren keyId tim con pet
        Pet pet = searchPetById(keyId);
        //tbao kqua
        if(pet == null){
            System.out.println("The pet is not exist");
        }else{
            System.out.println("The pet information");
            pet.showInfor();
        }
        
    }
    //method removePetById(): ham xin keyId, tim con pet va xoa khoi ds
    public void removePetById(){
        String keyId = Inputter.getString("Input pet id u wanna remove:",
                                            "That field is required");
        //dua tren keyId tim con pet
        Pet pet = searchPetById(keyId);
        //tbao kqua
        if(pet == null){
            System.out.println("The pet is not exist");
        }else{
            System.out.println("The pet information");
            pet.showInfor();//lay con pet tim dc show infor
            petList.remove(pet);
            System.out.println("Removing is successful");
        }
    }
    //method updatePetById():ham xin keyId, tim con pet va cap nhat thong tin 
    public void updatePetById(){
        String keyId = Inputter.getString("Input pet id u wanna update:",
                                            "That field is required");
        //dua tren keyId tim con pet
        Pet pet = searchPetById(keyId);
        //tbao kqua
        if(pet == null){
            System.out.println("The pet is not exist");
        }else{
            System.out.println("The pet information before updating:");
            pet.showInfor();//lay con pet tim dc show infor
            //tien hanh update
            System.out.println("Updating");
            //owner, color, weight
            String newOwner = Inputter.getString("Input owner: ",
                                        "That field is required!!");
            String newColor = Inputter.getString("Input color: ",
                                        "That field is required!!");
            Double newWeight = Inputter.getADouble("Input weight:",
                                "That field is between 0 and 100",0,100);
            pet.setOwner(newOwner);
            pet.setColor(newColor);
            pet.setWeight(newWeight);
            
            if(pet instanceof Dog){
                String newNecklace = Inputter.getString("Input necklace: ",
                                                "That field is required");
                ((Dog) pet).setNecklace(newNecklace);
            }else{
                String newRibbon = Inputter.getString("Input ribbon: ",
                                            "That field is required");
                ((Cat) pet).setRibbon(newRibbon);
            }
            
            System.out.println("Updating is successful");
        }
    }
    //method addNewDog(): ham them moi 1 con cun vao ds
    public void addNewDog(){
        boolean isDup = false;
        //thu thap ttin moi de tao 1 con cho
        String id;
        do{
           isDup = false;//ms vao la ch trung id cua con nao het
           id = Inputter.getString("Input your dog's id:",
                            "Your id isn't matched DXXX!!!",
                            "[Dd]\\d{3}").toUpperCase();
           Pet pet = searchPetById(id);
           isDup = pet != null;
        }while(isDup);
        String owner = Inputter.getString("Input owner: ",
                    "That field is required");
        String color = Inputter.getString("Input color: ",
                    "That field is required");
        double weight = Inputter.getADouble("Input weight",
                "That field is between 0 and 100", 0, 100);
        String necklace = Inputter.getString("Input necklace: ",
                    "That field is required");
        //tao
        Dog nDog = new Dog(id, owner, color, weight, necklace);
        petList.add(nDog);
        System.out.println("Adding successful");
    }
    
    //method addNewCat(): ham them moi 1 con meo vao ds
    public void addNewCat(){
        boolean isDup = false;
        //thu thap ttin moi de tao 1 con cho
        String id;
        do{
           isDup = false;//ms vao la ch trung id cua con nao het
           id = Inputter.getString("Input your cat's id:",
                            "Your id isn't matched DXXX!!!",
                            "[Cc]\\d{3}").toUpperCase();
           Pet pet = searchPetById(id);
           isDup = pet != null;
        }while(isDup);
        String owner = Inputter.getString("Input owner: ",
                    "That field is required");
        String color = Inputter.getString("Input color: ",
                    "That field is required");
        double weight = Inputter.getADouble("Input weight",
                "That field is between 0 and 100", 0, 100);
        String ribbon = Inputter.getString("Input ribbon: ",
                    "That field is required");
        //tao
        Cat nCat = new Cat(id, owner, color, weight, ribbon);
        petList.add(nCat);
        System.out.println("Adding successful");
    }
    
    //method doc file
    //ham nhan vao url cua file va doc du lieu
    //sau do nhet vao pet list
    public boolean loadFromFile(String url){
        File f = new File(url);//tu url tao thanh object ten la file
        try{
            //xu li doc file
            BufferedReader reader = new BufferedReader(new FileReader(f));
           String line = reader.readLine();//doc 1 dong
           while(line != null){//con doc dc dong nao thi con xu li 
                //xu li dong
                StringTokenizer st = new StringTokenizer(line,"|");
                String id = st.nextToken().trim();
                String owner = st.nextToken().trim();
                String color = st.nextToken().trim();
                double weight = Double.parseDouble(st.nextToken().trim());
                String special = st.nextToken().trim();//vi ch xac dinh dc 
                //neu cho thi special se dc hieu la necklace
                //meo thi hieu la ribbon
                Pet pet;
                if(id.matches("[Dd]\\d{3}")){
                    pet = new Dog(id, owner, color, weight, special);
                }else{
                    pet = new Cat(id, owner, color, weight, special);
                }
                petList.add(pet);
                line = reader.readLine();//doc dong tiep theo
           }
            //doc thanh cong
            return true;
        }catch(Exception e){
            System.out.println("File loi r:" + e);
            return false;
        }
    }
    //method luu file
    public boolean saveToFile(String url){
        File f = new File(url);
        try{
            //xu li file
   OutputStreamWriter writter = new OutputStreamWriter(new FileOutputStream(f));
            for (Pet pet : petList) {
                writter.write(pet.toString());
                writter.write("\n");    
            }
            writter.flush();//save roi ms tat
            return true;
        }catch(Exception e){
            System.out.println("Luu file bi loi r" + e);
            return false;
        }
    }
}
    
    
        
        
        

