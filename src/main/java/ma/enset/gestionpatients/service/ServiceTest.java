package ma.enset.gestionpatients.service;

import ma.enset.gestionpatients.dao.ConsultationDao;
import ma.enset.gestionpatients.dao.PatientDao;
import ma.enset.gestionpatients.entities.Consultation;
import ma.enset.gestionpatients.entities.Patient;

import java.sql.SQLException;
import java.util.List;

public class ServiceTest {
    public static void main(String[] args) {
       ICabinetService  iCabinetService = new CabinetService(new PatientDao(),new ConsultationDao());
//       Patient patient = new Patient();
//
//       patient.setNom("Bono");
//       patient.setPrenom("Yassine");
//       patient.setTel("987654321");
//
//       iCabinetService.addPatient(patient);

//        List<Patient> patients = iCabinetService.getAllPatients();
//        patients.forEach(patient -> System.out.println(patient));


//        Patient patient = iCabinetService.getPatientById(1L);
////        System.out.println(patient);
//        patient.setTel("12121212");
//        iCabinetService.updatePatient(patient);


        List<Consultation> consultations = iCabinetService.getAllConsultations();
        consultations.forEach(consultation -> System.out.println("consultation"+consultation));

    }
}
