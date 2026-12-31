package Patterns;

public class pattern17 {
    public static void main(String[]args) {
        int n=15;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
              
            }
            for(char ch='A';ch<'A'+2*i+1;ch++){
                System.out.print(ch);
            }
            for(int j=0;j<n-i-1;j++){ 
                System.out.print(" ");
               
            }  
                    
            System.out.println();          
        }
        
    }


    
}
