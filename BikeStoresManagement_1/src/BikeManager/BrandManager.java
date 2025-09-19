/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BikeManager;

import Object.Brand;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


/**
 *
 * @author Dan Huy
 */
public class BrandManager extends ArrayList<Brand>{

//    public BrandManager() {
//        this=(BrandManager) loadForFile();
//    }
    public void loadForFile(){
        if(!this.isEmpty()){
        this.clear();
        }
        try(FileReader fr=new FileReader("src/data/Brand.txt");
            BufferedReader br= new BufferedReader(fr);){
            String Line;
            while ((Line=br.readLine())!= null){
                String[] data = Line.split(",\\s+");
                if(data.length==3){
                Brand brand = new Brand(
                        data[0],//input BrandiD
                        data[1],//input Publisher
                        data[2]);//inout Location
                this.add(brand);
                }
            }
            br.close();
            fr.close();
            
    }
        catch(IOException e){
            e.printStackTrace();
        }
    }
    public boolean validateBrandId(String Id){
//        BrandManager BM=new BrandManager();
        this.loadForFile();
        for(Brand brand:this){
            if (brand.getBrandID().equals(Id.toUpperCase())){
                return true;
            }
        }
        return false;
    }
    public String getBrandName(String ID){
        for(Brand x:this){
            if(x.getBrandID().equals(ID.toUpperCase())){
                return x.getPublisher();
            }
        }return null;
    }
//    public void allBrandId(){
//        for(Brand x:this){
//            System.out.println("-"+ x.getBrandID());
//        }
//    }
    
}
