package cs1302.api;

import com.google.gson.annotations.SerializedName;

/**
 * Represents a player object returned by the BallDontLie API.
 */
public class BallDontLiePlayer {
    public int id;
    @SerializedName("first_name")
    public String firstName;
    @SerializedName("last_name")
    public String lastName;
    public String position;
    public String height;
    public String weight;
    public String college;
    public String country;
    public BallDontLieTeam team;
} // BallDontLiePlayer
