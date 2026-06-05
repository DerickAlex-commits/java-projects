package cs1302.api;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * A custom component that displays NBA player information
 * retrieved from the BallDontLie API.
 */
public class PlayerCard extends VBox {

    private Label titleLabel;
    private Label nameLabel;
    private Label positionLabel;
    private Label heightLabel;
    private Label weightLabel;
    private Label teamLabel;
    private Label collegeLabel;
    private Label countryLabel;

    /**
     * Constructs a {@code PlayerCard} with labels to display
     * player information.
     */
    public PlayerCard() {
        super(6);
        titleLabel = new Label("Player Info");
        titleLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");
        nameLabel = new Label("Name: --");
        positionLabel = new Label("Position: --");
        heightLabel = new Label("Height: --");
        weightLabel = new Label("Weight: --");
        teamLabel = new Label("Team: --");
        collegeLabel = new Label("College: --");
        countryLabel = new Label("Country: --");
        this.getChildren().addAll(
            titleLabel,
            nameLabel,
            positionLabel,
            heightLabel,
            weightLabel,
            teamLabel,
            collegeLabel,
            countryLabel
        );
        this.setStyle(
            "-fx-padding: 10; -fx-border-color: #3a86ff; "
            + "-fx-border-radius: 5; -fx-background-color: #f0f4ff;"
        );
    } // PlayerCard

    /**
     * Updates the card with the given player's information.
     *
     * @param player the player to display
     */
    public void update(BallDontLiePlayer player) {
        nameLabel.setText("Name: " + player.firstName + " " + player.lastName);
        positionLabel.setText("Position: "
            + (player.position == null || player.position.isEmpty() ? "N/A" : player.position));
        heightLabel.setText("Height: " + (player.height == null ? "N/A" : player.height));
        weightLabel.setText("Weight: "
            + (player.weight == null ? "N/A" : player.weight + " lbs"));
        if (player.team != null) {
            teamLabel.setText("Team: " + player.team.fullName);
        } else {
            teamLabel.setText("Team: N/A");
        } // if
        collegeLabel.setText("College: " + (player.college == null ? "N/A" : player.college));
        countryLabel.setText("Country: " + (player.country == null ? "N/A" : player.country));
    } // update

    /**
     * Resets all labels to their default placeholder values.
     */
    public void reset() {
        nameLabel.setText("Name: --");
        positionLabel.setText("Position: --");
        heightLabel.setText("Height: --");
        weightLabel.setText("Weight: --");
        teamLabel.setText("Team: --");
        collegeLabel.setText("College: --");
        countryLabel.setText("Country: --");
    } // reset

} // PlayerCard
