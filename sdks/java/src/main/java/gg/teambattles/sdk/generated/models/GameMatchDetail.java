package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Detailed match payload returned inside the game-developer match-detail response.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GameMatchDetail implements Parsable {
    /**
     * The acceptedTeam property
     */
    private GameDetailTeam acceptedTeam;
    /**
     * The acceptedTeamScore property
     */
    private Integer acceptedTeamScore;
    /**
     * Number of maps in the series (1, 3, 5, or 7, or 9 in a league that requires it).
     */
    private Integer bestOf;
    /**
     * Completion time (ISO 8601).
     */
    private String completedAt;
    /**
     * Creation time (ISO 8601).
     */
    private String createdAt;
    /**
     * The creatorTeam property
     */
    private GameDetailTeam creatorTeam;
    /**
     * The creatorTeamScore property
     */
    private Integer creatorTeamScore;
    /**
     * Game ID the match belongs to.
     */
    private String gameId;
    /**
     * Game mode identifier (from the match&apos;s gameModeId).
     */
    private String gameMode;
    /**
     * The id property
     */
    private String id;
    /**
     * League this match belongs to, if any (SP-7 league wave).
     */
    private String leagueId;
    /**
     * League season this match belongs to, if any.
     */
    private String leagueSeasonId;
    /**
     * Losing team ID once the match completes.
     */
    private String loserTeamId;
    /**
     * The match objectives each team reached, as confirmed when the match was completed. Both lists are empty before that and when nothing was confirmed.
     */
    private ReachedObjectivesOutput reachedObjectives;
    /**
     * Scheduled start time (ISO 8601).
     */
    private String scheduledAt;
    /**
     * Actual start time (ISO 8601).
     */
    private String startedAt;
    /**
     * Lifecycle status of a match.
     */
    private MatchStatus status;
    /**
     * Winning team ID once the match completes.
     */
    private String winnerTeamId;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GameMatchDetail}
     */
    @jakarta.annotation.Nonnull
    public static GameMatchDetail createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GameMatchDetail();
    }
    /**
     * Gets the acceptedTeam property value. The acceptedTeam property
     * @return a {@link GameDetailTeam}
     */
    @jakarta.annotation.Nullable
    public GameDetailTeam getAcceptedTeam() {
        return this.acceptedTeam;
    }
    /**
     * Gets the acceptedTeamScore property value. The acceptedTeamScore property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAcceptedTeamScore() {
        return this.acceptedTeamScore;
    }
    /**
     * Gets the bestOf property value. Number of maps in the series (1, 3, 5, or 7, or 9 in a league that requires it).
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getBestOf() {
        return this.bestOf;
    }
    /**
     * Gets the completedAt property value. Completion time (ISO 8601).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCompletedAt() {
        return this.completedAt;
    }
    /**
     * Gets the createdAt property value. Creation time (ISO 8601).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the creatorTeam property value. The creatorTeam property
     * @return a {@link GameDetailTeam}
     */
    @jakarta.annotation.Nullable
    public GameDetailTeam getCreatorTeam() {
        return this.creatorTeam;
    }
    /**
     * Gets the creatorTeamScore property value. The creatorTeamScore property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getCreatorTeamScore() {
        return this.creatorTeamScore;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("acceptedTeam", (n) -> { this.setAcceptedTeam(n.getObjectValue(GameDetailTeam::createFromDiscriminatorValue)); });
        deserializerMap.put("acceptedTeamScore", (n) -> { this.setAcceptedTeamScore(n.getIntegerValue()); });
        deserializerMap.put("bestOf", (n) -> { this.setBestOf(n.getIntegerValue()); });
        deserializerMap.put("completedAt", (n) -> { this.setCompletedAt(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("creatorTeam", (n) -> { this.setCreatorTeam(n.getObjectValue(GameDetailTeam::createFromDiscriminatorValue)); });
        deserializerMap.put("creatorTeamScore", (n) -> { this.setCreatorTeamScore(n.getIntegerValue()); });
        deserializerMap.put("gameId", (n) -> { this.setGameId(n.getStringValue()); });
        deserializerMap.put("gameMode", (n) -> { this.setGameMode(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("leagueId", (n) -> { this.setLeagueId(n.getStringValue()); });
        deserializerMap.put("leagueSeasonId", (n) -> { this.setLeagueSeasonId(n.getStringValue()); });
        deserializerMap.put("loserTeamId", (n) -> { this.setLoserTeamId(n.getStringValue()); });
        deserializerMap.put("reachedObjectives", (n) -> { this.setReachedObjectives(n.getObjectValue(ReachedObjectivesOutput::createFromDiscriminatorValue)); });
        deserializerMap.put("scheduledAt", (n) -> { this.setScheduledAt(n.getStringValue()); });
        deserializerMap.put("startedAt", (n) -> { this.setStartedAt(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(MatchStatus::forValue)); });
        deserializerMap.put("winnerTeamId", (n) -> { this.setWinnerTeamId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the gameId property value. Game ID the match belongs to.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGameId() {
        return this.gameId;
    }
    /**
     * Gets the gameMode property value. Game mode identifier (from the match&apos;s gameModeId).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGameMode() {
        return this.gameMode;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the leagueId property value. League this match belongs to, if any (SP-7 league wave).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeagueId() {
        return this.leagueId;
    }
    /**
     * Gets the leagueSeasonId property value. League season this match belongs to, if any.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeagueSeasonId() {
        return this.leagueSeasonId;
    }
    /**
     * Gets the loserTeamId property value. Losing team ID once the match completes.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLoserTeamId() {
        return this.loserTeamId;
    }
    /**
     * Gets the reachedObjectives property value. The match objectives each team reached, as confirmed when the match was completed. Both lists are empty before that and when nothing was confirmed.
     * @return a {@link ReachedObjectivesOutput}
     */
    @jakarta.annotation.Nullable
    public ReachedObjectivesOutput getReachedObjectives() {
        return this.reachedObjectives;
    }
    /**
     * Gets the scheduledAt property value. Scheduled start time (ISO 8601).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getScheduledAt() {
        return this.scheduledAt;
    }
    /**
     * Gets the startedAt property value. Actual start time (ISO 8601).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStartedAt() {
        return this.startedAt;
    }
    /**
     * Gets the status property value. Lifecycle status of a match.
     * @return a {@link MatchStatus}
     */
    @jakarta.annotation.Nullable
    public MatchStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the winnerTeamId property value. Winning team ID once the match completes.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWinnerTeamId() {
        return this.winnerTeamId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("acceptedTeam", this.getAcceptedTeam());
        writer.writeIntegerValue("acceptedTeamScore", this.getAcceptedTeamScore());
        writer.writeIntegerValue("bestOf", this.getBestOf());
        writer.writeStringValue("completedAt", this.getCompletedAt());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("creatorTeam", this.getCreatorTeam());
        writer.writeIntegerValue("creatorTeamScore", this.getCreatorTeamScore());
        writer.writeStringValue("gameId", this.getGameId());
        writer.writeStringValue("gameMode", this.getGameMode());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("leagueId", this.getLeagueId());
        writer.writeStringValue("leagueSeasonId", this.getLeagueSeasonId());
        writer.writeStringValue("loserTeamId", this.getLoserTeamId());
        writer.writeObjectValue("reachedObjectives", this.getReachedObjectives());
        writer.writeStringValue("scheduledAt", this.getScheduledAt());
        writer.writeStringValue("startedAt", this.getStartedAt());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("winnerTeamId", this.getWinnerTeamId());
    }
    /**
     * Sets the acceptedTeam property value. The acceptedTeam property
     * @param value Value to set for the acceptedTeam property.
     */
    public void setAcceptedTeam(@jakarta.annotation.Nullable final GameDetailTeam value) {
        this.acceptedTeam = value;
    }
    /**
     * Sets the acceptedTeamScore property value. The acceptedTeamScore property
     * @param value Value to set for the acceptedTeamScore property.
     */
    public void setAcceptedTeamScore(@jakarta.annotation.Nullable final Integer value) {
        this.acceptedTeamScore = value;
    }
    /**
     * Sets the bestOf property value. Number of maps in the series (1, 3, 5, or 7, or 9 in a league that requires it).
     * @param value Value to set for the bestOf property.
     */
    public void setBestOf(@jakarta.annotation.Nullable final Integer value) {
        this.bestOf = value;
    }
    /**
     * Sets the completedAt property value. Completion time (ISO 8601).
     * @param value Value to set for the completedAt property.
     */
    public void setCompletedAt(@jakarta.annotation.Nullable final String value) {
        this.completedAt = value;
    }
    /**
     * Sets the createdAt property value. Creation time (ISO 8601).
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the creatorTeam property value. The creatorTeam property
     * @param value Value to set for the creatorTeam property.
     */
    public void setCreatorTeam(@jakarta.annotation.Nullable final GameDetailTeam value) {
        this.creatorTeam = value;
    }
    /**
     * Sets the creatorTeamScore property value. The creatorTeamScore property
     * @param value Value to set for the creatorTeamScore property.
     */
    public void setCreatorTeamScore(@jakarta.annotation.Nullable final Integer value) {
        this.creatorTeamScore = value;
    }
    /**
     * Sets the gameId property value. Game ID the match belongs to.
     * @param value Value to set for the gameId property.
     */
    public void setGameId(@jakarta.annotation.Nullable final String value) {
        this.gameId = value;
    }
    /**
     * Sets the gameMode property value. Game mode identifier (from the match&apos;s gameModeId).
     * @param value Value to set for the gameMode property.
     */
    public void setGameMode(@jakarta.annotation.Nullable final String value) {
        this.gameMode = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the leagueId property value. League this match belongs to, if any (SP-7 league wave).
     * @param value Value to set for the leagueId property.
     */
    public void setLeagueId(@jakarta.annotation.Nullable final String value) {
        this.leagueId = value;
    }
    /**
     * Sets the leagueSeasonId property value. League season this match belongs to, if any.
     * @param value Value to set for the leagueSeasonId property.
     */
    public void setLeagueSeasonId(@jakarta.annotation.Nullable final String value) {
        this.leagueSeasonId = value;
    }
    /**
     * Sets the loserTeamId property value. Losing team ID once the match completes.
     * @param value Value to set for the loserTeamId property.
     */
    public void setLoserTeamId(@jakarta.annotation.Nullable final String value) {
        this.loserTeamId = value;
    }
    /**
     * Sets the reachedObjectives property value. The match objectives each team reached, as confirmed when the match was completed. Both lists are empty before that and when nothing was confirmed.
     * @param value Value to set for the reachedObjectives property.
     */
    public void setReachedObjectives(@jakarta.annotation.Nullable final ReachedObjectivesOutput value) {
        this.reachedObjectives = value;
    }
    /**
     * Sets the scheduledAt property value. Scheduled start time (ISO 8601).
     * @param value Value to set for the scheduledAt property.
     */
    public void setScheduledAt(@jakarta.annotation.Nullable final String value) {
        this.scheduledAt = value;
    }
    /**
     * Sets the startedAt property value. Actual start time (ISO 8601).
     * @param value Value to set for the startedAt property.
     */
    public void setStartedAt(@jakarta.annotation.Nullable final String value) {
        this.startedAt = value;
    }
    /**
     * Sets the status property value. Lifecycle status of a match.
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final MatchStatus value) {
        this.status = value;
    }
    /**
     * Sets the winnerTeamId property value. Winning team ID once the match completes.
     * @param value Value to set for the winnerTeamId property.
     */
    public void setWinnerTeamId(@jakarta.annotation.Nullable final String value) {
        this.winnerTeamId = value;
    }
}
