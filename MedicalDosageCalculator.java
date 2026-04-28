import java.util.Scanner;

public class MedicalDosageCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Medical Dosage Calculator ===");
        System.out.print("Enter patient weight (kg): ");
        double weight = input.nextDouble();
        
        System.out.print("Enter dosage per kg (mg/kg): ");
        double dosagePerKg = input.nextDouble();
        
        if (weight <= 0 || dosagePerKg <= 0) {
            System.out.println("Error: Weight and dosage must be positive numbers.");
            return;
        }
        
        double totalDosage = weight * dosagePerKg;
        System.out.printf("Total dosage: %.2f mg%n", totalDosage);
        
        // Safety check example
        if (totalDosage > 1000) {
            System.out.println("Warning: High dosage. Please double-check with physician.");
        }
        
        input.close();
    }
}