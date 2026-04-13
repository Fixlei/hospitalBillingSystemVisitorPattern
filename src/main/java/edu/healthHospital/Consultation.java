package edu.healthHospital;
// --- Concrete Element 1: Consultation ---

public class Consultation implements MedicalService {
  private final String doctorName;
  private final int durationMinutes;
  private final double ratePerMinute;

  public Consultation(String doctorName, int durationMinutes, double ratePerMinute) {
    this.doctorName = doctorName;
    this.durationMinutes = durationMinutes;
    this.ratePerMinute = ratePerMinute;
  }

  public String getDoctorName() { return doctorName; }
  public int getDurationMinutes() { return durationMinutes; }
  public double getRatePerMinute() { return ratePerMinute; }

  @Override
  public void accept(MedicalServiceVisitor visitor) {
    visitor.visit(this);  // calls visit(Consultation)
  }
}

// --- Concrete Element 2: LabTest ---

// --- Concrete Element 3: Surgery ---

