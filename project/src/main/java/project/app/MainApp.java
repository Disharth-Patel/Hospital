package project.app;

import java.util.List;
import java.util.Scanner;

import project.dao.PatientDAO;
import project.entity.Patient;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        while (true) {

            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Show Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            // Input Validation
            if (!sc.hasNextInt()) {
                System.out.println("Invalid Input! Please enter a number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine(); // Clear buffer

                    System.out.print("Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Doctor Name: ");
                    String doctor = sc.nextLine();

                    Patient patient = new Patient(
                            name,
                            age,
                            disease,
                            doctor);

                    dao.addPatient(patient);

                    System.out.println("Patient Added Successfully!");
                    break;

                case 2:

                    List<Patient> patients = dao.getAllPatients();

                    if (patients == null || patients.isEmpty()) {
                        System.out.println("No Patients Found.");
                    } else {
                        System.out.println("\n----- Patient List -----");
                        for (Patient p : patients) {
                            System.out.println(p);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Patient ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID!");
                        sc.next();
                        break;
                    }

                    int searchId = sc.nextInt();

                    Patient foundPatient =
                            dao.getPatientById(searchId);

                    if (foundPatient != null) {
                        System.out.println(foundPatient);
                    } else {
                        System.out.println("Patient Not Found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Patient ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID!");
                        sc.next();
                        break;
                    }

                    int updateId = sc.nextInt();

                    Patient updatePatient =
                            dao.getPatientById(updateId);

                    if (updatePatient != null) {

                        sc.nextLine();

                        System.out.print("Enter New Disease: ");
                        String newDisease = sc.nextLine();

                        System.out.print("Enter New Doctor Name: ");
                        String newDoctor = sc.nextLine();

                        updatePatient.setDisease(newDisease);
                        updatePatient.setDoctorName(newDoctor);

                        dao.updatePatient(updatePatient);

                        System.out.println("Patient Updated Successfully!");
                    } else {
                        System.out.println("Patient Not Found!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Patient ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID!");
                        sc.next();
                        break;
                    }

                    int deleteId = sc.nextInt();

                    Patient deletePatient =
                            dao.getPatientById(deleteId);

                    if (deletePatient != null) {
                        dao.deletePatient(deleteId);
                        System.out.println("Patient Deleted Successfully!");
                    } else {
                        System.out.println("Patient Not Found!");
                    }

                    break;

                case 6:

                    System.out.println("Thank You for Using Hospital Management System!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice! Please Try Again.");
            }
        }
    }
}