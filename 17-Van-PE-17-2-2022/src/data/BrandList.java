
package data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;
import ui.Menu;
import util.Inputter;

/*
tu duy 1: BrandList la anh qli ds cac brand
tu duy 2: branList la ds cac brand
 */
public class BrandList {
    //ds cac brand can qli
    ArrayList<Brand> brandList = new ArrayList<>();
    //nhung method ho tro xu li ds
    public boolean loadFromFile(String url){
        File f = new File(url);
        try{
           //xu li file
            BufferedReader reader = new BufferedReader(new FileReader(f));
            String line = reader.readLine();
            while(line != null){//con dong thi con xu li
                //xu li dong
                StringTokenizer st = new StringTokenizer(line, ",");
                String id = st.nextToken().trim();
                String name = st.nextToken().trim();
                String str = st.nextToken().trim();//str la sound:price
                //hash tage 2: bam bang ':'
                st = new StringTokenizer(str,":");
                String sound = st.nextToken().trim();
                double price = Double.parseDouble(st.nextToken().trim());
                //thu thap ttin cua hang thi tao
                Brand nBrand = new Brand(id, name, sound, price);
                brandList.add(nBrand);
                line = reader.readLine();//doc dong tiep theo  
            }
           //thanh cong thi
           return true;
        }catch(Exception e){
            System.out.println("Brand file error: " + e);
            return false;
        }
    }
    
    //ham in
    public void listBrands(){
        if(brandList.isEmpty()){
            System.out.println("Brand list has nothing to print");
            return;
        }
        System.out.println("___BrandList___");
        for (Brand brand : brandList) {
            System.out.println(brand);//.toString;
        }
    }
    //ham tim
    public int searchId (String keyId){
        for(int i = 0; i <= brandList.size() - 1; i++){
            if(brandList.get(i).getBrandId().equals(keyId)){
                return i;
            }
        }
        return -1;
    }
    
    //ham them
    public void addBrand(){
        //thu thap du lieu tu nguoi dung trc khi duc
        //id cam trung
        boolean isDup = false;
        String id;
        do{
            isDup = false;//reset niem tin, tin rang no kh trung
            id = Inputter.getString("Input brand id:",
                                "That field is required!!");//nhap id muon xai
            //xem thu id co ng dung ch
             int pos = searchId(id);//tim dc thi se != -1 => bi trung
             if(pos != -1){
                 isDup = true;
                 System.out.println("Brand id has been used");
             }
        }while(isDup);//con trung la con lap lai
        //nhap name, sound,price
        String name = Inputter.getString("Input brand name:",
                            "That field is required!!");
        String sound = Inputter.getString("Input sound brand",
                            "That field is required!!");
        double price = Inputter.getADouble("Input price:",
                "Price must to positive real number",1,Math.pow(2,53) - 1);
        //lay nhg j thu dc tao brand
        Brand nBrand = new Brand(id, name, sound, price);
        brandList.add(nBrand);
        System.out.println("Brand adding successful");
    }
    
    //ham update
    public void updateBrand(){
        //xin id can update
        String keyId = Inputter.getString("Input brand id u wanna update",
                                "That field is required!!");
        
        //dung id tim brand can update
        int pos = searchId(keyId);//tim ra vi tri
        Brand brand = pos == -1 ? null : brandList.get(pos);
        //neu kh co thi th, co thi update
        if(brand == null){
            System.out.println("Not found");
        }else{
            System.out.println("Brand information before updating");
            System.out.println(brand);//toString
            System.out.println("Updating...");
            //thu thap thong tin moi name, sound, price
            String name = Inputter.getString("Input new brand name:",
                            "That field is required!!");
            String sound = Inputter.getString("Input new sound brand",
                            "That field is required!!");
            double price = Inputter.getADouble("Input new price:",
                "Price must to positive real number",1,Math.pow(2,53) - 1);
            
            //set
            brand.setBrandName(name);
            brand.setSoundBrand(sound);
            brand.setPrice(price);
            //tbao
            System.out.println("Brand updating is successful");
        }
        
    }
    
    //ham hien thi menu danh sach cac brandList de ng dung chon lua
    public Brand getUserChoice(){
        Menu menuBrand = new Menu("<---BrandListMenu---<3");
        return menuBrand.ref_getChoice(brandList);
    }
    //ham search
    public void searchBrand(){
        //xin id can update
        String keyId = Inputter.getString("Input brand id u wanna search",
                                "That field is required!!");
        
        //dung id tim brand can search
        int pos = searchId(keyId);//tim ra vi tri
        Brand brand = pos == -1 ? null : brandList.get(pos);
        //neu kh co thi th, co thi in ra
        if(brand == null){
            System.out.println("Not found");
        }else{
            System.out.println("Brand");
            System.out.println(brand);//toString
            
        }
    }
    
    //save to file
    public boolean saveToFile(String url){
        File f = new File(url);
        try{
            //xu li file
            OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(f));
            for (Brand brand : brandList) {
                writer.write(brand.toString());
                writer.write("\n");
            }
            writer.flush();
            //xong thi
            return true;
            
        }catch(Exception e){
            System.out.println("Save brand file error: ");
            return false;
        }       
    }
}
