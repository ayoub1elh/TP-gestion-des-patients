package ma.enset.gestionpatients.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import ma.enset.gestionpatients.dao.ConsultationDao;
import ma.enset.gestionpatients.dao.PatientDao;
import ma.enset.gestionpatients.entities.Patient;
import ma.enset.gestionpatients.service.CabinetService;
import ma.enset.gestionpatients.service.ICabinetService;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class PatientController implements Initializable {

    @FXML
    private Label labelSuccess;
    @FXML
    private TextField textFieldNom;
    @FXML
    private TextField textFieldPrenom;
    @FXML
    private TextField textFieldTel;
    @FXML
    private TextField textFieldSearch;
    @FXML
    private TableView<Patient> tablePatients;
    @FXML
    private TableColumn<Patient, Long> columnId;
    @FXML
    private TableColumn<Patient, String> columNom;
    @FXML
    private TableColumn<Patient, String> columnPrenom;
    @FXML
    private TableColumn<Patient, String> columnTel;

    private ICabinetService iCabinetService;
    private ObservableList<Patient> patients = FXCollections.observableArrayList();
    private Patient selectedPatient;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        iCabinetService = new CabinetService(new PatientDao(), new ConsultationDao());
        columnId.setCellValueFactory(new PropertyValueFactory<>("id"));
        columNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        columnPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        columnTel.setCellValueFactory(new PropertyValueFactory<>("tel"));

            tablePatients.setItems(patients);
            loadPatients();

            textFieldSearch.textProperty().addListener((
                    observableValue, oldValue, newValue) -> {
                try {
                    patients.setAll(iCabinetService.searchPatientsByQuery(newValue));
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            });
            tablePatients.getSelectionModel().selectedItemProperty().addListener((
                    observableValue, oldPatient, newPatient) -> {
                if(newPatient != null){
                textFieldNom.setText(newPatient.getNom());
                textFieldPrenom.setText(newPatient.getPrenom());
                textFieldTel.setText(newPatient.getTel());
                selectedPatient = newPatient;
                }
            });

    }

    public void addPatient() {
        Patient patient = new Patient();
        patient.setNom(textFieldNom.getText());
        patient.setPrenom(textFieldPrenom.getText());
        patient.setTel(textFieldTel.getText());

        iCabinetService.addPatient(patient);
        loadPatients();
        labelSuccess.setText("Le patient a été ajouter");
    }
    public void deletePatient() {
        Patient patient = tablePatients.getSelectionModel().getSelectedItem();
        iCabinetService.deletePatient(patient);
        loadPatients();
        labelSuccess.setText("Le patient a été  supprimer");
    }

    private void loadPatients() {
        patients.setAll(iCabinetService.getAllPatients());

    }

    public void updatePatient() {
        selectedPatient.setNom(textFieldNom.getText());
        selectedPatient.setPrenom(textFieldPrenom.getText());
        selectedPatient.setTel(textFieldTel.getText());

        iCabinetService.updatePatient(selectedPatient);
        loadPatients();
        labelSuccess.setText("Le patient a été modifier");
    }

    public void searchPatient(){

    };
}
