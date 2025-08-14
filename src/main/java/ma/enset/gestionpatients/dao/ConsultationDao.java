package ma.enset.gestionpatients.dao;

import ma.enset.gestionpatients.entities.Consultation;
import ma.enset.gestionpatients.entities.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultationDao implements IConsultationDao{
    @Override
    public void create(Consultation consultation) throws SQLException {
        Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(
                "INSERT INTO CONSULTATION (DATE_CONSULTATION,DESCRIPTION,ID_PATIENT)"+"VALUES (?,?,?)");
        statement.setDate(1,consultation.getDateConsultation());
        statement.setString(2,consultation.getDescription());
        statement.setLong(3,consultation.getPatient().getId());
        statement.executeUpdate();
    }

    @Override
    public void update(Consultation consultation) throws SQLException {
        Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(
                "UPDATE  CONSULTATION SET DATE_CONSULTATION=?,ID_PATIENT=?,DESCRIPTION=? WHERE ID_CONSULTATION=?");
        statement.setDate(1,consultation.getDateConsultation());
        statement.setLong(2,consultation.getPatient().getId());
        statement.setString(3,consultation.getDescription());
        statement.setLong(4,consultation.getId());
        statement.executeUpdate();
    }

    @Override
    public void delete(Consultation consultation)throws SQLException {
        Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(
                "DELETE FROM CONSULTATION WHERE ID_CONSULTATION = ? AND ID_PATIENT = ?");
        statement.setLong(1, consultation.getId());
        statement.setLong(2, consultation.getPatient().getId());
        statement.executeUpdate();
    }

    @Override
    public List<Consultation> findAll() throws SQLException {
        Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(
                "SELECT * FROM consultation"
        );

        ResultSet rs = statement.executeQuery();
        List<Consultation> consultations = new ArrayList<Consultation>();

        while(rs.next()){
            PatientDao patientDao = new PatientDao();
            Consultation consultation = new Consultation();
            consultation.setId(rs.getLong("ID_CONSULTATION"));
            consultation.setPatient(patientDao.findById(rs.getLong("ID_PATIENT")));
            consultation.setDateConsultation(rs.getDate("DATE_CONSULTATION"));
            consultation.setDescription(rs.getString("DESCRIPTION"));
            consultations.add(consultation);
        }
        return consultations;
    }

    // TODO: verify set patient
    @Override
    public Consultation findById(Long id) throws SQLException {
        Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(
                "SELECT * FROM CONSULTATION WHERE ID_CONSULTATION = ?"
        );
        statement.setLong(1, id);
        ResultSet rs = statement.executeQuery();
        Consultation consultation = new Consultation();
        if(rs.next()){
            consultation.setId(rs.getLong("ID_CONSULTATION"));
            consultation.setDateConsultation(rs.getDate("DATE_CONSULTATION"));
            consultation.setPatient(new PatientDao().findById(rs.getLong("ID_PATIENT")));
            consultation.setDescription(rs.getString("DESCRIPTION"));
        }
        return consultation;
    }


    // TODO: sql statement should be an inner join between patient table and consultstion table
    @Override
    public List<Consultation> searchByQuery(String query) throws SQLException {
        Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(
                "SELECT * FROM CONSULTATION C JOIN PATIENTS P ON C.ID_PATIENT  WHERE C.ID_PATIENT = P.ID_PATIENT AND  (P.NOM LIKE ? OR P.PRENOM LIKE ?) "
        );
        statement.setString(1, "%"+query+"%");
        statement.setString(2, "%"+query+"%");
        ResultSet rs = statement.executeQuery();
        List<Consultation> consultations = new ArrayList<Consultation>();
        while(rs.next()){
            Consultation consultation = new Consultation();
            consultation.setId(rs.getLong("ID_CONSULTATION"));
            consultation.setDateConsultation(rs.getDate("DATE_CONSULTATION"));
            consultation.setPatient(new PatientDao().findById(rs.getLong("ID_PATIENT")));
            consultation.setDescription(rs.getString("DESCRIPTION"));
            consultations.add(consultation);
        }
        return consultations;
    }
}
