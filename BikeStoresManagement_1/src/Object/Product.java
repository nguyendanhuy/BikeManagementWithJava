/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Object;

/**
 *
 * @author Dan Huy
 */
public class Product implements Comparable<Product>{

    private String Name, brandId, categoryId,Id;
    private int modelYear;
    private double listPrice;

    public Product() {
        Id="";
        Name="";
        brandId="";
        categoryId="";
        modelYear=0;
        listPrice=0.0;
    }

    public Product(String Id, String Name, String brandId, String categoryId, int modelYear, double listPrice) {
        this.Id = Id;
        this.Name = Name;
        this.brandId = brandId;
        this.categoryId = categoryId;
        this.modelYear = modelYear;
        this.listPrice = listPrice;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getBrandId() {
        return brandId;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getId() {
        return Id;
    }

    public void setId(String Id) {
        this.Id = Id;
    }

    public int getModelYear() {
        return modelYear;
    }

    public void setModelYear(int modelYear) {
        this.modelYear = modelYear;
    }

    public double getListPrice() {
        return listPrice;
    }

    public void setListPrice(double listPrice) {
        this.listPrice = listPrice;
    }

    @Override
    public int compareTo(Product o) {
        return 1;
    }

    @Override
    public String toString() {
        return String.format("│Id: %s│ Name: %s│ BrandID: %s│ CategoryID: %s│ ModelYear: %d│ listPrice: %.02f│", Id,Name,brandId.toUpperCase(),categoryId.toUpperCase(),modelYear, listPrice);
    }
    
   
   
}
