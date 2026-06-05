package cs1302.api;

/**
 * Represents a player stats object returned by the NBA Stats API.
 */
public class NbaStatPlayer {
    public String playerName;
    public String position;
    public int age;
    public int games;
    public double points;
    public double totalRb;
    public double assists;
    public double fieldPercent;
    public double threePercent;
    public double ft;
    public double steals;
    public double blocks;
    public String team;
    public int season;

    /**
     * Returns points per game calculated from season totals.
     *
     * @return points per game
     */
    public double getPointsPerGame() {
        return games > 0 ? Math.round((points / games) * 10.0) / 10.0 : 0;
    } // getPointsPerGame

    /**
     * Returns rebounds per game calculated from season totals.
     *
     * @return rebounds per game
     */
    public double getReboundsPerGame() {
        return games > 0 ? Math.round((totalRb / games) * 10.0) / 10.0 : 0;
    } // getReboundsPerGame

    /**
     * Returns assists per game calculated from season totals.
     *
     * @return assists per game
     */
    public double getAssistsPerGame() {
        return games > 0 ? Math.round((assists / games) * 10.0) / 10.0 : 0;
    } // getAssistsPerGame

    /**
     * Returns steals per game calculated from season totals.
     *
     * @return steals per game
     */
    public double getStealsPerGame() {
        return games > 0 ? Math.round((steals / games) * 10.0) / 10.0 : 0;
    } // getStealsPerGame

    /**
     * Returns blocks per game calculated from season totals.
     *
     * @return blocks per game
     */
    public double getBlocksPerGame() {
        return games > 0 ? Math.round((blocks / games) * 10.0) / 10.0 : 0;
    } // getBlocksPerGame

} // NbaStatPlayer
