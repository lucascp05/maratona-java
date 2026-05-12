package arrays.arrays_simples;

public class Aula07Arrays03 {

    public static void main(String[] args) {
        
        int[] numeros = new int[3];
        int[] numeros2 = {1,2,3,4,5};
        int[] numeros3 = new int[] {5,4,3,2,1};

        for(int c = 0; c < numeros2.length; c++){

            System.out.println(numeros2[c]);
        }

        System.out.println(" ");
        
        for(int c: numeros3){

            System.out.println(c);

        }

    }
}
