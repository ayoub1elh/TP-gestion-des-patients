package ma.enset.gestionpatients.dao;

import ma.enset.gestionpatients.entities.Consultation;
import ma.enset.gestionpatients.entities.Patient;

import java.sql.SQLException;
import java.util.List;

public interface IConsultationDao extends Dao<Consultation, Long>{
    List<Consultation> searchByQuery(String query) throws SQLException;

}
