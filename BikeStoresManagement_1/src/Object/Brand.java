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
public class Brand {
    private String brandId, Publisher, Location;

    public Brand() {
        brandId="";
        Publisher="";
        Location="";
    }

    public Brand(String brandId, String Publisher, String Location) {
        this.brandId = brandId;
        this.Publisher = Publisher;
        this.Location = Location;
    }

    public String getBrandID() {
        return brandId;
    }

    public void setBrandID(String brandID) {
        this.brandId = brandID;
    }

    public String getPublisher() {
        return Publisher;
    }

    public void setPublisher(String Publisher) {
        this.Publisher = Publisher;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String Location) {
        this.Location = Location;
    }

    @Override
    public String toString() {
        return String.format("%s, %s, %s", brandId,Publisher,Location);
    }
 
   
    
    
}
