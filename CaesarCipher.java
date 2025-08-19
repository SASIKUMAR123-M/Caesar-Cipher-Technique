import java.util.Scanner;

public class CaesarCipher {
    // Encryption function
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isUpperCase(c)) {
                // Uppercase letters
                char ch = (char) (((c - 'A' + shift) % 26) + 'A');
                result.append(ch);
            } else if (Character.isLowerCase(c)) {
                // Lowercase letters
                char ch = (char) (((c - 'a' + shift) % 26) + 'a');
                result.append(ch);
            } else {
                // Non-alphabetic characters 
                result.append(c);
            }
        }
        return result.toString();
    }

    // Decryption function
    public static String decrypt(String text, int shift) {
        // Decryption is just shifting in the opposite direction
        return encrypt(text, 26 - (shift % 26));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your text: ");
        String input = scanner.nextLine();

        System.out.print("Enter the key (shift number): ");
        int shift = scanner.nextInt();

        System.out.print("Encrypt or Decrypt? (e/d): ");
        char choice = scanner.next().toLowerCase().charAt(0);

        if (choice == 'e') {
            String encrypted = encrypt(input, shift);
            System.out.println("Encrypted text: " + encrypted);
        } else if (choice == 'd') {
            String decrypted = decrypt(input, shift);
            System.out.println("Decrypted text: " + decrypted);
        } else {
            System.out.println("Invalid choice!");
        }

        scanner.close();
    }
}
