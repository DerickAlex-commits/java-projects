package cs1302.api;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * A custom component that displays NBA player season statistics
 * retrieved from the NBA Stats API.
 */
public class StatsCard extends VBox {

    private Label titleLabel;
    private Label nameLabel;
    private Label teamLabel;
    private Label seasonLabel;
    private Label gamesLabel;
    private Label pointsLabel;
    private Label reboundsLabel;
    private Label assistsLabel;
    private Label fgLabel;
    private Label threeLabel;
    private Label stealsLabel;
    private Label blocksLabel;

    /**
     * Constructs a {@code StatsCard} with labels to display
     * player season statistics.
     */
    public StatsCard() {
        super(6);
        titleLabel = new Label("Season Stats");
        titleLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");
        nameLabel = new Label("Player: --");
        teamLabel = new Label("Team: --");
        seasonLabel = new Label("Season: --");
        gamesLabel = new Label("Games Played: --");
        pointsLabel = new Label("Points Per Game: --");
        reboundsLabel = new Label("Rebounds Per Game: --");
        assistsLabel = new Label("Assists Per Game: --");
        fgLabel = new Label("Field Goal %: --");
        threeLabel = new Label("3-Point %: --");
        stealsLabel = new Label("Steals Per Game: --");
        blocksLabel = new Label("Blocks Per Game: --");
        this.getChildren().addAll(
            titleLabel,
            nameLabel,
            teamLabel,
            seasonLabel,
            gamesLabel,
            pointsLabel,
            reboundsLabel,
            assistsLabel,
            fgLabel,
            threeLabel,
            stealsLabel,
            blocksLabel
        );
        this.setStyle(
            "-fx-padding: 10; -fx-border-color: #ff6b35; "
            + "-fx-border-radius: 5; -fx-background-color: #fff4f0;"
        );
    } // StatsCard

    /**
     * Updates the card with the given player's season statistics.
     *
     * @param player the player stats to display
     */
    public void update(NbaStatPlayer player) {
        nameLabel.setText("Player: " + player.playerName);
        teamLabel.setText("Team: " + (player.team == null ? "N/A" : player.team));
        seasonLabel.setText("Season: " + player.season);
        gamesLabel.setText("Games Played: " + player.games);
        pointsLabel.setText("Points Per Game: " + player.getPointsPerGame());
        reboundsLabel.setText("Rebounds Per Game: " + player.getReboundsPerGame());
        assistsLabel.setText("Assists Per Game: " + player.getAssistsPerGame());
        fgLabel.setText("Field Goal %: "
            + String.format("%.1f%%", player.fieldPercent * 100));
        threeLabel.setText("3-Point %: "
            + String.format("%.1f%%", player.threePercent * 100));
        stealsLabel.setText("Steals Per Game: " + player.getStealsPerGame());
        blocksLabel.setText("Blocks Per Game: " + player.getBlocksPerGame());
    } // update

    /**
     * Resets all labels to their default placeholder values.
     */
    public void reset() {
        nameLabel.setText("Player: --");
        teamLabel.setText("Team: --");
        seasonLabel.setText("Season: --");
        gamesLabel.setText("Games Played: --");
        pointsLabel.setText("Points Per Game: --");
        reboundsLabel.setText("Rebounds Per Game: --");
        assistsLabel.setText("Assists Per Game: --");
        fgLabel.setText("Field Goal %: --");
        threeLabel.setText("3-Point %: --");
        stealsLabel.setText("Steals Per Game: --");
        blocksLabel.setText("Blocks Per Game: --");
    } // reset

} // StatsCard
