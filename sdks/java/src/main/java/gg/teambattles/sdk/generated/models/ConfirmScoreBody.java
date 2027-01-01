package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Confirmation payload identifying the map score to confirm.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConfirmScoreBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Zero-based map index to confirm. Must be a non-negative integer.
     */
    private Integer mapIndex;
    /**
     * Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
     */
    private ReachedObjectivesInput reachedObjectives;
    /**
     * Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
     */
    private String version;
    /**
     * Instantiates a new {@link ConfirmScoreBody} and sets the default values.
     */
    public ConfirmScoreBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConfirmScoreBody}
     */
    @jakarta.annotation.Nonnull
    public static ConfirmScoreBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConfirmScoreBody();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("mapIndex", (n) -> { this.setMapIndex(n.getIntegerValue()); });
        deserializerMap.put("reachedObjectives", (n) -> { this.setReachedObjectives(n.getObjectValue(ReachedObjectivesInput::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the mapIndex property value. Zero-based map index to confirm. Must be a non-negative integer.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMapIndex() {
        return this.mapIndex;
    }
    /**
     * Gets the reachedObjectives property value. Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
     * @return a {@link ReachedObjectivesInput}
     */
    @jakarta.annotation.Nullable
    public ReachedObjectivesInput getReachedObjectives() {
        return this.reachedObjectives;
    }
    /**
     * Gets the version property value. Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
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
        writer.writeIntegerValue("mapIndex", this.getMapIndex());
        writer.writeObjectValue("reachedObjectives", this.getReachedObjectives());
        writer.writeStringValue("version", this.getVersion());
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
     * Sets the mapIndex property value. Zero-based map index to confirm. Must be a non-negative integer.
     * @param value Value to set for the mapIndex property.
     */
    public void setMapIndex(@jakarta.annotation.Nullable final Integer value) {
        this.mapIndex = value;
    }
    /**
     * Sets the reachedObjectives property value. Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
     * @param value Value to set for the reachedObjectives property.
     */
    public void setReachedObjectives(@jakarta.annotation.Nullable final ReachedObjectivesInput value) {
        this.reachedObjectives = value;
    }
    /**
     * Sets the version property value. Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final String value) {
        this.version = value;
    }
}
