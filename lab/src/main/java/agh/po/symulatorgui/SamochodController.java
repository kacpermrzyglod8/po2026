package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;

public class SamochodController {
    @FXML private ComboBox<String> samochodComboBox;
    @FXML private ImageView autoIcon;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;
    @FXML private Button biegMinusButton;
    @FXML private Button biegPlusButton;
    @FXML private ToggleButton sprzegloButton;
    @FXML private Button gazButton;

    private Samochod samochod1 = new Samochod();

    @FXML
    private void onWlaczButton() {
        samochod1.wlacz();
        System.out.println(samochod1);
    }

    @FXML
    private void onWylaczButton() {
        samochod1.wylacz();
        System.out.println(samochod1);
    }

    @FXML
    private void onBiegMinusButton() {
    }

    @FXML
    private void onBiegPlusButton() {
    }

    @FXML
    private void onSprzegloButton() {
    }

    @FXML
    private void onGazButton() {
    }
}
