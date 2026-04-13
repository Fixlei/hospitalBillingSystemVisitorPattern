package edu.healthHospital;
// --- Visitor interface: each method handles one service type ---
public interface MedicalServiceVisitor {
  void visit(Consultation consultation);
  void visit(LabTest labTest);
  void visit(Surgery surgery);
}
