//Pattern Print
import java.util.*;
public class Main {
    
    //Pattern print function
    public static void printPattern(int a)
    {
        int i, j;
        
        //Outer Iteration
        for (i = 0; i < n; i++) {
            
            //Inner loop for columns
            for (j = 0; j < n; j++) {
              
                if (i == 0 || j == 0 || i == n - 1
                    || j == n - 1) {
                    System.out.print("*");
                }
                
                // For Space
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

   //Main Method
    public static void main(String args[])
    {
        int a = 10;
        printPattern(a);
    }
}
