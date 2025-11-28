import java.util.Scanner;
public class For01 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        // como fazer a estrutura de repetição 
        System.out.println("digiter um numero");
        int nu =  scanner.nextInt();
         
        
        for (int i = 1; i <= nu; i = i + 2 ) {

            System.out.println(" o i é " + i  );


        }
        
    }
    
}
