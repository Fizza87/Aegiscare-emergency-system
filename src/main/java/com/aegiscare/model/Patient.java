package com.aegiscare.model;

/**
 * Patient.java
 *
 * A simple data model that holds all information about one patient.
 * This class does NOT contain any logic for queues/heaps -- it is
 * just a "record" of data. The DSA classes (LinkedQueue, EmergencyPriorityQueue)
 * store objects of this type.
 */
public class Patient {

    // A running counter shared by all patients so we always know
    // WHO arrived first. This is important for the Emergency Priority
    // Queue, because two patients with the SAME severity must be
    // treated in the order they arrived (first-come-first-served tie-break).
    private static int patientCounter = 1000;

    private final int id;                 // unique patient id (auto generated)
    private final String name;
    private final int age;
    private final String gender;
    private final String condition;       // short description of illness/injury
    private final String contactNumber;
    private final int severity;           // 1 (lowest) to 5 (highest / critical). 0 = regular patient (no severity)
    private final boolean emergency;      // true = emergency patient, false = regular patient
    private final long arrivalOrder;      // used to break ties (lower = arrived earlier)
    private String treatmentTime;         // filled in when the patient is treated (used for history)

    public Patient(String name, int age, String gender, String condition,
                    String contactNumber, int severity, boolean emergency) {
        this.id = patientCounter++;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.condition = condition;
        this.contactNumber = contactNumber;
        this.severity = severity;
        this.emergency = emergency;
        this.arrivalOrder = System.nanoTime(); // unique, always increasing
        this.treatmentTime = null;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getCondition() { return condition; }
    public String getContactNumber() { return contactNumber; }
    public int getSeverity() { return severity; }
    public boolean isEmergency() { return emergency; }
    public long getArrivalOrder() { return arrivalOrder; }
    public String getTreatmentTime() { return treatmentTime; }
    public void setTreatmentTime(String treatmentTime) { this.treatmentTime = treatmentTime; }

    public String getSeverityLabel() {
        return switch (severity) {
            case 5 -> "Critical";
            case 4 -> "Severe";
            case 3 -> "Moderate";
            case 2 -> "Mild";
            case 1 -> "Minor";
            default -> "N/A";
        };
    }

    @Override
    public String toString() {
        return "Patient{id=" + id + ", name='" + name + "'}";
    }
}
