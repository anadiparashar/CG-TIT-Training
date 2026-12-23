import java.util.*;
public class SpiralWarehouseWalk {
    public static List<Integer> traverseSpiral (int[][] grid){
        List<Integer> result = new ArrayList<>();
        int top = 0;
        int bottom = grid.length - 1;
        int left = 0;
        int right = grid[0].length - 1;

        while(top <= bottom && left <= right){
            for(int i = left; i <= right; i++){
                result.add(grid[top][i]);
            }
            top++;

            for(int i = top; i <= bottom; i++){
                result.add(grid[i][right]);
            }
            right--;

            if(top <= bottom){
                for(int i = right; i >= left; i--){
                    result.add(grid[bottom][i]);
                }
                bottom--;
            }
            if(left <= right){
                for(int i = bottom; i >= top; i--){
                    result.add(grid[i][left]);
                }
                left++;
            }
        }
        return result;
    }
    public static void displaySpiralOrder(List<Integer> spiralOrder) {
        System.out.println("Spiral Order: " + spiralOrder);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] grid = new int[3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                grid[i][j] = sc.nextInt();
            }
        }
        List<Integer> spiralOrder = traverseSpiral(grid);
        displaySpiralOrder(spiralOrder);

        sc.close();
    }
}