import java.util.Scanner;

public class CaesarCipher {

    // Method to encrypt the message
    public static String encrypt(String message, int shift) {
        String encrypted = "";

        for (int i = 0; i < message.length(); i++) {

            char ch = message.charAt(i);

            if (Character.isUpperCase(ch)) {
                ch = (char) ((ch - 'A' + shift) % 26 + 'A');
            } 
            else if (Character.isLowerCase(ch)) {
                ch = (char) ((ch - 'a' + shift) % 26 + 'a');
            }

            encrypted += ch;
        }

        return encrypted;
    }

    // Method to decrypt the message
    public static String decrypt(String message, int shift) {
        String decrypted = "";

        for (int i = 0; i < message.length(); i++) {

            char ch = message.charAt(i);

            if (Character.isUpperCase(ch)) {
                ch = (char) ((ch - 'A' - shift + 26) % 26 + 'A');
            } 
            else if (Character.isLowerCase(ch)) {
                ch = (char) ((ch - 'a' - shift + 26) % 26 + 'a');
            }

            decrypted += ch;
        }

        return decrypted;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Message: ");
        String message = sc.nextLine();

        System.out.print("Enter Shift Value: ");
        int shift = sc.nextInt();

        String encrypted = encrypt(message, shift);
        System.out.println("Encrypted Message: " + encrypted);

        String decrypted = decrypt(encrypted, shift);
        System.out.println("Decrypted Message: " + decrypted);

        sc.close();
    }
}