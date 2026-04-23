

/*
study:40%
sleep:25%
phon:20%
exercise:15%
*/
package com.mycompany.software;
import java.util.Scanner ;

public class Software {
    
    public static boolean checkhours(double x,double y,double z,double w){    
        if(x+y+z+w>24){
            System.out.println("Error: Total hours cannot exceed 24");
            return false ;
        }
        return true ;
    }
    
    public static double checkstudy(double x){
    double s_score = Math.min(40,(x * 8));   
    return s_score ;
    }
    
    public static double checksleep(double x){
      double sleep_score ;
    if(7<= x && x<=9){
      sleep_score=25 ;  
    }
    else if (5<=x && x<7){
        sleep_score=20 ;
    }
    else if(9<x && x<=11){
        sleep_score=20;
    }
    else
        sleep_score=0; 
    return sleep_score ;
    }
    
    public static double checkphon(double x){
        double ph_score=20;
        for(int i = 0; i < x; i++){
            ph_score=ph_score-2;           
    }
    if (ph_score < 0){
       ph_score = 0;
        }
    return ph_score ;
    }
    
    public static double checkexercise(double x){
        double ex_score = Math.min(15,(x * 5)); 
        return ex_score ;
    }
    
    public static void main(String[] args) {       
    Scanner input = new Scanner(System.in);
    
    double s,sleep,ph,ex; 
    int days =1;
    char choice;
    
    System.out.println("___________________________Time Management Analyzer___________________________");
    do{
        System.out.println("day:"+days);     
    do{
        System.out.print("how many hours did you study: ");
        s=input.nextDouble();
        System.out.print("how many hours did you sleep: ");
        sleep=input.nextDouble(); 
        System.out.print("how many hours did you use your phone: ");
        ph=input.nextDouble();
        System.out.print("how many hours did you exercise: ");
        ex=input.nextDouble();
        System.out.println("============================");
        
        }
        while(!checkhours(s,sleep,ph,ex) ) ;
    
        double s_score =checkstudy(s);
        System.out.println("your study score is :" +s_score+"/40");
        if (s < 5) {
            System.out.println("**You need to study more.");
    }
        
        double sleep_score =checksleep(sleep);
        System.out.println("your sleep score is :"+ sleep_score+"/25");
        if (sleep < 7) {
            System.out.println("**You need more sleep");
        } 
        else if (sleep > 9) {
            System.out.println("**You are oversleeping");
        }
        
        double ph_score =checkphon(ph);
        System.out.println("your phone score is :"+ph_score+"/20");
        if (ph > 6) {
            System.out.println("**Reduce phone usage.");
        }
        
        double ex_score =checkexercise(ex);
        System.out.println("your exercise score is :"+ex_score +"/15");
        if (ex < 1) {
            System.out.println("**Try to exercise more.");
    }
        double total =s_score+sleep_score+ph_score+ex_score;
        System.out.println("your total score is :"+total +"%");
        
        if (total >= 85) {
            System.out.println("Status: Excellent Day! Keep it up!");
        }       
        else if (total >= 70) {
             System.out.println("Status: Good Day! You are doing well.");
        }
        else if (total >= 50) {
            System.out.println("Status: Average. Try to improve tomorrow");
        }
        else {
          System.out.println("Status: Needs Improvement");
        }
        System.out.println("=======================");
        
        System.out.print("Do you want to enter another day? (y/n): ");    
        choice =input.next().toLowerCase().charAt(0);        
        if(choice=='y'){ 
           days++;
         }  
    }
    while(choice=='y');
    System.out.println("Goodbye! Stay productive");
  }
}