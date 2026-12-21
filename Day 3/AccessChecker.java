import java.util.Scanner;
public class AccessChecker {
    public static String hasPermission(int code, int flag){
        return (code & flag) != 0 ? "Yes" : "No";
    }
    public static void displayAccessRights(int code){
        String view = hasPermission(code, 1);
        String edit = hasPermission(code, 2);
        String delete = hasPermission(code, 4);

        System.out.println("Code " + code + " -> View: " + view + " | Edit: " + edit + " | Delete: " + delete);
    }

    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);

        int permissionCode = sc.nextInt();
        displayAccessRights(permissionCode);

        sc.close();
    }
}
