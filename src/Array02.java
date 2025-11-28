public class Array02 {
    


    public static void main(String[] args) {

        // declaração de BIDIMENSIONAL array  
        int [] [] numeros = {
                  {1,2,3},
                  {4,5,6},
                  {7,8,9},
      };
        // acessando os elementos da matriz 
        System.out.println(" Elemento da posição: [3][9] " + numeros[0][2]);


        for ( int l = 0; l < numeros.length; l++) { // pecorrendo a linha 
            for (int c =  0; c < numeros.length; c++) { // pecorrendo a coluna 

                System.out.println(" elementos da partida : linha ["+ l + "], coluna ["+ c + "] = " + numeros[l][c]);

            }



        }

    
        
    };
    
}
