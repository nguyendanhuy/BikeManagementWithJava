/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Tools;

import BikeManager.ProgramManager;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Dan Huy
 */
public class Menu extends ArrayList<String>{
    public static final String PURPLE = "\u001B[35m";
    public static final String RESET = "\u001B[0m";
    public static final String YELLOW = "\u001B[33m";
    public static final String GREEN = "\u001B[32m";
    public static final String CYAN = "\u001B[36m";
    public static final String RED = "\u001B[31m";
    public void addMenuItems(String item){
        this.add(item);
    }
   public void displayMenu(){
       System.out.println("╔════════════════════════╗");
       System.out.println("║" + PURPLE + "        ✨Bike Store Management✨"     +RESET+"       ║");
       System.out.println("╠════════════════════════╣");
       for(int i=0;i<this.size();i++){
           System.out.println("  "+GREEN+(i+1)+". "+this.get(i)+RESET);
       }
       System.out.println("╚════════════════════════╝");
   }
   public int getChoice(){
       return inputHelper.getIntChoiceForMenu(1, this.size());            
   }
    public void SystemRun() {
        Scanner sc =new Scanner(System.in);
        ProgramManager PM=new ProgramManager();
        //input for menu 2
        boolean listEmpty=true;
        boolean continueProgram=true;
        boolean dataChanged=false;
        Menu menu2=new Menu();
        menu2.add("Add");
        menu2.add("Exit");
 
        Menu menu=new Menu();
        menu.add("Add");
        menu.add("Search");
        menu.add("Update");
        menu.add("Delete");
        menu.add("Save");
        menu.add("Print");
        menu.add("Exit");
        System.out.println(YELLOW+" ★☆★☆★ Wellcome to the program ★☆★☆★"+RESET);
        do{
    if(PM.isEmpty()){
            System.out.println(CYAN+"***File is empty, input product for more options!***"+RESET);
            menu2.displayMenu();
            System.out.println(RED+"⚠ If input wrong 5 times, system end!"+RESET);
            System.out.print(YELLOW+"👉 Choice your service: "+RESET);
            int userChoice=menu2.getChoice();         
            switch(userChoice){
                case 1:
                    PM.createAProduct();
                    PM.saveToFile();
                    break;
                case 2:
                    System.out.println("Program ending....");
                    System.out.println("See you again <3.");
                    return;
                case -1:
                    System.err.println("⚠ Input wrong 5 times, system end!");
                    return;
            }
        }
        while(continueProgram){
            menu.displayMenu();
            System.out.println(RED+"⚠ If input wrong 5 times, system end!"+RESET);
            System.out.print(YELLOW+"👉 Choice your service: "+RESET);
            int userChoice=menu.getChoice();
            boolean executeChoice=true;    
            while(executeChoice){
            switch(userChoice){
                case 1:
                    PM.createAProduct();
                    PM.saveToFile();
                    dataChanged=true;
                    executeChoice=false;
                    break;
                case 2:
                    PM.searchProductByName();
                    break;
                case 3:
                    PM.updateProductInformation();
                    PM.saveToFile();
                    dataChanged=true;
                    break;
                case 4:
                    PM.deletedProduct1();
                    PM.saveToFile();
                    if(PM.isEmpty()){
                        executeChoice=false;
                    }
                    dataChanged=true;
                    listEmpty=true;
                    break;
                case 5:
                    PM.saveToFile();
                    System.out.println(CYAN+"Save successfully."+RESET);
                    dataChanged=false;
                    executeChoice=false;
                    break;
                case 6:
                    PM.printListForFile();
                    executeChoice=(false);
                    break;
                case 7:
                    if(dataChanged){
                        System.out.print("Save the change? (y/n)");
                        String saveResponse=sc.nextLine().trim();
                        if(saveResponse.equalsIgnoreCase("y")){
                            PM.saveToFile();
                            System.out.println("Save successfully");
                        }
                    }
                    System.out.println(CYAN+"Program ending...."+RESET);
                    System.out.println(CYAN+"See you again <3."+RESET);
                    dataChanged=false;
                    executeChoice=false;
                    continueProgram=false;
                    return ;
                case-1:
                    System.err.println("⚠ Input wrong 5 times, system end!");
                    return;
            }
             if(executeChoice){
                System.out.print(CYAN+"🔄 Press Enter to continue service, another to back to menu: "+RESET);
                String continueResponse=sc.nextLine().trim();
                if(!continueResponse.equalsIgnoreCase("")){
                    executeChoice=false;
            }
                           }
            }
        if(PM.isEmpty()){
            break;}
        
//        if(continueProgram){
//            System.out.print("Go back to menu? (y/n): ");
//            String menuResponse=sc.nextLine().trim();
//        if(!menuResponse.equalsIgnoreCase("y")){
//            System.out.println("Saving program...");
//            PM.saveToFile();
//            System.out.println("Program ending...");
//            System.out.println("See you again <3.");
//            continueProgram=false;      
//            return;
//        }
////        }  
//    }
}
}while(listEmpty);
}
}

