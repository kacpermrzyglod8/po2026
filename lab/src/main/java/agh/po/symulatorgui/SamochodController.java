package agh.po.symulatorgui;

import agh.po.symulator.Komponent;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;

public class SamochodController {
    @FXML private ComboBox<Samochod> samochodComboBox;
    @FXML private ImageView autoIcon;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;
    @FXML private Button biegMinusButton;
    @FXML private Button biegPlusButton;
    @FXML private ToggleButton sprzegloButton;
    @FXML private Button gazMinusButton;
    @FXML private Button gazPlusButton;

    @FXML private Label stanLabel;
    @FXML private Label obrotyLabel;
    @FXML private Label biegLabel;
    @FXML private Label sprzegloLabel;
    @FXML private Label pozycjaLabel;

    @FXML private Label silnikInfo;
    @FXML private Label maxObrotyInfo;
    @FXML private Label skrzyniaInfo;
    @FXML private Label iloscBiegowInfo;
    @FXML private Label sprzegloInfo;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod1; // samochód wybrany z listy

    @FXML
    private void initialize() {
        samochody.add(new Samochod("Fiat", "KR 12345",
                new Silnik("Fiat", "FIRE 1.2", 6000),
                new SkrzyniaBiegow("Fiat", "C514", 5, new Sprzeglo("Valeo", "V1")),
                new Pozycja(0, 0)));
        samochody.add(new Samochod("Audi", "KR 67890",
                new Silnik("Audi", "TFSI 2.0", 6500),
                new SkrzyniaBiegow("ZF", "Z6", 6, new Sprzeglo("Sachs", "S1")),
                new Pozycja(200, 150)));

        samochodComboBox.setItems(samochody);
        samochodComboBox.getSelectionModel().selectFirst();
        samochod1 = samochodComboBox.getSelectionModel().getSelectedItem();
        refresh();
    }

    @FXML
    private void onSamochodComboBox() {
        samochod1 = samochodComboBox.getSelectionModel().getSelectedItem();
        refresh();
    }

    @FXML
    private void onWlaczButton() {
        samochod1.wlacz();
        refresh();
    }

    @FXML
    private void onWylaczButton() {
        samochod1.wylacz();
        refresh();
    }

    @FXML
    private void onBiegMinusButton() {
        try {
            samochod1.getSkrzynia().zmniejszBieg();
        } catch (IllegalStateException e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onBiegPlusButton() {
        try {
            samochod1.getSkrzynia().zwiekszBieg();
        } catch (IllegalStateException e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onSprzegloButton() {
        if (sprzegloButton.isSelected()) {
            samochod1.getSkrzynia().getSprzeglo().wcisnij();
        } else {
            samochod1.getSkrzynia().getSprzeglo().zwolnij();
        }
        refresh();
    }

    @FXML
    private void onGazMinusButton() {
        samochod1.getSilnik().zmniejszObroty(200);
        refresh();
    }

    @FXML
    private void onGazPlusButton() {
        if (samochod1.getSilnik().getObroty() > 0) {
            samochod1.getSilnik().zwiekszObroty(200);
        } else {
            pokazBlad("Najpierw włącz silnik");
        }
        refresh();
    }

    private void refresh() {
        int obroty = samochod1.getSilnik().getObroty();
        stanLabel.setText(obroty > 0 ? "włączony" : "wyłączony");
        obrotyLabel.setText(String.valueOf(obroty));
        biegLabel.setText(String.valueOf(samochod1.getSkrzynia().getAktBieg()));
        sprzegloLabel.setText(samochod1.getSkrzynia().getSprzeglo().stanSprzegla() ? "wciśnięte" : "zwolnione");
        pozycjaLabel.setText(samochod1.getAktualnaPozycja().getX() + ", " + samochod1.getAktualnaPozycja().getY());

        silnikInfo.setText(opisKomponentu(samochod1.getSilnik()));
        maxObrotyInfo.setText(String.valueOf(samochod1.getSilnik().getMaxObroty()));
        skrzyniaInfo.setText(opisKomponentu(samochod1.getSkrzynia()));
        iloscBiegowInfo.setText(String.valueOf(samochod1.getSkrzynia().getIloscBiegow()));
        sprzegloInfo.setText(opisKomponentu(samochod1.getSkrzynia().getSprzeglo()));

        sprzegloButton.setSelected(samochod1.getSkrzynia().getSprzeglo().stanSprzegla());

        autoIcon.setTranslateX(samochod1.getAktualnaPozycja().getX());
        autoIcon.setTranslateY(samochod1.getAktualnaPozycja().getY());
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    private String opisKomponentu(Komponent k) {
        return k.getProducent() + " " + k.getModel();
    }
}
