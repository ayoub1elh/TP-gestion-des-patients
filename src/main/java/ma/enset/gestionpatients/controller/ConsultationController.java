package ma.enset.gestionpatients.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import javafx.scene.control.cell.PropertyValueFactory;
import ma.enset.gestionpatients.dao.ConsultationDao;
import ma.enset.gestionpatients.dao.IConsultationDao;
import ma.enset.gestionpatients.dao.PatientDao;
import ma.enset.gestionpatients.entities.Consultation;
import ma.enset.gestionpatients.entities.Patient;
import ma.enset.gestionpatients.service.CabinetService;
import ma.enset.gestionpatients.service.ICabinetService;

import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class ConsultationController implements Initializable {

    @FXML
    public TableView<Consultation> tableConsultaion;
    @FXML
    private TableColumn<Consultation, Long> columnId;
    @FXML
    public TableColumn<Consultation, Date> columndateConsultation;
    @FXML
    public TableColumn<Consultation, Patient> columnPatient;
    @FXML
    public TableColumn<Consultation, String> columnDescription;

    @FXML
    public TextField textFieldConsultationSearch;
    @FXML
    private DatePicker dateConsultation;
    @FXML
    private ComboBox<Patient> comboPatient;
    @FXML
    private TextArea textAreaDescription;
    @FXML
    public Label labelSuccess;

    private ICabinetService icabinetService;
    private ObservableList<Patient> patients = FXCollections.observableArrayList();
    private ObservableList<Consultation> consultations = FXCollections.observableArrayList();
    private Consultation selectedConsultation;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        icabinetService = new CabinetService(new PatientDao(), new ConsultationDao());

        columnId.setCellValueFactory(new PropertyValueFactory<>("id"));
        columndateConsultation.setCellValueFactory(new PropertyValueFactory<>("DateConsultation"));
        columnPatient.setCellValueFactory(new PropertyValueFactory<>("Patient"));
        columnDescription.setCellValueFactory(new PropertyValueFactory<>("Description"));
        loadConsultations();
        comboPatient.setItems(patients);
        tableConsultaion.setItems(consultations);
//        loadConsultations();

        textFieldConsultationSearch.textProperty().addListener((
                observableValue, oldValue, newValue) -> {
            try {
                consultations.setAll(icabinetService.searchConsultationByQuery(newValue));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
        tableConsultaion.getSelectionModel().selectedItemProperty().addListener((
                observableValue, oldConsultation, newConsultation) -> {
            if(newConsultation != null){
                LocalDate localDate = newConsultation.getDateConsultation().toLocalDate();
                dateConsultation.setValue(localDate);
                textAreaDescription.setText(newConsultation.getDescription());
                comboPatient.setValue(newConsultation.getPatient());
                selectedConsultation = newConsultation;

            }
        });

    }

    private void loadConsultations() {
        consultations.setAll(icabinetService.getAllConsultations());
        patients.setAll(icabinetService.getAllPatients());
    }

    public void addConsultation() {

        Consultation consultation = new Consultation();
        consultation.setDescription(textAreaDescription.getText());
        consultation.setDateConsultation(Date.valueOf(dateConsultation.getValue()));
        consultation.setPatient(comboPatient.getSelectionModel().getSelectedItem());
        icabinetService.addConsultation(consultation);
        loadConsultations();
        labelSuccess.setText("La consultation a été ajouter");
    }

    public void deleteConsultation() {
        Consultation consultation = tableConsultaion.getSelectionModel().getSelectedItem();
        icabinetService.deleteConsultation(consultation);
        loadConsultations();
        labelSuccess.setText("La consultation a été supprimer");
    }

    public void updateConsultation(){
        LocalDate localDate = dateConsultation.getValue();
        Date sqlDate = (localDate != null) ? Date.valueOf(localDate) : null;

        selectedConsultation.setDateConsultation(sqlDate);
        selectedConsultation.setDescription(textAreaDescription.getText());
        selectedConsultation.setPatient(comboPatient.getSelectionModel().getSelectedItem());
        icabinetService.updateConsultation(selectedConsultation);
        loadConsultations();
        labelSuccess.setText("La consultation a été modifier");
    }

    public void searchByQuery() {
    }
}
