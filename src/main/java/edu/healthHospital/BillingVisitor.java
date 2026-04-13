package edu.healthHospital;
// --- Visitor 1: Calculate the patient's total bill ---

public class BillingVisitor implements MedicalServiceVisitor {
  private double totalBill = 0.0;

  @Override
  public void visit(Consultation c) {
    double cost = c.getDurationMinutes() * c.getRatePerMinute();
    System.out.printf("  Consultation with Dr. %s: $%.2f%n", c.getDoctorName(), cost);
    totalBill += cost;
  }

  @Override
  public void visit(LabTest t) {
    System.out.printf("  Lab Test [%s]: $%.2f%n", t.getTestName(), t.getBaseCost());
    totalBill += t.getBaseCost();
  }

  @Override
  public void visit(Surgery s) {
    // Surgery cost increases with risk level
    double cost = s.getBaseCost() * (1 + s.getRiskLevel() * 0.15);
    System.out.printf("  Surgery [%s] (risk %d): $%.2f%n",
        s.getProcedureName(), s.getRiskLevel(), cost);
    totalBill += cost;
  }

  public double getTotalBill() {
    return totalBill;
  }
}
