package com.example.atividadenoite.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MenuController {

    @FXML
    public void TelaLogin(ActionEvent event) throws IOException {
        // Volta para a tela de Login
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/atividadenoite/Login.fxml"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        // Ajuste o tamanho da cena para o tamanho do seu login (600x400)
        stage.setScene(new Scene(root, 600, 400));
        stage.setTitle("Login - RH Manager");
        stage.show();
    }
}