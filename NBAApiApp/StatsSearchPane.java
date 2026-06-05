package cs1302.api;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * A custom component that provides input controls for searching
 * NBA player statistics using the NBA Stats API.
 */
public class StatsSearchPane extends VBox {

    private Label titleLabel;
    private Label nameLabel;
    private Label seasonLabel;
    private TextField nameField;
    private ComboBox<String> seasonBox;
    private Button searchButton;

    /**
     * Constructs a {@code StatsSearchPane} with input controls
     * for player stats search.
     */
    public StatsSearchPane() {
        super(8);
        titleLabel = new Label("NBA Season Stats (NBA Stats API)");
        titleLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        nameLabel = new Label("Player Name:");
        nameField = new TextField();
        nameField.setPromptText("e.g. Stephen Curry");
        nameField.setPrefWidth(180);
        seasonLabel = new Label("Season:");
        seasonBox = new ComboBox<>();
        seasonBox.getItems().addAll(
            "2024", "2023", "2022", "2021", "2020",
            "2019", "2018", "2017", "2016", "2015"
        );
        seasonBox.setValue("2024");
        searchButton = new Button("Get Stats");
        HBox row1 = new HBox(8, nameLabel, nameField);
        HBox row2 = new HBox(8, seasonLabel, seasonBox, searchButton);
        this.getChildren().addAll(titleLabel, row1, row2);
        this.setStyle("-fx-padding: 10; -fx-border-color: #cccccc; -fx-border-radius: 5;");
    } // StatsSearchPane

    /**
     * Returns the player name text field.
     *
     * @return the name text field
     */
    public TextField getNameField() {
        return nameField;
    } // getNameField

    /**
     * Returns the season combo box.
     *
     * @return the season combo box
     */
    public ComboBox<String> getSeasonBox() {
        return seasonBox;
    } // getSeasonBox

    /**
     * Returns the search button.
     *
     * @return the search button
     */
    public Button getSearchButton() {
        return searchButton;
    } // getSearchButton

} // StatsSearchPane
