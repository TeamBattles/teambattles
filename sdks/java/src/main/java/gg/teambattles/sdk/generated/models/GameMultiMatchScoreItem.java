package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * One match&apos;s single map score within a multi-match batch submission.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GameMultiMatchScoreItem implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Score for the creator team (integer, 0-1000).
     */
    private Integer creatorTeamScore;
    /**
     * Identifier of the map that was played.
     */
    private String mapId;
    /**
     * Zero-based index of the map within the series.
     */
    private Integer mapIndex;
    /**
     * ID of the match this map score belongs to.
     */
    private String matchId;
    /**
     * Score for the opponent (accepted) team (integer, 0-1000).
     */
    private Integer opponentTeamScore;
    /**
     * Optional per-player stats keyed by user ID.
     */
    private GameMultiMatchScoreItemPlayerStats playerStats;
    /**
     * Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
     */
    private ReachedObjectivesInput reachedObjectives;
    /**
     * Optional storage IDs for screenshots uploaded via POST /uploads/image-url. Preferred over screenshotUrls: each is validated (size, content-type, ownership) and resolved to a URL server-side. Send an ID within an hour after the upload.
     */
    private java.util.List<String> screenshotStorageIds;
    /**
     * Optional external screenshot URLs supporting the reported score. Each must be a public https URL. Prefer screenshotStorageIds (validated blobs) where possible.
     */
    private java.util.List<String> screenshotUrls;
    /**
     * Instantiates a new {@link GameMultiMatchScoreItem} and sets the default values.
     */
    public GameMultiMatchScoreItem() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GameMultiMatchScoreItem}
     */
    @jakarta.annotation.Nonnull
    public static GameMultiMatchScoreItem createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GameMultiMatchScoreItem();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return this.additionalData;
    }
    /**
     * Gets the creatorTeamScore property value. Score for the creator team (integer, 0-1000).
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("creatorTeamScore", (n) -> { this.setCreatorTeamScore(n.getIntegerValue()); });
        deserializerMap.put("mapId", (n) -> { this.setMapId(n.getStringValue()); });
        deserializerMap.put("mapIndex", (n) -> { this.setMapIndex(n.getIntegerValue()); });
        deserializerMap.put("matchId", (n) -> { this.setMatchId(n.getStringValue()); });
        deserializerMap.put("opponentTeamScore", (n) -> { this.setOpponentTeamScore(n.getIntegerValue()); });
        deserializerMap.put("playerStats", (n) -> { this.setPlayerStats(n.getObjectValue(GameMultiMatchScoreItemPlayerStats::createFromDiscriminatorValue)); });
        deserializerMap.put("reachedObjectives", (n) -> { this.setReachedObjectives(n.getObjectValue(ReachedObjectivesInput::createFromDiscriminatorValue)); });
        deserializerMap.put("screenshotStorageIds", (n) -> { this.setScreenshotStorageIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("screenshotUrls", (n) -> { this.setScreenshotUrls(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the mapId property value. Identifier of the map that was played.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMapId() {
        return this.mapId;
    }
    /**
     * Gets the mapIndex property value. Zero-based index of the map within the series.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMapIndex() {
        return this.mapIndex;
    }
    /**
     * Gets the matchId property value. ID of the match this map score belongs to.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMatchId() {
        return this.matchId;
    }
    /**
     * Gets the opponentTeamScore property value. Score for the opponent (accepted) team (integer, 0-1000).
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getOpponentTeamScore() {
        return this.opponentTeamScore;
    }
    /**
     * Gets the playerStats property value. Optional per-player stats keyed by user ID.
     * @return a {@link GameMultiMatchScoreItemPlayerStats}
     */
    @jakarta.annotation.Nullable
    public GameMultiMatchScoreItemPlayerStats getPlayerStats() {
        return this.playerStats;
    }
    /**
     * Gets the reachedObjectives property value. Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
     * @return a {@link ReachedObjectivesInput}
     */
    @jakarta.annotation.Nullable
    public ReachedObjectivesInput getReachedObjectives() {
        return this.reachedObjectives;
    }
    /**
     * Gets the screenshotStorageIds property value. Optional storage IDs for screenshots uploaded via POST /uploads/image-url. Preferred over screenshotUrls: each is validated (size, content-type, ownership) and resolved to a URL server-side. Send an ID within an hour after the upload.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getScreenshotStorageIds() {
        return this.screenshotStorageIds;
    }
    /**
     * Gets the screenshotUrls property value. Optional external screenshot URLs supporting the reported score. Each must be a public https URL. Prefer screenshotStorageIds (validated blobs) where possible.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getScreenshotUrls() {
        return this.screenshotUrls;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("creatorTeamScore", this.getCreatorTeamScore());
        writer.writeStringValue("mapId", this.getMapId());
        writer.writeIntegerValue("mapIndex", this.getMapIndex());
        writer.writeStringValue("matchId", this.getMatchId());
        writer.writeIntegerValue("opponentTeamScore", this.getOpponentTeamScore());
        writer.writeObjectValue("playerStats", this.getPlayerStats());
        writer.writeObjectValue("reachedObjectives", this.getReachedObjectives());
        writer.writeCollectionOfPrimitiveValues("screenshotStorageIds", this.getScreenshotStorageIds());
        writer.writeCollectionOfPrimitiveValues("screenshotUrls", this.getScreenshotUrls());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the creatorTeamScore property value. Score for the creator team (integer, 0-1000).
     * @param value Value to set for the creatorTeamScore property.
     */
    public void setCreatorTeamScore(@jakarta.annotation.Nullable final Integer value) {
        this.creatorTeamScore = value;
    }
    /**
     * Sets the mapId property value. Identifier of the map that was played.
     * @param value Value to set for the mapId property.
     */
    public void setMapId(@jakarta.annotation.Nullable final String value) {
        this.mapId = value;
    }
    /**
     * Sets the mapIndex property value. Zero-based index of the map within the series.
     * @param value Value to set for the mapIndex property.
     */
    public void setMapIndex(@jakarta.annotation.Nullable final Integer value) {
        this.mapIndex = value;
    }
    /**
     * Sets the matchId property value. ID of the match this map score belongs to.
     * @param value Value to set for the matchId property.
     */
    public void setMatchId(@jakarta.annotation.Nullable final String value) {
        this.matchId = value;
    }
    /**
     * Sets the opponentTeamScore property value. Score for the opponent (accepted) team (integer, 0-1000).
     * @param value Value to set for the opponentTeamScore property.
     */
    public void setOpponentTeamScore(@jakarta.annotation.Nullable final Integer value) {
        this.opponentTeamScore = value;
    }
    /**
     * Sets the playerStats property value. Optional per-player stats keyed by user ID.
     * @param value Value to set for the playerStats property.
     */
    public void setPlayerStats(@jakarta.annotation.Nullable final GameMultiMatchScoreItemPlayerStats value) {
        this.playerStats = value;
    }
    /**
     * Sets the reachedObjectives property value. Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
     * @param value Value to set for the reachedObjectives property.
     */
    public void setReachedObjectives(@jakarta.annotation.Nullable final ReachedObjectivesInput value) {
        this.reachedObjectives = value;
    }
    /**
     * Sets the screenshotStorageIds property value. Optional storage IDs for screenshots uploaded via POST /uploads/image-url. Preferred over screenshotUrls: each is validated (size, content-type, ownership) and resolved to a URL server-side. Send an ID within an hour after the upload.
     * @param value Value to set for the screenshotStorageIds property.
     */
    public void setScreenshotStorageIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.screenshotStorageIds = value;
    }
    /**
     * Sets the screenshotUrls property value. Optional external screenshot URLs supporting the reported score. Each must be a public https URL. Prefer screenshotStorageIds (validated blobs) where possible.
     * @param value Value to set for the screenshotUrls property.
     */
    public void setScreenshotUrls(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.screenshotUrls = value;
    }
}
