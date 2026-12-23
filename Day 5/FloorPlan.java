import java.util.*;
public class FloorPlan {
    public static void transposeGrid(int[][] grid){
        int n = grid.length;
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }
    }
    public static void reverseRows(int[][] grid){
        int n = grid.length;
        for(int i = 0; i < n; i++){
            int left = 0;
            int right = n - 1;
            while(left < right){
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
            }
        }
    }
    public static void rotateClockwise(int[][] grid){
        transposeGrid(grid);
        reverseRows(grid);
    }
    public static void displayGrid(int[][] grid){
        System.out.println("Rotated 90 clockwise: ");
        for(int[] row : grid){
            System.out.println(Arrays.toString(row));
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                grid[i][j] = sc.nextInt();
            }
        }
        rotateClockwise(grid);
        displayGrid(grid);
        sc.close();
    }
}
