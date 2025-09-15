
package data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;
import util.Inputter;

/*
CarList: la anh quan li danh sach cac chiec xe(carList)
anh quan li cac chiec xe co:
+ ds cac chiec xe
+ anh qli cac Brand: thi anh lai co ds cac Brand
 */
public class CarList {
    //ds cac chiec xe ma anh quan li
    ArrayList<Cars> carList = new ArrayList<>();
    BrandList brandList;
    //constructor

    public CarList(BrandList brandList) {
        this.brandList = brandList;
    }
    
    //ham doc file
    public boolean loadFromFile(String url){
        File f = new File(url);
        try{
            //xu li file
            BufferedReader reader = new BufferedReader(new FileReader(f));
            String line = reader.readLine();
            while(line != null){
                //xu li dong
                StringTokenizer st = new StringTokenizer(line,",");
                String carId = st.nextToken().trim();
                String brandId = st.nextToken().trim();
                String color = st.nextToken().trim();
                String fid = st.nextToken().trim();
                String eid = st.nextToken().trim();
                //dung brandId tim brand thi ms tao dc
                int pos = brandList.searchId(brandId);
                Brand brand = brandList.brandList.get(pos);
                //tao
                Cars nCar = new Cars(carId, brand, color, fid, eid);
                carList.add(nCar);
                line = reader.readLine();   
            }
            //xong thi
            return true;
        }catch(Exception e){
            System.out.println("Car file err: " + e);
            return false;
        }
    }
    
    //ham in
    public void listCars(){
        if(carList.isEmpty()){
            System.out.println("Car List has nothing to print");
        }
        //neu co
        Collections.sort(carList);
        System.out.println("___CarList___");
        for (Cars cars : carList) {
            System.out.println(cars.screenString());
        }
    }
    //ham tim
    public int searchID(String keyId){
        for(int i = 0; i <= carList.size() - 1; i++){
            if(carList.get(i).getCarID().equals(keyId)){
                return i;
            }
        }
        return -1;
    }
    public int searchFrame(String keyFrame){
        for(int i = 0; i <= carList.size() - 1; i++){
            if(carList.get(i).getFrameID().equals(keyFrame)){
                return i;
            }
        }
        return -1;
    }
    public int searchEngine(String keyEngine){
        for(int i = 0; i <= carList.size() - 1; i++){
            if(carList.get(i).getEngineID().equals(keyEngine)){
                return i;
            }
        }
        return -1;
    }
    
    //them 1 chiec xe
    public void addCar(){
        //thu thap linh kien
        //id cam trung
        boolean isDup = false;
        String carId;
        do{
           isDup = false;//reset niem tin, tin rang ch bi trung
           carId = Inputter.getString("Input carId:",
                        "That field is required!!");
           int pos = searchID(carId);//searchID la cua carList
           if(pos != -1){//tim dc => bi trung
               System.out.println("Car id has been used!!");
               isDup = true;
           }
           
        }while(isDup);//con trung thi con phai nhap lai
        
        //nhap brand
        Brand brand = brandList.getUserChoice();//hien thi menu de chon brand
        //nhap color
        String color = Inputter.getString("Input color",
                                "That field is required!!");
        //nhap FrameId cam trung va theo format
        String frameId;
        do{
           isDup = false;//reset niem tin, tin rang ch bi trung
           frameId = Inputter.getString("Input frameId:",
                        "That frameId must be match F000000","F\\d{5}");
           int pos = searchFrame(frameId);//searchFrame la cua carList
           if(pos != -1){//tim dc => bi trung
               System.out.println("FrameId has been used!!");
               isDup = true;
           }
           
        }while(isDup);//con trung thi con phai nhap lai
        //nhap EngineId cam trung va theo format
         String engineId;
        do{
           isDup = false;//reset niem tin, tin rang ch bi trung
           engineId = Inputter.getString("Input engineId:",
                        "That engineId must be match E000000","E\\d{5}");
           int pos = searchEngine(engineId);//searchFrame la cua carList
           if(pos != -1){//tim dc => bi trung
               System.out.println("engineId has been used!!");
               isDup = true;
           }
           
        }while(isDup);//con trung thi con phai nhap lai
        
        //tao
        Cars nCar = new Cars(carId, brand, color, frameId, engineId);
        carList.add(nCar);
        System.out.println("Car adding successful");
    }
    
    //ham in ds xe tim dc dua tren 1 phan cua ten cua dong xe
    public void printBasedBrandName(){
        String key = Inputter.getString("Input a part of brandName:",
                            "That field is required!!");
        //duyet het ds cac chiec xe
        //chiec nao ma co brand co ten chua key thi lum
        int count = 0;
        for (Cars cars : carList) {
            if(cars.getBrand().getBrandName().contains(key)){
                System.out.println(cars.screenString());
                count++;
            }
        }
        if(count == 0){
            System.out.println("No car is detected!");
        }
    }
    
    //ham xoa 
    public boolean removeCar(){
        String keyId = Inputter.getString("Input carId u wanna remove",
                    "That field is required!!");
        //tu keyId tim vi tri
        //tu vi tri lay ra Car
        int pos = searchID(keyId);
        Cars car = pos == -1 ? null : carList.get(pos);
        if(car == null){
            System.out.println("Not found");
            return false;
        }else{
            System.out.println("Car information before removing");
            System.out.println(car.screenString());
            carList.remove(pos);
            System.out.println("Car removing is successful");
            return true;
        }
       
    }
    
    //ham update
    public boolean updateCar(){
        String keyId = Inputter.getString("Input carId u wanna update",
                    "That field is required!!");
        //tu keyId tim vi tri
        //tu vi tri lay ra Car
        int pos = searchID(keyId);
        Cars car = pos == -1 ? null : carList.get(pos);
        if(car == null){
            System.out.println("Not found");
            return false;
        }else{
            System.out.println("Car information before updating");
            System.out.println(car.screenString());
            //thu thap ttin moi cho Brand, color,frameId,engineId
            System.out.println("Updating...");
            //nhap brand
            boolean isDup = false;
        Brand brand = brandList.getUserChoice();//hien thi menu de chon brand
        //nhap color
        String color = Inputter.getString("Input color",
                                "That field is required!!");
        //nhap FrameId cam trung va theo format
        String frameId;
        do{
           isDup = false;//reset niem tin, tin rang ch bi trung
           frameId = Inputter.getString("Input frameId:",
                        "That frameId must be match F000000","F\\d{5}");
            pos = searchFrame(frameId);//searchFrame la cua carList
           if(pos != -1){//tim dc => bi trung
               System.out.println("FrameId has been used!!");
               isDup = true;
           }
           
        }while(isDup);//con trung thi con phai nhap lai
        //nhap EngineId cam trung va theo format
         String engineId;
        do{
           isDup = false;//reset niem tin, tin rang ch bi trung
           engineId = Inputter.getString("Input engineId:",
                        "That engineId must be match E000000","E\\d{5}");
            pos = searchEngine(engineId);//searchFrame la cua carList
           if(pos != -1){//tim dc => bi trung
               System.out.println("engineId has been used!!");
               isDup = true;
           }
           
        }while(isDup);//con trung thi con phai nhap lai
        //set
            car.setBrand(brand);
            car.setColor(color);
            car.setFrameID(frameId);
            car.setEngineID(engineId);
            System.out.println("Car updating successful");
            return true;
        }
       
    }
    //save to file
    public boolean saveToFile(String url){
        File f = new File(url);
        try{
            //xu li file
            OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(f));
            for (Cars cars : carList) {
                writer.write(cars.toString());
                writer.write("\n");
            }            
            writer.flush();
            //xong thi
            return true;
            
        }catch(Exception e){
            System.out.println("Save car file error: ");
            return false;
        }       
    }
    
    
    
}
