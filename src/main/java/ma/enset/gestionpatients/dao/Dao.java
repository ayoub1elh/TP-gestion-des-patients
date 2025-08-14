package ma.enset.gestionpatients.dao;

import java.sql.SQLException;
import java.util.List;

public interface Dao <E, U>{
    public void create(E e) throws SQLException;
    public void update(E e) throws SQLException;
    public void delete(E e) throws SQLException;
    List<E>findAll() throws SQLException;
    E findById(U id) throws SQLException;
}
