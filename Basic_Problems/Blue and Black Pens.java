
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        int option1 = 3 * A;
        int option2 = A + B;

        System.out.println(Math.min(option1, option2));
    }
}
