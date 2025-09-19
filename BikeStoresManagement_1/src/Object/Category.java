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
public class Category {
    private String categoryId,Type;

    public Category() {
        categoryId="";
        Type="";
    }

    public Category(String categoryId, String Type) {
        this.categoryId = categoryId;
        this.Type = Type;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }

    @Override
    public String toString() {
        return String.format("%s, %s", categoryId,Type);
    }
    
}
