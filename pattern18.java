package Patterns;

public class pattern18 {
    public static void main(String[]args) {
        int n=4;
        
        for(int i=1;i<=n;i++){
           for(char ch=(char)('A'+n-1-i);ch<=(char)('A'+n-1);ch++){
                System.out.print(ch +" ");
                
            }
            System.out.println();
        }
    }
  

    
}
