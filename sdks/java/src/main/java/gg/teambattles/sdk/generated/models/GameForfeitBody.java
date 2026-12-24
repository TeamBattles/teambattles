package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Request body for forfeiting a match on behalf of one participating team.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GameForfeitBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * ID of the team that forfeits. Must be a participant of the match.
     */
    private String forfeitingTeamId;
    /**
     * Optional human-readable forfeit reason (up to 500 characters), recorded on the match.
     */
    private String reason;
    /**
     * Instantiates a new {@link GameForfeitBody} and sets the default values.
     */
    public GameForfeitBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GameForfeitBody}
     */
    @jakarta.annotation.Nonnull
    public static GameForfeitBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GameForfeitBody();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("forfeitingTeamId", (n) -> { this.setForfeitingTeamId(n.getStringValue()); });
        deserializerMap.put("reason", (n) -> { this.setReason(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the forfeitingTeamId property value. ID of the team that forfeits. Must be a participant of the match.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getForfeitingTeamId() {
        return this.forfeitingTeamId;
    }
    /**
     * Gets the reason property value. Optional human-readable forfeit reason (up to 500 characters), recorded on the match.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReason() {
        return this.reason;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("forfeitingTeamId", this.getForfeitingTeamId());
        writer.writeStringValue("reason", this.getReason());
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
     * Sets the forfeitingTeamId property value. ID of the team that forfeits. Must be a participant of the match.
     * @param value Value to set for the forfeitingTeamId property.
     */
    public void setForfeitingTeamId(@jakarta.annotation.Nullable final String value) {
        this.forfeitingTeamId = value;
    }
    /**
     * Sets the reason property value. Optional human-readable forfeit reason (up to 500 characters), recorded on the match.
     * @param value Value to set for the reason property.
     */
    public void setReason(@jakarta.annotation.Nullable final String value) {
        this.reason = value;
    }
}
