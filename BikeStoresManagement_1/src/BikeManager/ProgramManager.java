/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BikeManager;

import Object.Brand;
import Object.Product;
import Tools.ValidationUtil;
import Tools.inputHelper;
import com.oracle.jrockit.jfr.Producer;
import java.time.Year;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
/**
 *
 * @author Dan Huy
 */
public class ProgramManager {
    CategoryManager categoryManeger=new CategoryManager();
    BrandManager brandManager=new BrandManager();
    ProductManager productManager=new ProductManager();
    private static Scanner sc=new Scanner(System.in);
    public static final String RESET = "\u001B[0m";   
    public static final String RED = "\u001B[31m";   
    public static final String GREEN = "\u001B[32m"; 
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    
    public ProgramManager() {
        productManager.loadForFile();
    }
    
    
    public void createAProduct(){
        while(true){
        String Name="(not entered)";
        String brandId="(not entered)";
        String categoryId="(not entered)";
        String YEAR="(not entered)";
        String PRICE="(not entered)";
        clearScreen();
        printTable(Name.toUpperCase(), brandId.toUpperCase(), categoryId.toUpperCase(), YEAR, PRICE);
        String id;
        id=productManager.generateUniqueId();
        System.out.println(CYAN+"Type information for product or type 'x' to stop."+RESET);
        System.out.printf("Input resources for %s\n",id);       
        //input Bike Name
        System.out.print("Input bike name: ");
        Name= inputHelper.getNonEmptyString();
        if(Name.equalsIgnoreCase("x")){
            System.out.println("Stopped adding product.");
            break;
        }
        clearScreen();
        printTable(Name.toUpperCase(), brandId.toUpperCase(), categoryId.toUpperCase(), YEAR, PRICE);
        //input BrandID
//        System.out.println("+List of valid brand ID:");
//        brandManager.loadForFile();
//        brandManager.allBrandId();
        System.out.print("☛Input BrandID (e.g.,B001,002,...): ");
        do{
            brandId= inputHelper.getRightValue("[Bb]\\d+");
            if(!brandManager.validateBrandId(brandId)){
                System.err.print("⚠ Brand Id doesn't exist, please input valid one: ");
            }else break;
        }while(true);
        if(brandId.equalsIgnoreCase("x")){
            System.out.println("Stopped adding product.");
            break;
        } 
        clearScreen();
        printTable(Name.toUpperCase(), brandId.toUpperCase(), categoryId.toUpperCase(), YEAR, PRICE);
        //input CategotyID
//        System.out.println("+List of valid category ID:");
//        categoryManeger.loadForFile();
//        categoryManeger.allCategoryId();
        System.out.print("☛Input category ID (e.g.,C001,002,...): ");
        do{
            categoryId=inputHelper.getRightValue("[Cc]\\d++");
            if(!categoryManeger.validateCategoryId(categoryId)){
                System.err.print("⚠ Category Id doesnt exist, please input valid one: ");}
            else break;
            }while(true);
        if(categoryId.equalsIgnoreCase("x")){
        System.out.println("Stopped adding product.");
        break;
        }
        clearScreen();
        printTable(Name.toUpperCase(), brandId.toUpperCase(), categoryId.toUpperCase(), YEAR, PRICE);
        //input Year
        int year;
        System.out.printf("☛Input year (1990-%d): ",Year.now().getValue());
        int currentYear=Year.now().getValue();
            year=new inputHelper().getIntChoice(1990,currentYear);
        
         if(year==-1){
                System.out.println("Stopped adding product.");
                break;
            }
        clearScreen();
        printTable(Name.toUpperCase(), brandId.toUpperCase(), categoryId.toUpperCase(), Integer.toString(year), PRICE); 
        //input listPrice
        double listPrice;
        System.out.print("☛Input price(>=0): ");
        do{
            listPrice= inputHelper.getDouble();
            if(!ValidationUtil.getValidatePrice(listPrice)){
                System.err.print("Please input value that >=0:  ");
            }else break;
        }while(true);
        if(listPrice==0.2){
                System.out.println("Stopped adding product.");
                break;
            }
        clearScreen();
        printTable(Name.toUpperCase(), brandId.toUpperCase(), categoryId.toUpperCase(), Integer.toString(year), Double.toString(listPrice));
        
        Product product=new Product( id, Name, brandId, categoryId, year, listPrice);
        
        productManager.add(product);
        System.out.println(YELLOW+"★ Product create successfully."+RESET);
    }
    }
    public void searchProductByName(){
        ArrayList<Product> Result=new ArrayList<Product>();
        System.out.print(GREEN+"1. Search by ID.\n"
                + GREEN+"2. Search by Name.\n");
        System.out.print(YELLOW+"☛Input choice: "+RESET);
        int userChoice=inputHelper.getIntChoice(1, 2);
        if(userChoice==1){
             System.out.print("☛Enter the Id or part of Id to search: ");
             String findData=inputHelper.getNonEmptyString();
             Result.addAll(productManager.getProductById(findData));
             
        }else{
        System.out.print("☛Enter the name or part of name to search: ");
        String findData=inputHelper.getNonEmptyString();
        Result.addAll(productManager.getProductByName(findData));
        }
        if(Result.isEmpty()){
            System.out.println("⚠ Have no any product");
        }
        else {
            System.out.println(YELLOW+"┌─────────────────────────★List product★───────────────────────────┐"+RESET);
            System.out.println("");
            for(Product x:Result){
                System.out.println(x.toString());
                System.out.println("");
        }
            System.out.println(YELLOW+"└─────────────────────────────────────────────────────────────┘"+RESET);
        }
        }
    public void updateProductInformation(){
        Set<Integer> result=new HashSet<>();
            System.out.print("Enter product ID to update: ");
            String Id=inputHelper.getRightValueForCode("[Pp]\\d{4}").toUpperCase();
            Product updateProduct=productManager.findProductById(Id);
            if(updateProduct==null){
                System.out.println("⚠ Product doesn't exits.");
                System.out.print("Do you want to create a new one ?(y/n): ");
                String answer=sc.nextLine();
                if(answer.equalsIgnoreCase("y")){
                    this.createAProduct();
                    return;
                }else
                 return;          
            }
            
            do{
                 System.out.print("─────★Update field★──────\n"
                    + "1. Name\n"
                    + "2. BrandID\n"
                    + "3. CategoryID\n"
                    + "4. Year\n"
                    + "5. Price\n");
            System.out.print("☛Enter fields you want to update. Fomat (1, 2, 1-5): ");
            String choice=inputHelper.getNonEmptyString();
            result.addAll(loopSet(choice, 5));
            if(result.isEmpty()){
                System.out.println("⚠ Input out of range or wrong format! Please input again.");
            }else{
                break;
            }
            }while(true);
             System.out.println("*Leave field blank to keep current value*");
            for(Integer x:result){
                switch(x){
                    case 1:
            //input new name     
            System.out.print("☛Input new name: ");
            String newName=sc.nextLine().trim();
            if(!newName.isEmpty())updateProduct.setName(newName);
            break;
                    case 2:
                //input new brandId   
            do{
            System.out.print("☛Input new BrandID (e.g.,B001,002...): ");
            String newBrand=sc.nextLine().trim();
            if(!newBrand.isEmpty() && brandManager.validateBrandId(newBrand)){
                updateProduct.setBrandId(newBrand);
                break;
            }else if(newBrand.isEmpty()){
                break;
            }else System.err.println("⚠ Input invalid, please input again!");
            }while(true);
            
            break;
                    case 3:
                //input categoryID
            do{
                System.out.print("☛Input new CategoryID (e.g.,C001,002,...): ");
                String newCategory=sc.nextLine().trim();
            if(!newCategory.isEmpty() && categoryManeger.validateCategoryId(newCategory)){
                updateProduct.setCategoryId(newCategory);
                break;
            }else if(newCategory.isEmpty()){
                break;
            }else System.err.println("⚠ Input invalid, please input again!");         
            }while(true); 
            
            break;
                    case 4:
                 //input new Year
            do{
                try{
                System.out.print("☛Input new model year (1990-2024): ");
                String newYear=sc.nextLine().trim();
                
                if(!newYear.isEmpty() && ValidationUtil.validateYear(Integer.parseInt(newYear))){
                    updateProduct.setModelYear(Integer.parseInt(newYear));
                   break;
            }
                else if(newYear.isEmpty()){
                    break;
                }
            else System.err.printf("⚠ Input invalid, year must be >=1990 and <=%d.\n",Year.now().getValue());
                }catch(NumberFormatException e){
                    System.err.println("⚠ Invalid input, please input a number!.");
                }
            }while(true);
            
            break;
                    case 5:
                //input new price
            do{
                try{
                System.out.print("☛Input new list price(>=0): ");
                String newPrice=sc.nextLine().trim();
                if(!newPrice.isEmpty() && ValidationUtil.getValidatePrice(Double.parseDouble(newPrice))){
                    updateProduct.setListPrice(Double.parseDouble(newPrice));
                    break;
                }else if(newPrice.isEmpty()){
                    break;
                }else System.err.println("⚠ Input invalid, please input number >=0");}
                
                catch(NumberFormatException e){
                    System.err.println("⚠ Invalid input, please input a number!.");
                }
            }while(true);
            
            break;
                }
            }
            System.out.println(YELLOW+"★ Product updated successfully!"+RESET);
    }
    public void printListForFile(){
        brandManager.loadForFile();
        categoryManeger.loadForFile();
            System.out.printf("┌───────────────────────"+YELLOW+"✦Product List✦"+RESET+"────────────────────────────┐\n"+
            "│%-15s│ %-15s│ %-15s│ %-15s│ %-15s│ %-10s│\n"+
                              "└────────────────────────────────────────────────────────────┘\n",               
                    "ID","NAME","BRAND","CATEGORY","YEAR","PRICE");
            ArrayList<Product> sortProducts=new ArrayList<Product>();
            sortProducts.addAll(productManager);
            sortProducts=productManager.sortProduct(sortProducts);
            for(Product x:sortProducts){
                String brandName=brandManager.getBrandName(x.getBrandId());
                String categoryName=categoryManeger.getCatagoryName(x.getCategoryId());
                
                System.out.printf("│%-15s│ %-15s│ %-15s│ %-15s│ %-15d│ %-10.2f│\n",
                x.getId(),
                x.getName(),
                brandName,
                categoryName,
                x.getModelYear(),
                x.getListPrice());
            }
            System.out.println("└────────────────────────────────────────────────────────────┘\n");
    }
    public void deletedProduct(){
            System.out.print("☛Input productID to delete: ");
            String deletedId=inputHelper.getRightValueForCode("[Pp]\\d{4}").toUpperCase();
            Product x=productManager.findProductById(deletedId);
            if(x==null){
                System.out.println("⚠ Product doesn't exist!");
                return;
            }else
            System.out.print("Are you sure you want to delete this product? (y/n): ");
            String confirmation=sc.nextLine().trim();
            if(confirmation.equalsIgnoreCase("y")){
                productManager.remove(x);
                System.out.println(YELLOW+"Remove successfully!"+RESET);   
            }else System.out.println(RED+"Remove canceled."+RESET);
        }
    public void saveToFile(){
            productManager.saveToFile();
    }
    public boolean isEmpty(){
        if(productManager.isEmpty()){
            return true;
        }else return false;
    }
    public Set<Integer> loopSet(String input, int maxFieldCount){
        Set<Integer> result=new HashSet<>();
        String[] parts=input.split(",\\s*");
        try{for(String x:parts){
            if (x.contains("-")){
                String[] range=x.split("-");
                int Start=Integer.parseInt(range[0].trim());
                int end=Integer.parseInt(range[1].trim());
                for(int i=Start;i<=end;i++){
                    if(i>=1 && i<=maxFieldCount){
                        result.add(i);
                    }else {
                        result.clear();
                        return result;
                    }
                }
            }else{
                int num=Integer.parseInt(x.trim());
                if(num>=1 && num<=maxFieldCount){
                    result.add(num);
                }else {
                    result.clear();
                    return result;
                }
                    
            }
        }
        return result;
        }catch(NumberFormatException e){
            result.clear();
            return result;
        }
    }
    private void printTable(String Name, String BrandID, String CategoryID, String Year, String Price) {
    System.out.println("+────────────+──────────────+");
    System.out.println("|★Attribute         | Value                 |");
    System.out.println("+────────────+──────────────+");
    System.out.printf("| ✦Name             | %-21s |\n", Name);
    System.out.printf("| ✦BrandID          | %-21s |\n", BrandID);
    System.out.printf("| ✦CategoryID       | %-21s |\n", CategoryID);
    System.out.printf("| ✦ModelYear        | %-21s |\n", Year);
    System.out.printf("| ✦Price            | %-21s |\n", Price);
    System.out.println("+────────────+──────────────+");
}
    private void clearScreen() {
    for (int i = 0; i < 100; i++) {
        System.out.println();
    }
}
    public void deletedProduct1(){
        List<String> result =new ArrayList<>();
        String deletedProducts;
        System.out.println(YELLOW+"*If you want to review products, type x to see the list product.*"+RESET);
        do{
        System.out.print("☛Input productID or a string of Id to delete: ");
        deletedProducts=inputHelper.getNonEmptyString();
        if(deletedProducts.equalsIgnoreCase("x")){
        printListForFile();
        }else break;
        
        }while(true);
        result.addAll(deletedLoop(deletedProducts));
        if(!result.isEmpty()){
        System.out.print("Are you sure you want to delete "+result+" (y/n): ");
        String confirmation=sc.nextLine().trim();
        if(confirmation.equalsIgnoreCase("y")){
            for(String x:result){
            if(productManager.removeIf(Product->Product.getId().equalsIgnoreCase(x))){
                System.out.printf(CYAN+"Remove %s successfully.\n"+RESET,x);
            }else{
                System.out.printf(RED+"%s dosen't exist.\n"+RESET,x);
            }
        }
        }else if(confirmation.equalsIgnoreCase("n")){
            System.out.println("Deleted canceled");
        }     
        }
    }
    public List<String> deletedLoop(String input){
        List<String> result =new ArrayList<>();
        String[] part=input.split("[\\W]+");
        for(String x:part){
            if(ValidationUtil.validateId(x.trim())){
            result.add(x.trim().toUpperCase()); 
            }
            else{
                System.out.printf("%s doesnt match code fomat (e.g.P0001,0002,...).\n",x);
            }       
        }
        return result;
    }

    }

    


