
package arrays.arrays_simples;

public class Aula08ArraysMultidimensionais01 {

    public static void main(String[] args) {
        
        int[][] dias = new int[2][3];

        dias[0][0] = 31;
        dias[0][1] = 28;
        dias[0][2] = 31;

        dias[1][0] = 30;
        dias[1][1] = 31;
        dias[1][2] = 30;

        for(int c = 0; c < dias.length; c++){
            for(int i = 0; i < dias[c].length; i++){

                System.out.println(dias[c][i]);

            }
        }
        
        System.out.println("------------------------");

        for(int[] arrBase: dias){
            for(int cont: arrBase){

                System.out.println(cont);
                
            }
        }
    }
}
