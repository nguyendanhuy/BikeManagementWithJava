/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BikeManager;

import Object.Product;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;


/**
 *
 * @author Dan Huy
 */
public class ProductManager extends ArrayList<Product>{
    BrandManager BM=new BrandManager();
    CategoryManager CM=new CategoryManager();
    
    public void loadForFile(){
        if(!this.isEmpty())
        {
        this.clear();}
        try(FileReader fr=new FileReader("src/data/Product.txt");
            BufferedReader br= new BufferedReader(fr);)
        {
            String Line;
            while ((Line=br.readLine())!= null){
                String[] data = Line.split(",\\s+");
                if(data.length==6){
                Product product = new Product(
                        data[0], // id
                        data[1], // name
                        data[2], // brandId
                        data[3], // categoryId
                        Integer.parseInt(data[4]), // modelYear
                        Double.parseDouble(data[5]) // listPrice
                );
                this.add(product);
                }
            }
            
            br.close();
            fr.close();
            
    }
        catch(IOException e){
            System.out.println("File error");
            e.printStackTrace();
        }
    }
    
    public void saveToFile(){
       try(FileWriter fw=new FileWriter("src/data/Product.txt");
           PrintWriter pw=new PrintWriter(fw);){
           for(Product product:this){
               pw.println(product.getId().toUpperCase()+", " + product.getName()+", "+product.getBrandId().toUpperCase()+", "+
                product.getCategoryId().toUpperCase()+", "+product.getModelYear()+", "+product.getListPrice());
               
           }
           pw.close();
           fw.close();
           
       }catch(IOException e){
           System.out.println("File error");
           e.printStackTrace();
       }
    }
    
    public String generateUniqueId(){
        if(this.isEmpty()){
            return "P0001";
        }
        int max=0;
        for(Product x:this){
            if(Integer.parseInt(x.getId().substring(1))>max){
                max=Integer.parseInt(x.getId().substring(1));
            }
            
        }
        int Id=max+1;
        return String.format("P%04d", Id);
    }
    
    public void addProduct(Product x){
        this.add(x);
    }  
    public ArrayList<Product> getProductById(String input){
        ArrayList<Product> result=new ArrayList<Product>();
        for(Product x:this){
            if(x.getId().contains(input.toUpperCase())){
            result.add(x);
        }
        }
        if (result.isEmpty()){
            return result;
        }
        result.sort(Comparator.comparingInt(Product::getModelYear));
        return result;
    }
    
    public ArrayList<Product> getProductByName(String input){
        ArrayList<Product> result=new ArrayList<Product>();
        for(Product x:this){
            if(x.getName().toLowerCase().contains(input.toLowerCase())){
            result.add(x);
        }
        }
        if (result.isEmpty()){
            return result;
        }
        result.sort(Comparator.comparingInt(Product::getModelYear));
        return result;
    }
    public Product findProductById(String Id){
       Id.toUpperCase();
       for(Product x:this){
           if(x.getId().equalsIgnoreCase(Id)){
               return x;
           }
       }return null;
    }
    public ArrayList<Product> sortProduct(ArrayList<Product> sort){
       sort.sort(Comparator.comparingDouble(Product::getListPrice).reversed()
       .thenComparing(Product::getName));
        return sort;
    }
}
