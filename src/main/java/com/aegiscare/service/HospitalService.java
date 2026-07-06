package com.aegiscare.service;

import com.aegiscare.datastructures.CustomList;
import com.aegiscare.datastructures.EmergencyPriorityQueue;
import com.aegiscare.datastructures.LinkedQueue;
import com.aegiscare.model.Patient;
import com.aegiscare.model.User;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * HospitalService.java
 *
 * The single "brain" of the application. It holds:
 *   - the Emergency Priority Queue (heap)
 *   - the Regular Patient Queue (linked queue)
 *   - the Treatment History (custom list)
 *   - the registered Users (custom list)
 *
 * It is a Singleton: only ONE instance ever exists, so every screen
 * (controller) shares the exact same data. This keeps the whole
 * app in sync without needing a database.
 */
public class HospitalService {

    private static HospitalService instance;

    private final EmergencyPriorityQueue emergencyQueue;
    private final LinkedQueue<Patient> regularQueue;
    private final CustomList<Patient> treatmentHistory;
    private final CustomList<User> users;

    private User currentUser; // the staff member currently logged in

    private HospitalService() {
        emergencyQueue = new EmergencyPriorityQueue();
        regularQueue = new LinkedQueue<>();
        treatmentHistory = new CustomList<>();
        users = new CustomList<>();

        // A default account so the app can be opened immediately without registering first.
        users.add(new User("Administrator", "admin", "admin123"));
    }

    public static HospitalService getInstance() {
        if (instance == null) {
            instance = new HospitalService();
        }
        return instance;
    }

    // ---------------- Authentication ----------------

    public boolean login(String username, String password) {
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            if (u.getUsername().equalsIgnoreCase(username) && u.checkPassword(password)) {
                currentUser = u;
                return true;
            }
        }
        return false;
    }

    /** Returns true if registered successfully, false if the username is already taken. */
    public boolean register(String fullName, String username, String password) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equalsIgnoreCase(username)) {
                return false; // username already exists
            }
        }
        users.add(new User(fullName, username, password));
        return true;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }

    // ---------------- Patient Management ----------------

    public void addPatient(Patient patient) {
        if (patient.isEmergency()) {
            emergencyQueue.insert(patient);
        } else {
            regularQueue.enqueue(patient);
        }
    }

    /** Treats (removes) the most urgent emergency patient and files them into history. */
    public Patient treatNextEmergencyPatient() {
        Patient patient = emergencyQueue.extractMax();
        if (patient != null) {
            moveToHistory(patient);
        }
        return patient;
    }

    /** Treats (removes) the longest-waiting regular patient and files them into history. */
    public Patient treatNextRegularPatient() {
        Patient patient = regularQueue.dequeue();
        if (patient != null) {
            moveToHistory(patient);
        }
        return patient;
    }

    private void moveToHistory(Patient patient) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
        patient.setTreatmentTime(now);
        treatmentHistory.addFirst(patient); // newest treated patient shows up first
    }

    public Patient[] getEmergencyQueueSnapshot() {
        return emergencyQueue.toSortedArray();
    }

    public Patient[] getRegularQueueSnapshot() {
        return regularQueue.toArray(new Patient[0]);
    }

    public CustomList<Patient> getTreatmentHistory() {
        return treatmentHistory;
    }

    public int getEmergencyCount() {
        return emergencyQueue.size();
    }

    public int getRegularCount() {
        return regularQueue.size();
    }

    public int getTreatedTodayCount() {
        return treatmentHistory.size();
    }
}
