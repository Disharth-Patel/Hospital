package project.entity;

import javax.persistence.*;

@Entity
@Table(name="patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int patientId;

    private String patientName;
    private int age;
    private String disease;
    private String doctorName;

    public Patient() {
    }

    public Patient(String patientName, int age,
                   String disease, String doctorName) {

        this.patientName = patientName;
        this.age = age;
        this.disease = disease;
        this.doctorName = doctorName;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    @Override
    public String toString() {
        return "Patient ID = " + patientId +
               "\nPatient Name = " + patientName +
               "\nAge = " + age +
               "\nDisease = " + disease +
               "\nDoctor Name = " + doctorName;
    }
}