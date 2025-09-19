/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Tools;

import java.time.Year;

public class ValidationUtil {
    
    
    public static boolean getValidatePrice(double input){
        if(input>=0){
            return true;
        }return false;
    }
    public static boolean validateYear(int year) {
        return year >= 1990 && year <= 2024;
    }
    public static boolean validateId(String id){
        if(id.matches("[Pp]\\d{4}")){
        return true;
        }
        else return false;
    }
}
