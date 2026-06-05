package cs1302.api;

import com.google.gson.annotations.SerializedName;

/**
 * Represents a team object returned by the BallDontLie API.
 */
public class BallDontLieTeam {
    public String abbreviation;
    public String city;
    public String name;
    @SerializedName("full_name")
    public String fullName;
} // BallDontLieTeam
