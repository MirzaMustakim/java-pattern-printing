
import java.util.*;
   public class functions{   
                 
     public static void inverted_roteted_half_pyramid(int n){
       // yaha muje rows ke liye loop define kar na hai

            for( int i = 1; i<=n; i++){   // it goes to all the rows 

                    for(int j = 1; j<=n-i; j++){  // here we have spaces 
                            System.out.print(" ");
                    }
                      for(int j = 1; j<=i; j++){
                             System.out.print("*"); // yahe mai stars print 
                      }                      
                      
                     System.out.println(); 
            }
     }
   public static void main(String args[]) {   //main function
              inverted_roteted_half_pyramid(7);
  }
}