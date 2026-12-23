import java.util.*;
public class PascalTriangle {
    public static List<List<Integer>> buildPascalTriangle(int rows){
        List<List<Integer>> triangle = new ArrayList<>();
        for(int r = 0; r < rows; r++){
            List<Integer> currentRow = new ArrayList<>();
            for(int c = 0; c <= r; c++) {
                if(c == 0|| c == r){
                    currentRow.add(1);
                } else {
                    int leftAbove = triangle.get(r - 1).get(c - 1);
                    int rightAbove = triangle.get(r - 1).get(c);
                    currentRow.add(leftAbove + rightAbove);
                }
            }
            triangle.add(currentRow);
        }
        return triangle;
    }
    public static void displayTriangle(List<List<Integer>> triangle){
        for(List<Integer> row : triangle){
            for(int i = 0; i < row.size(); i++){
                if(i > 0){
                    System.out.print(" ");
                }System.out.print(row.get(i));
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        List<List<Integer>> triangle = buildPascalTriangle(rows);
        displayTriangle(triangle);
        sc.close();
    }
}
