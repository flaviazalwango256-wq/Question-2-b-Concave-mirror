package concavemirrorverification;

import java.util.Scanner;

public class ConcaveMirrorVerification {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== WAKISHA MOCK EXAMS - CONCAVE MIRROR VERIFICATION ===");
            System.out.println("Mirror Formula: 1/f = 1/v + 1/u");
            System.out.println("Note: Object distance (u) is always negative for concave mirrors\n");
            
            // i) Accept object distance u and image distance v from user
            System.out.print("Enter object distance (u) in cm: ");
            double u = scanner.nextDouble();
            
            System.out.print("Enter image distance (v) in cm: ");
            double v = scanner.nextDouble();
            
            // Make sure u is negative for concave mirror
            u = -Math.abs(u);
            System.out.printf("Using object distance u = %.2f cm (negative for concave mirror)%n", u);
            System.out.printf("Using image distance v = %.2f cm%n", v);
            
            // ii) Calculate focal length f using mirror formula
            // Formula: 1/f = 1/v + 1/u  =>  f = 1 / (1/v + 1/u)
            double focalLength;
            
            if (v == 0 || u == 0) {
                System.out.println("Error: Image distance or object distance cannot be zero.");
                return;
            } else {
                focalLength = 1 / ((1 / v) + (1 / u));
            }
            
            // iii) Display focal length and check if acceptable
            System.out.printf("%nCALCULATION RESULTS:%n");
            System.out.printf("Object distance (u): %.2f cm%n", u);
            System.out.printf("Image distance (v): %.2f cm%n", v);
            System.out.printf("Focal length (f): %.2f cm%n", focalLength);
            
            // Check if mirror is acceptable (f between 21.0cm and 25.0cm inclusive)
            System.out.println("\nVERIFICATION RESULT:");
            if (focalLength >= 21.0 && focalLength <= 25.0) {
                System.out.println("✅ ACCEPTABLE - This mirror meets WAKISHA MOCK requirements!");
                System.out.println("Focal length is within the acceptable range (21.0 cm to 25.0 cm)");
            } else {
                System.out.println("❌ NOT ACCEPTABLE - This mirror does NOT meet requirements!");
                System.out.printf("Focal length (%.2f cm) is outside acceptable range (21.0 cm to 25.0 cm)%n", focalLength);
            }
        }
    }
}
