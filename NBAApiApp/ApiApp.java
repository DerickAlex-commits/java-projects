package cs1302.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * A JavaFX application that showcases two NBA-related RESTful JSON APIs:
 * the BallDontLie API for player lookup and the NBA Stats API for
 * season statistics.
 */
public class ApiApp extends Application {

    private Stage stage;
    private Scene scene;
    private VBox root;
    private TabPane tabPane;

    private PlayerSearchPane playerSearchPane;
    private PlayerCard playerCard;
    private StatsSearchPane statsSearchPane;
    private StatsCard statsCard;

    private static final String BDL_KEY = "1eca56c8-1754-4ff3-ad97-d04a1d01343b";
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new GsonBuilder().create();

    /**
     * Constructs an {@code ApiApp} object. This default (i.e., no argument)
     * constructor is executed in Step 2 of the JavaFX Application Life-Cycle.
     */
    public ApiApp() {
        root = new VBox();
    } // ApiApp

    /** {@inheritDoc} */
    @Override
    public void start(Stage stage) {
        this.stage = stage;
        playerSearchPane = new PlayerSearchPane();
        playerCard = new PlayerCard();
        statsSearchPane = new StatsSearchPane();
        statsCard = new StatsCard();
        VBox playerTab = new VBox(10, playerSearchPane, playerCard);
        playerTab.setStyle("-fx-padding: 10;");
        VBox statsTab = new VBox(10, statsSearchPane, statsCard);
        statsTab.setStyle("-fx-padding: 10;");
        Tab tab1 = new Tab("Player Finder", playerTab);
        tab1.setClosable(false);
        Tab tab2 = new Tab("Season Stats", statsTab);
        tab2.setClosable(false);
        tabPane = new TabPane(tab1, tab2);
        Label footer = new Label("Data provided by BallDontLie API and NBA Stats API");
        footer.setStyle("-fx-font-size: 10px; -fx-padding: 4;");
        root.getChildren().addAll(tabPane, footer);
        scene = new Scene(root, 620, 500);
        stage.setTitle("NBA App");
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.sizeToScene();
        stage.show();
        playerSearchPane.getSearchButton().setOnAction(e -> handlePlayerSearch());
        statsSearchPane.getSearchButton().setOnAction(e -> handleStatsSearch());
    } // start

    /**
     * Handles the player search button action for the BallDontLie API.
     * Sends an HTTP request and updates the player card with results.
     */
    private void handlePlayerSearch() {
        String query = playerSearchPane.getSearchField().getText().trim();
        if (query.isEmpty()) {
            showAlert("Please enter a player name.");
            return;
        } // if
        playerSearchPane.getSearchButton().setDisable(true);
        playerCard.reset();
        Thread thread = new Thread(() -> {
            try {
                String[] parts = query.split("\\s+");
                String lastName = parts[parts.length - 1];
                String encoded = URLEncoder.encode(lastName, StandardCharsets.UTF_8);
                String url = "https://api.balldontlie.io/v1/players?search=" + encoded;
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", BDL_KEY)
                    .build();
                HttpResponse<String> response =
                    httpClient.send(request, BodyHandlers.ofString());
                BallDontLieResponse result =
                    gson.fromJson(response.body(), BallDontLieResponse.class);
                String queryLower = query.toLowerCase();
                BallDontLiePlayer match = null;
                if (result.data != null) {
                    for (BallDontLiePlayer p : result.data) {
                        String fullName = (p.firstName + " " + p.lastName).toLowerCase();
                        if (fullName.contains(queryLower)) {
                            match = p;
                            break;
                        } // if
                    } // for
                } // if
                final BallDontLiePlayer found = match;
                if (found == null) {
                    Platform.runLater(() -> showAlert("No players found for: " + query));
                } else {
                    Platform.runLater(() -> playerCard.update(found));
                } // if
            } catch (Exception ex) {
                Platform.runLater(() -> showAlert("Error: " + ex.getMessage()));
            } finally {
                Platform.runLater(() ->
                    playerSearchPane.getSearchButton().setDisable(false));
            } // try
        });
        thread.setDaemon(true);
        thread.start();
    } // handlePlayerSearch

    /**
     * Handles the stats search button action for the NBA Stats API.
     * Sends an HTTP request and updates the stats card with results.
     */
    private void handleStatsSearch() {
        String name = statsSearchPane.getNameField().getText().trim();
        String season = statsSearchPane.getSeasonBox().getValue();
        if (name.isEmpty()) {
            showAlert("Please enter a player name.");
            return;
        } // if
        statsSearchPane.getSearchButton().setDisable(true);
        statsCard.reset();
        Thread thread = new Thread(() -> {
            try {
                String url = "https://api.server.nbaapi.com/api/playertotals"
                    + "?season=" + season
                    + "&page=1&pageSize=100";
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json")
                    .build();
                HttpResponse<String> response =
                    httpClient.send(request, BodyHandlers.ofString());
                NbaStatResponse result =
                    gson.fromJson(response.body(), NbaStatResponse.class);
                String nameLower = name.toLowerCase();
                NbaStatPlayer match = null;
                if (result.data != null) {
                    for (NbaStatPlayer p : result.data) {
                        if (p.playerName != null
                            && p.playerName.toLowerCase().contains(nameLower)) {
                            match = p;
                            break;
                        } // if
                    } // for
                } // if
                final NbaStatPlayer found = match;
                if (found == null) {
                    Platform.runLater(() -> showAlert("No stats found for: " + name));
                } else {
                    Platform.runLater(() -> statsCard.update(found));
                } // if
            } catch (Exception ex) {
                Platform.runLater(() -> showAlert("Error: " + ex.getMessage()));
            } finally {
                Platform.runLater(() ->
                    statsSearchPane.getSearchButton().setDisable(false));
            } // try
        });

        thread.setDaemon(true);
        thread.start();
    } // handleStatsSearch

    /**
     * Displays an informational alert dialog with the given message.
     *
     * @param message the message to display
     */
    private void showAlert(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("NBA App");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    } // showAlert

} // ApiApp
