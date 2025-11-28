public class OperadoresAritimeticos {
    
    public static void main(String[] args) {
        int a = 10;
        int b = 4; 

        int soma = a + b; 

        System.out.println(" o total da soma de é " + soma );
            
        // subtração 
        int subtraçõa = a - b;  
         System.out.println("o resultado da soma de " + a + " - " + b + " é " + subtraçõa); 

         // divisao 
        int divisao = a / b;  
         System.out.println("o resultado da soma de " + a + " / " + b + " é " + divisao); 

         // mitiplicação  
        int multi  = a / b;  
         System.out.println("o resultado da soma de " + a + " * " + b + " é " + multi); 
         
         //int total = multi + divisao + subtraçõa + soma;

         System.out.println("o total é " + (multi + divisao + subtraçõa + soma));

         int resto = a % b;

         System.out.println("o resultado da soma de " + a + " % " + b + " é " + resto); 
         





    }
}
