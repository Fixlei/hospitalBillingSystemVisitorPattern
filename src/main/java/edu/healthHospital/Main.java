package edu.healthHospital;
import java.util.Arrays;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    // A patient's visit produces these services
    List<MedicalService> services = Arrays.asList(
        new Consultation("Smith", 30, 2.50),   // 30 min @ $2.50/min
        new LabTest("Blood Panel", 150.00),
        new Surgery("Appendectomy", 5000.00, 3) // risk level 3
    );

    // Operation 1: Generate bill
    System.out.println("=== Patient Bill ===");
    BillingVisitor billing = new BillingVisitor();
    for (MedicalService service : services) {
      service.accept(billing);
    }
    System.out.printf("Total: $%.2f%n%n", billing.getTotalBill());

    // Operation 2: Calculate insurance coverage
    System.out.println("=== Insurance Coverage ===");
    InsuranceVisitor insurance = new InsuranceVisitor();
    for (MedicalService service : services) {
      service.accept(insurance);
    }
    System.out.printf("Total covered: $%.2f%n", insurance.getTotalCovered());
    System.out.printf("Patient pays:  $%.2f%n",
        billing.getTotalBill() - insurance.getTotalCovered());

    // KEY POINT: To add a third operation (e.g., AuditVisitor),
    // you just create a new class implementing MedicalServiceVisitor.
    // No existing code is modified. Open-Closed Principle in action.
  }
}