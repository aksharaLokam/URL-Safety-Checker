import java.util.Scanner;

public class URLSafetyChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter URL: ");
        String url = sc.nextLine();

        if(!url.startsWith("https://")) {
            System.out.println("Unsafe Website");
        }
        else if(url.contains("login-free")
                || url.contains("win-money")
                || url.contains("hack")) {

            System.out.println("Suspicious Website");
        }
        else {
            System.out.println("Safe Website");
        }

        sc.close();
    }
}
