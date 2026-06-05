package cs1302.api;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * A custom component that provides input controls for searching
 * NBA players using the BallDontLie API.
 */
public class PlayerSearchPane extends VBox {

    private Label titleLabel;
    private Label searchLabel;
    private TextField searchField;
    private Button searchButton;

    /**
     * Constructs a {@code PlayerSearchPane} with input controls
     * for player search.
     */
    public PlayerSearchPane() {
        super(8);
        titleLabel = new Label("NBA Player Finder (BallDontLie API)");
        titleLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        searchLabel = new Label("Player Name:");
        searchField = new TextField();
        searchField.setPromptText("e.g. LeBron James");
        searchField.setPrefWidth(220);
        searchButton = new Button("Search");
        HBox inputRow = new HBox(8, searchLabel, searchField, searchButton);
        this.getChildren().addAll(titleLabel, inputRow);
        this.setStyle("-fx-padding: 10; -fx-border-color: #cccccc; -fx-border-radius: 5;");
    } // PlayerSearchPane

    /**
     * Returns the search text field.
     *
     * @return the player name text field
     */
    public TextField getSearchField() {
        return searchField;
    } // getSearchField

    /**
     * Returns the search button.
     *
     * @return the search button
     */
    public Button getSearchButton() {
        return searchButton;
    } // getSearchButton

} // PlayerSearchPane
