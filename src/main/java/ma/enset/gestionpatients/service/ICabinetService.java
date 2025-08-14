package ma.enset.gestionpatients.service;

import ma.enset.gestionpatients.entities.Consultation;
import ma.enset.gestionpatients.entities.Patient;

import java.sql.SQLException;
import java.util.List;

public interface ICabinetService {

    void addPatient(Patient patient) ;
    void updatePatient(Patient patient);
    void deletePatient(Patient patient);
    List<Patient> getAllPatients();
    Patient getPatientById(Long id);
    List<Patient> searchPatientsByQuery(String query) throws SQLException;
    void addConsultation(Consultation consultation);
    void updateConsultation(Consultation consultation);
    void deleteConsultation(Consultation consultation);
    List<Consultation> getAllConsultations();
    Consultation getConsultation(Long id);
    List<Consultation> searchConsultationByQuery(String query) throws SQLException;

}
