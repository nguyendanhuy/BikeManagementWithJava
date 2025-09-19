/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BikeManager;

import Object.Category;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


/**
 *
 * @author Dan Huy
 */
public class CategoryManager extends ArrayList<Category>{
    
    public void loadForFile(){
        if(!this.isEmpty())
        {
        this.clear();}
        try(FileReader fr=new FileReader("src/data/Category.txt");
            BufferedReader br= new BufferedReader(fr);)
        {
            
            String Line;
            while ((Line=br.readLine())!= null){
                String[] temp=Line.split(",\\s+");
                Category category=new Category(
                        temp[0],//input categoryID
                        temp[1]);//input categoryName   
                this.add(category);                
            }
            
            br.close();
            fr.close();
            
    }
        catch(IOException e){
            e.printStackTrace();
        }
    }
    public boolean validateCategoryId(String Id){
//        CategoryManager CM=new CategoryManager();
        this.loadForFile();
        for(Category category:this){
            if (category.getCategoryId().equals(Id.toUpperCase())){
                return true;
            }
        }
        return false;
    }
    public String getCatagoryName(String Id){
        for(Category x:this){
            if(x.getCategoryId().equals(Id.toUpperCase())){
                return x.getType();
            }
        }
        return null;
}
//    public void allCategoryId(){
//        for(Category ct:this){
//            System.out.println("-"+ct.getCategoryId());
//        }
//    }
    }
