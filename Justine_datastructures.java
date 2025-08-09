public class Main {
    public static void main(String[] args) {
        
        
        String[] names = {"Justine", "Joshua", "Gian", "Kurt", "June", "Edmar", "Gerald", "June", "Micoy", "Bon"};
        
        
        System.out.println("Names in the array:");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }
        
        
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
        
        
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        System.out.println("\nSum of numbers: " + sum);
        
        
        int[][] multi = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
            {10, 11, 12}
        };
        
        
        System.out.println("\n2D Array (Normal For Loop):");
        for (int i = 0; i < multi.length; i++) {
            for (int j = 0; j < multi[i].length; j++) {
                System.out.print(multi[i][j] + " ");
            }
            System.out.println();
        }
        
        
        System.out.println("\n2D Array (Enhanced For Loop):");
        for (int[] row : multi) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
