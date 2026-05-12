package arrays.arrays_simples;

public class Aula08ArraysMultidimensionais02 {
    
    public static void main(String[] args){

        int[][] ArrayInt = new int[3][];
        
        /*ArrayInt[0] = new int[3];
          ArrayInt[1] = new int[6];
          ArrayInt[2] = new int[9]; */
          
        ArrayInt[0] = new int[] {1,2,3};
        ArrayInt[1] = new int[] {4,5,6,7,8,9};
        ArrayInt[2] = new int[] {10,11,12,13,14,15,16,17,18};


        int[][] ArrayInt2 = {{1,2,3}, {4,5,6,7,8,9}, {10,11,12,13,14,15,16,17,18}};


        for(int[] c: ArrayInt2){
            for(int i: c){

                System.out.print(i + " ");
                
            }
            System.out.println("\n-------------");
            
        }
    }
}
