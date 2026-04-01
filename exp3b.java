package cns;
import java.util.Scanner;
public class SubstitutionCipher {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        String a = "abcdefghijklmnopqrstuvwxyz ";
        String b = "zyxwvutsrqponmlkjihgfedcba ";
        System.out.print("Enter any string: ");
        String str = sc.nextLine().toLowerCase();
        StringBuilder encrypted = new StringBuilder();
        // Encryption
        for (char c : str.toCharArray()) {
            int index = a.indexOf(c);
            if (index != -1) {
                encrypted.append(b.charAt(index));
            } else {
                encrypted.append(c);
            }
        }
        System.out.println("Encrypted text: " + encrypted);
        StringBuilder decrypted = new StringBuilder();
        // Decryption
        for (char c : encrypted.toString().toCharArray()) {
            int index = b.indexOf(c);
            if (index != -1) {
                decrypted.append(a.charAt(index));
            } else {
                decrypted.append(c);
            }
        }
        System.out.println("Decrypted text: " + decrypted);
    }
}
