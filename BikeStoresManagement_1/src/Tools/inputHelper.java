/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Tools;

import java.util.Scanner;

/**
 *
 * @author Dan Huy
 */
public class inputHelper {
    public static final String RESET = "\u001B[0m";   
    public static final String RED = "\u001B[31m";   
    public static final String GREEN = "\u001B[32m"; 
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    private static Scanner sc= new Scanner(System.in);
    public static int getInt(){
        do{
            try{
                String Temp=sc.nextLine().trim();
                if(Temp.equalsIgnoreCase("x")){
                    return -1;
                }
                return Integer.parseInt(Temp);
            }catch (NumberFormatException e){
                System.err.print("⚠ Invalid input, please enter a number: ");
            }
        }
           while(true); 
    }
    public static int getIntChoice(int a,int b){
       do{
           int input=getInt();
           if(input==-1){
               return -1;
           }
           
           if(input>=a && input<=b){
               return input;
           }else
               System.err.printf("⚠ Input not valid, please input choice between %d and %d: ",a,b);
       }while (true);
    }
    public static double getDouble(){
            do{
                try{
                    String temp=sc.nextLine().trim();
                    if(temp.equalsIgnoreCase("x")){
                        return 0.2;
                    }
                    return Double.parseDouble(temp);
                    
                }catch(NumberFormatException e){
                    System.err.print("⚠ Invalid input, please input valid number: ");
                }
            }
            while(true);
}
    public static String getNonEmptyString(){
        do{
            String input=sc.nextLine().trim();
            if(input.isEmpty()){
                System.err.printf("⚠ Empty string, please enter a non-empty one: ");
            }else return input;
        }while(true);
    }
    
    public static String getRightValue(String formal){
        do {
            String input=getNonEmptyString();
            if(input.equalsIgnoreCase("x")){
               return "x";
            }
            if(input.matches(formal)){
                return input;
            }else 
                System.err.printf("⚠ Invalid input, please input a valid one(e.g.,%s001,002,...):  ",formal.substring(1, 2));
        }while(true);
    }
public static int getIntChoiceForMenu(int a,int b){
    int wrongTimes=0;
       do{
           int input=getInt();   
           if(input>=a && input<=b){
               return input;
           }else{
               System.err.printf("⚠ Invalid input, please input choice between %d and %d: \n",a,b);
           wrongTimes++;
           
           System.err.printf("Wrong time: %d\n", wrongTimes);
               if(wrongTimes==5){
               return -1;
           }
               System.err.print("Please input again:");
           }
       }while (true);
    }
public static String getRightValueForCode(String formal){
        do {
            String input=getNonEmptyString();
            if(input.equalsIgnoreCase("x")){
               return "x";
            }
            if(input.matches(formal)){
                return input;
            }else 
                System.err.printf("⚠ invalid input, please input a valid one(e.g.,%s0001,0002,...):  ",formal.substring(1, 2));
        }while(true);
    }

}
