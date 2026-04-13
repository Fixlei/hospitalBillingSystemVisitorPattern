package edu.healthHospital;

public class Surgery implements MedicalService {
  private final String procedureName;
  private final double baseCost;
  private final int riskLevel; // 1-5

  public Surgery(String procedureName, double baseCost, int riskLevel) {
    this.procedureName = procedureName;
    this.baseCost = baseCost;
    this.riskLevel = riskLevel;
  }

  public String getProcedureName() {
    return procedureName;
  }

  public double getBaseCost() {
    return baseCost;
  }

  public int getRiskLevel() {
    return riskLevel;
  }

  @Override
  public void accept(MedicalServiceVisitor visitor) {
    visitor.visit(this);  // calls visit(Surgery)
  }
}
