package edu.healthHospital;

// =====================================================
// VISITOR PATTERN — HEALTHCARE BILLING SYSTEM
// =====================================================
// Scenario: A hospital has different types of medical services
// (Consultation, LabTest, Surgery). The hospital needs to
// perform various operations on these services — like
// calculating insurance cost, generating patient bills,
// and producing audit reports — WITHOUT modifying the
// service classes every time a new operation is needed.
//
// Why Visitor? The service types (Consultation, LabTest, Surgery)
// are stable and rarely change. But operations on them change
// frequently (new billing rules, new report formats, new
// insurance policies). Visitor lets you add new operations
// by adding new Visitor classes, not by editing existing code.
// =====================================================

// --- Element interface: anything that can be "visited" ---

public interface MedicalService {
  /**
   * Accept a visitor. Each concrete service calls the
   * visitor method specific to its own type.
   * This is the "double dispatch" trick.
   */
  void accept(MedicalServiceVisitor visitor);
}
