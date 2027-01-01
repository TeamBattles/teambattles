package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * A single map&apos;s score entry.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MapScoreItem implements Parsable {
    /**
     * The confirmedBy property
     */
    private ScoreConfirmer confirmedBy;
    /**
     * Creation time (ISO 8601).
     */
    private String createdAt;
    /**
     * The creatorTeamScore property
     */
    private Integer creatorTeamScore;
    /**
     * The mapId property
     */
    private String mapId;
    /**
     * The mapIndex property
     */
    private Integer mapIndex;
    /**
     * The opponentTeamScore property
     */
    private Integer opponentTeamScore;
    /**
     * CONFIRMED or PENDING.
     */
    private String scoreStatus;
    /**
     * The screenshotUrls property
     */
    private java.util.List<String> screenshotUrls;
    /**
     * The submittedBy property
     */
    private ScoreSubmitter submittedBy;
    /**
     * Names this submission of the score. It changes each time a team sends the score again. Send it along when you confirm the score, so that you confirm no other one.
     */
    private String version;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MapScoreItem}
     */
    @jakarta.annotation.Nonnull
    public static MapScoreItem createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MapScoreItem();
    }
    /**
     * Gets the confirmedBy property value. The confirmedBy property
     * @return a {@link ScoreConfirmer}
     */
    @jakarta.annotation.Nullable
    public ScoreConfirmer getConfirmedBy() {
        return this.confirmedBy;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("confirmedBy", (n) -> { this.setConfirmedBy(n.getObjectValue(ScoreConfirmer::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("creatorTeamScore", (n) -> { this.setCreatorTeamScore(n.getIntegerValue()); });
        deserializerMap.put("mapId", (n) -> { this.setMapId(n.getStringValue()); });
        deserializerMap.put("mapIndex", (n) -> { this.setMapIndex(n.getIntegerValue()); });
        deserializerMap.put("opponentTeamScore", (n) -> { this.setOpponentTeamScore(n.getIntegerValue()); });
        deserializerMap.put("scoreStatus", (n) -> { this.setScoreStatus(n.getStringValue()); });
        deserializerMap.put("screenshotUrls", (n) -> { this.setScreenshotUrls(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("submittedBy", (n) -> { this.setSubmittedBy(n.getObjectValue(ScoreSubmitter::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the mapId property value. The mapId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMapId() {
        return this.mapId;
    }
    /**
     * Gets the mapIndex property value. The mapIndex property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMapIndex() {
        return this.mapIndex;
    }
    /**
     * Gets the opponentTeamScore property value. The opponentTeamScore property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getOpponentTeamScore() {
        return this.opponentTeamScore;
    }
    /**
     * Gets the scoreStatus property value. CONFIRMED or PENDING.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getScoreStatus() {
        return this.scoreStatus;
    }
    /**
     * Gets the screenshotUrls property value. The screenshotUrls property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getScreenshotUrls() {
        return this.screenshotUrls;
    }
    /**
     * Gets the submittedBy property value. The submittedBy property
     * @return a {@link ScoreSubmitter}
     */
    @jakarta.annotation.Nullable
    public ScoreSubmitter getSubmittedBy() {
        return this.submittedBy;
    }
    /**
     * Gets the version property value. Names this submission of the score. It changes each time a team sends the score again. Send it along when you confirm the score, so that you confirm no other one.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("confirmedBy", this.getConfirmedBy());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeIntegerValue("creatorTeamScore", this.getCreatorTeamScore());
        writer.writeStringValue("mapId", this.getMapId());
        writer.writeIntegerValue("mapIndex", this.getMapIndex());
        writer.writeIntegerValue("opponentTeamScore", this.getOpponentTeamScore());
        writer.writeStringValue("scoreStatus", this.getScoreStatus());
        writer.writeCollectionOfPrimitiveValues("screenshotUrls", this.getScreenshotUrls());
        writer.writeObjectValue("submittedBy", this.getSubmittedBy());
        writer.writeStringValue("version", this.getVersion());
    }
    /**
     * Sets the confirmedBy property value. The confirmedBy property
     * @param value Value to set for the confirmedBy property.
     */
    public void setConfirmedBy(@jakarta.annotation.Nullable final ScoreConfirmer value) {
        this.confirmedBy = value;
    }
    /**
     * Sets the createdAt property value. Creation time (ISO 8601).
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the creatorTeamScore property value. The creatorTeamScore property
     * @param value Value to set for the creatorTeamScore property.
     */
    public void setCreatorTeamScore(@jakarta.annotation.Nullable final Integer value) {
        this.creatorTeamScore = value;
    }
    /**
     * Sets the mapId property value. The mapId property
     * @param value Value to set for the mapId property.
     */
    public void setMapId(@jakarta.annotation.Nullable final String value) {
        this.mapId = value;
    }
    /**
     * Sets the mapIndex property value. The mapIndex property
     * @param value Value to set for the mapIndex property.
     */
    public void setMapIndex(@jakarta.annotation.Nullable final Integer value) {
        this.mapIndex = value;
    }
    /**
     * Sets the opponentTeamScore property value. The opponentTeamScore property
     * @param value Value to set for the opponentTeamScore property.
     */
    public void setOpponentTeamScore(@jakarta.annotation.Nullable final Integer value) {
        this.opponentTeamScore = value;
    }
    /**
     * Sets the scoreStatus property value. CONFIRMED or PENDING.
     * @param value Value to set for the scoreStatus property.
     */
    public void setScoreStatus(@jakarta.annotation.Nullable final String value) {
        this.scoreStatus = value;
    }
    /**
     * Sets the screenshotUrls property value. The screenshotUrls property
     * @param value Value to set for the screenshotUrls property.
     */
    public void setScreenshotUrls(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.screenshotUrls = value;
    }
    /**
     * Sets the submittedBy property value. The submittedBy property
     * @param value Value to set for the submittedBy property.
     */
    public void setSubmittedBy(@jakarta.annotation.Nullable final ScoreSubmitter value) {
        this.submittedBy = value;
    }
    /**
     * Sets the version property value. Names this submission of the score. It changes each time a team sends the score again. Send it along when you confirm the score, so that you confirm no other one.
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final String value) {
        this.version = value;
    }
}
