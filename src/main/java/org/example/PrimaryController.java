package org.example;

import java.sql.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;

public class PrimaryController {

    public BorderPane borderPane;
    public ButtonBar bottonBar;
    public Button newButton;
    public Button updateButton;
    public Button deleteButton;
    public Button firstButton;
    public Button previousButton;
    public Button lastButton;
    public Button nextButton;
    public Label titleLabel;
    public FlowPane flowPane;
    public Label idLabel;
    public TextField idField;
    public Label firstNameLabel;
    public TextField firstNameField;
    public Label middleNameLabel;
    public TextField middleNameField;
    public Label lastNameLabel;
    public TextField lastNameField;
    public Label emailLabel;
    public TextField emailField;
    public Label phoneLabel;
    public TextField phoneField;

    Connection connection = DbConnection.getConnection();
    public ResultSet resultSet;
    Statement statement;
    PreparedStatement preparedStatement;
    public int currId;

    public void initialize() {
        try {
            statement = connection.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            resultSet = statement.executeQuery("select * from java_emp");
            resultSet.last();
            currId = resultSet.getInt("id");
            resultSet.first();
            dataSetter();

        }catch (Exception ex){
            ex.printStackTrace();
        }

    }
    public void dataSetter() {
        try{
            idField.setText(String.valueOf(resultSet.getInt("id")));
            firstNameField.setText(resultSet.getString("first_name"));
            middleNameField.setText(resultSet.getString("middle_name"));
            lastNameField.setText(resultSet.getString("last_name"));
            emailField.setText(resultSet.getString("email"));
            phoneField.setText(resultSet.getString("phone"));
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
    public void handlePrevious(ActionEvent actionEvent) {
        try {
            resultSet.previous();
            dataSetter();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void handleLast(ActionEvent actionEvent) {
        try {
            resultSet.last();
            dataSetter();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void handleNew(ActionEvent actionEvent) {
        if(newButton.getText().equals("New")){
            currId++;
            idField.setText(currId+"");
            firstNameField.clear();
            middleNameField.clear();
            lastNameField.clear();
            emailField.clear();
            phoneField.clear();
            firstNameField.editableProperty().setValue(true);
            middleNameField.editableProperty().setValue(true);
            lastNameField.editableProperty().setValue(true);
            emailField.editableProperty().setValue(true);
            phoneField.editableProperty().setValue(true);
            newButton.setDefaultButton(true);
            deleteButton.setDisable(true);
            previousButton.setDisable(true);
            firstButton.setDisable(true);
            lastButton.setDisable(true);
            updateButton.setDisable(true);
            nextButton.setDisable(true);

            newButton.setText("Save");


        }else if(newButton.getText().equals("Save")){
            try {
                preparedStatement = connection.prepareStatement("insert into java_emp values(?,?,?,?,?,?)");
                preparedStatement.setInt(1, Integer.parseInt(idField.getText()));
                preparedStatement.setString(2, firstNameField.getText());
                preparedStatement.setString(3, middleNameField.getText());
                preparedStatement.setString(4, lastNameField.getText());
                preparedStatement.setString(5, emailField.getText());
                preparedStatement.setString(6, phoneField.getText());
                preparedStatement.executeUpdate();
                preparedStatement.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            newButton.setText("New");
            nextButton.setDefaultButton(false);

            deleteButton.setDisable(false);
            previousButton.setDisable(false);
            firstButton.setDisable(false);
            lastButton.setDisable(false);
            updateButton.setDisable(false);
            nextButton.setDisable(false);
            firstNameField.editableProperty().setValue(false);
            middleNameField.editableProperty().setValue(false);
            lastNameField.editableProperty().setValue(false);
            emailField.editableProperty().setValue(false);
            phoneField.editableProperty().setValue(false);

            initialize();

        }
    }

    public void handleUpdate(ActionEvent actionEvent) {
        if(updateButton.getText().equals("Update")){
            firstNameField.editableProperty().setValue(true);
            middleNameField.editableProperty().setValue(true);
            lastNameField.editableProperty().setValue(true);
            emailField.editableProperty().setValue(true);
            phoneField.editableProperty().setValue(true);
            nextButton.setDisable(true);
            deleteButton.setDisable(true);
            previousButton.setDisable(true);
            firstButton.setDisable(true);
            lastButton.setDisable(true);
            newButton.setDisable(true);

            updateButton.setDefaultButton(true);
            updateButton.setText("Save");
        }else if(updateButton.getText().equals("Save")){
            try {
                preparedStatement = connection.prepareStatement("update java_emp " +
                        "set first_name = ?, " +
                        "middle_name = ?, " +
                        "last_name = ?, " +
                        "email = ?, " +
                        "phone = ? " +
                        " where id = ?");
                preparedStatement.setString(1, firstNameField.getText());
                preparedStatement.setString(2, middleNameField.getText());
                preparedStatement.setString(3, lastNameField.getText());
                preparedStatement.setString(4, emailField.getText());
                preparedStatement.setString(5, phoneField.getText());
                preparedStatement.setInt(6, resultSet.getInt("id"));
                preparedStatement.executeUpdate();
                preparedStatement.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            updateButton.setText("Update");
            updateButton.setDefaultButton(false);

            nextButton.setDisable(false);
            deleteButton.setDisable(false);
            previousButton.setDisable(false);
            firstButton.setDisable(false);
            lastButton.setDisable(false);
            newButton.setDisable(false);
            firstNameField.editableProperty().setValue(false);
            middleNameField.editableProperty().setValue(false);
            lastNameField.editableProperty().setValue(false);
            emailField.editableProperty().setValue(false);
            phoneField.editableProperty().setValue(false);

            initialize();

        }
    }

    public void handleDelete(ActionEvent actionEvent) {
        try  {
            preparedStatement = connection.prepareStatement("delete from java_emp where id = ?");
            preparedStatement.setInt(1, resultSet.getInt("id"));
            preparedStatement.executeUpdate();
            initialize();
            preparedStatement.close();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void handleFirst(ActionEvent actionEvent) {
        try {
            resultSet.first();
            dataSetter();
        } catch (SQLException e) {}
    }
    public void handleNext(ActionEvent actionEvent) {
        try {
            resultSet.next();
            dataSetter();
        } catch (SQLException e) {}
    }
}
