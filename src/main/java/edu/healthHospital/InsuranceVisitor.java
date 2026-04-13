package edu.healthHospital;

// --- Visitor 2: Calculate insurance coverage ---
// Different rules per service type — insurance covers
// 80% of consultation, 90% of lab tests, 70% of surgery.
public class InsuranceVisitor implements MedicalServiceVisitor {
  private double totalCovered = 0.0;

  @Override
  public void visit(Consultation c) {
    double cost = c.getDurationMinutes() * c.getRatePerMinute();
    double covered = cost * 0.80;
    System.out.printf("  Consultation insurance: $%.2f covered (80%%)%n", covered);
    totalCovered += covered;
  }

  @Override
  public void visit(LabTest t) {
    double covered = t.getBaseCost() * 0.90;
    System.out.printf("  Lab Test insurance: $%.2f covered (90%%)%n", covered);
    totalCovered += covered;
  }

  @Override
  public void visit(Surgery s) {
    double cost = s.getBaseCost() * (1 + s.getRiskLevel() * 0.15);
    double covered = cost * 0.70;
    System.out.printf("  Surgery insurance: $%.2f covered (70%%)%n", covered);
    totalCovered += covered;
  }

  public double getTotalCovered() {
    return totalCovered;
  }
}
