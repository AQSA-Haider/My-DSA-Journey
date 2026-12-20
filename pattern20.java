package Patterns;

public class pattern20 {
    public static void main(String[]args) { 
    int n=4;
    int spaces = 2 * n - 2;
        
    for (int i = 1; i <= 2 * n - 1; i++) {
            int stars = (i <= n) ? i : (2 * n - i);
            
            // 1. Print left stars
        for (int j = 1; j <= stars; j++) {
                System.out.print("*");
            }
            
            // 2. Print middle spaces
        for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }
            
            // 3. Print right stars
        for (int j = 1; j <= stars; j++) {
            System.out.print("*");
            }
            
        System.out.println();
            if (i < n) spaces -= 2;
            else spaces += 2;
        }
    


 }
    
}
