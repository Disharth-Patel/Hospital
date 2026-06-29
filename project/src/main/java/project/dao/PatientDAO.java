package project.dao;


import java.util.Collections;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import project.entity.Patient;
import project.util.HibernateUtil;

public class PatientDAO {

    public void addPatient(Patient patient) {
        Session session = openSessionSafe();
        if (session == null) return;

        Transaction tx = session.beginTransaction();

        session.save(patient);

        tx.commit();

        session.close();
    }

    public List<Patient> getAllPatients() {
        Session session = openSessionSafe();
        if (session == null) return Collections.emptyList();

        List<Patient> list = session.createQuery("from Patient", Patient.class).list();

        session.close();

        return list;
    }

    public Patient getPatientById(int id) {
        Session session = openSessionSafe();
        if (session == null) return null;

        Patient patient = session.get(Patient.class, id);

        session.close();

        return patient;
    }

    public void updatePatient(Patient patient) {
        Session session = openSessionSafe();
        if (session == null) return;

        Transaction tx = session.beginTransaction();

        session.update(patient);

        tx.commit();

        session.close();
    }

    public void deletePatient(int id) {
                Session session = openSessionSafe();
                if (session == null) return;

                Transaction tx = session.beginTransaction();

                Patient patient = session.get(Patient.class, id);

                if (patient != null) {
                        session.delete(patient);
                }

                tx.commit();

                session.close();
    }

        private Session openSessionSafe() {
                if (HibernateUtil.getFactory() == null) {
                        System.err.println("Unable to obtain Hibernate SessionFactory. Check database configuration and credentials.");
                        return null;
                }
                try {
                        return HibernateUtil.getFactory().openSession();
                } catch (Exception e) {
                        System.err.println("Failed to open Hibernate session: " + e.getMessage());
                        return null;
                }
        }
}