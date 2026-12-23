import java.util.*;
public class SaddlePointSpotter {
    public static int findRowMinColIndex(int[] row){
        int minCol = 0;
        for(int j = 1; j < row.length; j++){
            if(row[j] < row[minCol]) {
                minCol = j;
            }
        }
        return minCol;
    }
    public static boolean isColumnMax(int[][] grid, int targetRow, int col){
        int value = grid[targetRow][col];
        for(int i = 0; i < grid.length; i++){
            if(grid[i][col] > value) {
                return false;
            }
        }
        return true;
    }
    public static void findAndDisplaySaddlePoint(int[][] grid){
        boolean found = false;
        for(int i = 0; i < grid.length; i++){
            int minCol = findRowMinColIndex(grid[i]);
            if(isColumnMax(grid, i, minCol)) {
                System.out.printf("Saddle Point: %d at (Row %d, Col %d)%n", grid[i][minCol], i+1, minCol+1);
                found = true;
                break;
            }
        }
        if(!found) {
            System.out.println("No Saddle Point Found");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                grid[i][j] = sc.nextInt();
            }
        }
        findAndDisplaySaddlePoint(grid);
        sc.close();
    }
}
