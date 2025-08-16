package controller;

import java.io.IOException;

import com.jfoenix.controls.JFXButton;

import javafx.fxml.FXML;
import javafx.stage.Stage;

public class FormaPago {

	@FXML
	private JFXButton btnEfectivo;
	@FXML
	private JFXButton btnDebito;
	@FXML
	private JFXButton btnCredito;
	@FXML
	private JFXButton btnCobrar;
	@FXML
	private JFXButton btnCancelar;
	
	private Stage stage;
	
	public String[] dev = new String[2];

	@FXML
	public void initialize() throws IOException {
		
		dev[0] = "FALSE";
		dev[1] = null; 
		
		btnEfectivo.setOnAction(e -> {
			btnEfectivo.setDefaultButton(true);
			dev[1] = "EFECTIVO";
		});
		
		btnDebito.setOnAction(e -> {
			btnDebito.setDefaultButton(true);
			dev[1] = "TARJETA DE DÉBITO";
		});
		
		btnCredito.setOnAction(e -> {
			btnCredito.setDefaultButton(true);
			dev[1] = "TARJETA DE CRÉDITO";
		});
		
		btnCobrar.setOnAction(e -> {
			dev[0] = "TRUE";			
			stage.close();
		});
		
		btnCancelar.setOnAction(e -> {
			stage.close();
		});
	}

	/**
     * Sets the stage of this dialog.
     *
     * @param dialogStage
     */
    public void setDialogStage(Stage stage) {
        this.stage = stage;
    }
	
	
}