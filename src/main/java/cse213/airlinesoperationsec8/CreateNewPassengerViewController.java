package cse213.airlinesoperationsec8;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;

public class CreateNewPassengerViewController
{
    @javafx.fxml.FXML
    private RadioButton transRadioButton;
    @javafx.fxml.FXML
    private TextField nIdTextField;
    @javafx.fxml.FXML
    private RadioButton femaleRadioButton;
    @javafx.fxml.FXML
    private TextField emailTextField;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private RadioButton maleRadioButton;
    @javafx.fxml.FXML
    private TextField ppNoTextField;
    @javafx.fxml.FXML
    private DatePicker dobDatePicker;
    @javafx.fxml.FXML
    private TextArea addressTextArea;
    @javafx.fxml.FXML
    private TextField mobileTextField;

    ArrayList<Integer> intList;
    ArrayList<Passenger> passengerList;
    ToggleGroup tg1;
    @javafx.fxml.FXML
    private ComboBox<String> genderToFilterComboBox;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> ppNoTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> nameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> genderTableColumn;
    @javafx.fxml.FXML
    //private TableColumn<Passenger,String> nidTableColumn;
    private TableColumn<Passenger,Long> nidTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> mobileTableColumn;
    @javafx.fxml.FXML
    private TableView<Passenger> passengerTableView;
    @javafx.fxml.FXML
    private TableColumn<Passenger,LocalDate> dobTableColumn;
    //private TableColumn<Passenger,String> dobTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> emailTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> addressTableColumn;
    @javafx.fxml.FXML
    private Button genderCountButton;

    @javafx.fxml.FXML
    public void initialize() {
        tg1 = new ToggleGroup();
        maleRadioButton.setToggleGroup(tg1);
        femaleRadioButton.setToggleGroup(tg1);
        transRadioButton.setToggleGroup(tg1);
        passengerList = new ArrayList<Passenger>();
        genderToFilterComboBox.getItems().addAll("ALL", "Male", "Female", "TransGender");

        nidTableColumn.setCellValueFactory(new PropertyValueFactory<Passenger,Long>("nId"));
        ppNoTableColumn.setCellValueFactory(new PropertyValueFactory<Passenger,String>("ppNo"));
        nameTableColumn.setCellValueFactory(new PropertyValueFactory<Passenger,String>("name"));
        emailTableColumn.setCellValueFactory(new PropertyValueFactory<Passenger,String>("email"));
        mobileTableColumn.setCellValueFactory(new PropertyValueFactory<Passenger,String>("phone"));
        dobTableColumn.setCellValueFactory(new PropertyValueFactory<Passenger,LocalDate>("dob"));
        addressTableColumn.setCellValueFactory(new PropertyValueFactory<Passenger,String>("address"));
        genderTableColumn.setCellValueFactory(new PropertyValueFactory<Passenger,String>("gender"));

    }

    @javafx.fxml.FXML
    public void createNewPassengerButtonOnAction(ActionEvent actionEvent) {
        //passengerList = new ArrayList<Passenger>();
        /*
        Passenger p1 = new Passenger(), p2;
        //Passenger p2;
        //...


        Passenger p;

        */
        String gender = "";
        if(maleRadioButton.isSelected()) {
            gender = "Male";
        }
        else if(femaleRadioButton.isSelected())
            gender = "Female";
        else if(transRadioButton.isSelected())
        gender = "TransGender";
        //p2 = new Passenger();

        passengerList.add(
                new Passenger(
                    Long.parseLong(nIdTextField.getText()),
                    nameTextField.getText(),
                    ppNoTextField.getText(),
                    gender,
                    addressTextArea.getText(),
                    emailTextField.getText(),
                    mobileTextField.getText(),
                    dobDatePicker.getValue(),
                        1234
                )
        );

        nameTextField.clear(); nIdTextField.clear();
        emailTextField.clear();ppNoTextField.clear();
        mobileTextField.clear(); addressTextArea.clear();
        if(maleRadioButton.isSelected()) maleRadioButton.setSelected(false);
        if(femaleRadioButton.isSelected()) femaleRadioButton.setSelected(false);
        if(transRadioButton.isSelected()) transRadioButton.setSelected(false);


        /*
        //System.out.println("Passenger 1:");
        //System.out.println(p1.toString());

        //System.out.println("\nPassenger 2:");
        //System.out.println(p2.toString());

        System.out.println("passenger 1:");
        p.showPassengerInfo();
        //System.out.println("\npassenger 2:");
        //p2.showPassengerInfo("\n");
        //System.out.println("\npassenger 1:");
        //p1.showPassengerInfo(";");

        System.out.println("Name of passenger one has" + p1.getName().length() + " characters");
        */
    }

    @javafx.fxml.FXML
    public void showFilteredPassengerButtonOnAction(ActionEvent actionEvent) {
        /*
        String str = "";
        String selectedGenderToFilter = genderToFilterComboBox.getValue();

        if(selectedGenderToFilter.equals("ALL")) {
            for (Passenger p : passengerList) {
                str += p.toString() + "\n\n";
            }
        }
        else{
            for (Passenger p : passengerList) {
                if( selectedGenderToFilter.equals(p.getGender()) ){
                    str += p.toString() + "\n\n";
                }
            }
        }

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText("ALL Passenger Info:");
        a.setContentText(str);
        a.showAndWait();
    }
     */

        String selectedGenderToFilter = genderToFilterComboBox.getValue();
        passengerTableView.getItems().clear();
        if(selectedGenderToFilter.equals("ALL")) {
            for (Passenger p : passengerList) {
                passengerTableView.getItems().add(p);
            }
        }
        else{
            for (Passenger p : passengerList) {
                if( selectedGenderToFilter.equals(p.getGender()) ){
                    passengerTableView.getItems().add(p);
                }
            }
        }
    }

    @javafx.fxml.FXML
    public void showSelectedPassengerInToNewWindowButtonOnAction(ActionEvent actionEvent) {

        try {
            FXMLLoader myFxmlLoader = new FXMLLoader(MainApplicationClass2.class.getResource("ShowAPassengerInfoView.fxml"));
            Scene scene = new Scene(myFxmlLoader.load());
            //Stage duplicateStage =  (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            Stage nextStage =  new Stage();
            //duplicateStage.setTitle("Gender Count!");
            nextStage.setTitle("Aircraft Details");
            nextStage.setScene(scene);

            //Passenger p = passengerTableView.getSelectionModel().getSelectedItem();
            //ShowAPassengerInfoViewController controller = new ShowAPassengerInfoViewController();
            //ShowAPassengerInfoViewController controller = myFxmlLoader.getController();
            //controller.receivePassenger(p);

            nextStage.show();
        }
        catch(Exception e){
            //
        }


    }

    @javafx.fxml.FXML
    public void showLoadedGenderCountOnSameindowButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MainApplicationClass2.class.getResource("ShowLoadedGenderCountView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            //Stage duplicateStage =  (Stage)(Node)(actionEvent.getSource()).getScene().getWondow();;
            Stage duplicateStage =  (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            duplicateStage.setTitle("Gender Count!");
            duplicateStage.setScene(scene);
            duplicateStage.show();
        }
        catch(Exception e){
            //
        }
    }



    @javafx.fxml.FXML
    public void showLoadedGenderCountOnSameindowButtonOnMouseClicked(Event event) {
        try {
            //FXMLLoader fxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("ShowLoadedGenderCountView.fxml"));
            //Scene scene = new Scene(fxmlLoader.load());
            //Stage duplicateStage =  (Stage)((Node)(event.getSource()).getScene().getWindow());
            //duplicateStage.setTitle("Hello!");
            //duplicateStage.setScene(scene);
            //duplicateStage.show();
        }
        catch(Exception e){
            //
        }
    }



}