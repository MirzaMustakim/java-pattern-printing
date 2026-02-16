import java.util.*;

public class loops{
        public static void main(String[] args) {
          Scanner input = new Scanner(System.in);
                                  
           System.out.println("Enter a number : ");
               int n = input.nextInt();
                      
                     if(n == 2){
                             System.out.println("Prime number : " + n);
                            }
                       
                            boolean isprime = true;
                                for(int i = 2; i<=Math.sqrt(n); i++){
                                        if(n % i == 0){
                                                isprime = false;
                                        } 
                                            if (isprime == true) {
                                                   System.out.println("Number is prime :" + n);
                                            }
                                              else{
                                                    System.out.println("Number is not a prime : " + n);
                                              }
                            }
                              
        }
}