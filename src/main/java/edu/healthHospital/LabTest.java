package edu.healthHospital;

public class LabTest implements MedicalService {
  private final String testName;
  private final double baseCost;

  public LabTest(String testName, double baseCost) {
    this.testName = testName;
    this.baseCost = baseCost;
  }

  public String getTestName() {
    return testName;
  }

  public double getBaseCost() {
    return baseCost;
  }

  @Override
  public void accept(MedicalServiceVisitor visitor) {
    visitor.visit(this);  // calls visit(LabTest)
  }
}
