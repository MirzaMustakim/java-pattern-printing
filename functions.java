import java.util.*;

public class functions {
              

        


              
      //      public static void hollow_rhombus(int n){
                    
      //                     for( int i = 1; i<=n; i++){ // outer loop
                                 
      //                                  for( int j = 1; j<=n-i; j++){   // inner loop 
      //                                                 System.out.print(" "); // Printing the spaces
      //                                  }
      //                                      for( int j = 1; j<=n; j++){
      //                                                    if(i == 1 || i ==n || j ==1 || j ==n){ // this is condition to print the stars after the spaces
      //                                                            System.out.print("*");  
      //                                                    }
      //                                                    else{
      //                                                            System.out.print(" ");
      //                                                    }
      //                                      }
      //                               System.out.println();
      //                     }
      //      }




      public static void Diamond_pattern(int n){
                  
                 for( int i = 1; i<=n; i++){  // This is my for outer loop rows

                        for( int j = 1; j<=n-i; j++){
                                  System.out.print(" ");
                        }  



                 }
      }
   
       public static void main(String[] args) {
            //   hollow_rhombus(7);
       }
}








