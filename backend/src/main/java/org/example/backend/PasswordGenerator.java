
package org.example.backend;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Scanner;

public class PasswordGenerator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder(12);

        System.out.print("Enter Admin Password: ");
        String password = scanner.nextLine();

        String hashedPassword = encoder.encode(password);

        System.out.println("\n===== ADMIN PASSWORD HASH =====");
        System.out.println(hashedPassword);

        scanner.close();
    }
}
