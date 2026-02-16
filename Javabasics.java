import java.lang.foreign.SymbolLookup;
import java.util.Scanner;
public class Javabasics {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         
         // to find the given year is leap year or not 
             
            System.out.println("Enter year : ");
               int year = input.nextInt();

                   if(( year % 4 == 0) && (year % 100 == 0) || (year%400 == 0)) {
                       System.out.println("The given year is a leap year");
                             }
                     
                     else{
                           System.out.println("The given year is not a leap year");
                     }





            //  int a = 63;

            //   int b = 36;

            //       boolean x = ( a < b) ? true : false;   // 63 < 36 = false
            //           System.out.println(x);
            //       int y = ( a > b) ? a : b;  // 63
            //             System.out.println(y);





        //     // Write a java code input week number ( 1- 7) and prints the day
   
        // int day = 1;
            
        //     switch (day) {
        //         case 1:
        //                 System.out.println("Sonday");
        //             break;

        //              case 2:
        //                 System.out.println("Monday");
        //             break;

        //               case 3:
        //                 System.out.println("Tuesday");
        //             break;
                       
        //                 case 4:
        //                 System.out.println("Wednesday");
        //             break;

        //                 case 5:
        //                 System.out.println("Thusday");
        //             break;

        //                  case 6:
        //                 System.out.println("Friday");
        //             break;

        //                  case 7:
        //                 System.out.println("Saturday");
        //             break;
                  
        //         default:
        //                 System.out.println("Enjoy weekends"); 
        //             break;
        //     }










            // double temp = 103.5;

            //     if( temp >= 100) {
            //             System.out.println("High fever go to hospital");
            //     }
            //        else{
            //             System.out.println("Not to much high fever normal");
            //        }








            //    System.out.println("Please enter the number : ");
            //    int x = input.nextInt();

            //       if(x > 0) {
            //                   System.out.println("The given number is positive :" + x);
            //       }
            //         else if( x == 0){
            //                    System.out.println("given number have a zero value : " + x);
            //         }
            //             else{
            //                    System.out.println("given number have a negative value :" + x);   
            //             }










        //    System.out.println("Enter a :");
        //        int a = input.nextInt();

        //     System.out.println("Enter b :");
        //        int b = input.nextInt();              

        //        char operator = input.next().charAt(0);
                    

        //        switch (operator) {
        //         case '+':
        //                    System.out.println(a + b);
        //             break;

        //             case '-' : 
        //                         System.out.println(a - b);
        //                     break;

        //             case '*': 
        //                            System.out.println(a * b);
        //                      break;
                               
        //             case '/' :
        //                                System.out.println(a / b);
        //                      break;

        //              case '%' : 
        //                  System.out.println(a % b);
        //                     break;

        //         default: System.out.println("Not advance calci");
        //             break;
        //        }


//   int num = 5;
//            // ternary opertaor 
//           String result = ((num %2) == 0 ? "even" : "odd");
//               System.out.print(result);

// here we define pass or fail the marks over here
// int marks = 32;
//      String result = ((marks >= 33)? "Pass" : "Fail");
//          System.out.println(result);



// // Print the largets of theree numbers

//                   System.out.println("Enter the X number : ");
//                      int x = input.nextInt();

//                      System.out.println("Enter the Y number : ");
//                        int y = input.nextInt();

//                        System.out.println("Enter the Z number : ");
//                         int z = input.nextInt();

//                         if( x >= y && x >= z) {
//                                 System.out.println("X is greatest");
//                         }
//                           else if ( y >= x && y >= z) {
//                                 System.out.println("Y is greatest");
//                           }
//                             else{
//                                   System.out.println("Z is greatest");
//                             }








//  Income tax game 
    //   System.out.println("Enter your income : ");
    //    int income = input.nextInt();
     
    //          if( income <= 500000){
    //                  System.out.println("You have to pay 0% tax on it ");
    //          }
    //              else if( income > 500000  && income < 1000000){
    //                  System.out.println("You have to pay 20% tax of your income :" + (income * 0.20));
    //            }
    //                  else{
    //                  System.out.println("You have to pay 30% tax of your income :" + (income * 0.30));
    //             }





                    // int age = 13;
                      
                    // if ( age >= 18){   // if this true then only runs this one 
                    //         System.out.println("Adult");
                    //   }
                    //     else if( age >= 13 && age< 18){    // if previous one is not true the it seem 
                    //             System.out.println("Teenager");
                    //     }
                    //       else{
                    //             System.out.println("Child");
                    //       }



// Switch Statements 
//      int num = 2;
//  switch (num) {
//     case 1:
//            System.out.print("Samaosa");
//         break;
      
//     case 2:
//                System.out.println("burgur");
//         break;
    
//     case 3 : 
//                  System.out.println("Mango Shake"); 
//         break;

//  default:  System.out.println("We wake up");
//  break;

//  }








// we have to create the calculator in java by useing switch statments 

  





















// // Prints the numbers is odd or even
//        System.out.println("Please enter the number to check where is even or odd : ");
//         int num = input.nextInt();
        //    if(num %2 == 0) {  // even
        //           System.out.println("Number is even : " + num);
        //    }
        //     else{  // odd
        //            System.out.println("Number is odd : "+ num);
        //     }









                // To find the greater numbers between two numbers                 
    //            int a = 1;
    //            int b = 3;
    //                 if( a > b) {
    //                        System.out.println("a is greater than b");
    //                 }
    //                   else{
    //                         System.out.println("b is greater than a");
    //                   }


       }
}
