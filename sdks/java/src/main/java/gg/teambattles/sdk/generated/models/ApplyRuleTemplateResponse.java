package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApplyRuleTemplateResponse implements Parsable {
    /**
     * When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league&apos;s owner, other days or hours count only after the ones before have come around once more.
     */
    private String rosterChangeWindowFrom;
    /**
     * The rulesId property
     */
    private String rulesId;
    /**
     * The success property
     */
    private Boolean success;
    /**
     * The timestamp property
     */
    private String timestamp;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApplyRuleTemplateResponse}
     */
    @jakarta.annotation.Nonnull
    public static ApplyRuleTemplateResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApplyRuleTemplateResponse();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("rosterChangeWindowFrom", (n) -> { this.setRosterChangeWindowFrom(n.getStringValue()); });
        deserializerMap.put("rulesId", (n) -> { this.setRulesId(n.getStringValue()); });
        deserializerMap.put("success", (n) -> { this.setSuccess(n.getBooleanValue()); });
        deserializerMap.put("timestamp", (n) -> { this.setTimestamp(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the rosterChangeWindowFrom property value. When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league&apos;s owner, other days or hours count only after the ones before have come around once more.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRosterChangeWindowFrom() {
        return this.rosterChangeWindowFrom;
    }
    /**
     * Gets the rulesId property value. The rulesId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRulesId() {
        return this.rulesId;
    }
    /**
     * Gets the success property value. The success property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSuccess() {
        return this.success;
    }
    /**
     * Gets the timestamp property value. The timestamp property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimestamp() {
        return this.timestamp;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("rosterChangeWindowFrom", this.getRosterChangeWindowFrom());
        writer.writeStringValue("rulesId", this.getRulesId());
        writer.writeBooleanValue("success", this.getSuccess());
        writer.writeStringValue("timestamp", this.getTimestamp());
    }
    /**
     * Sets the rosterChangeWindowFrom property value. When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league&apos;s owner, other days or hours count only after the ones before have come around once more.
     * @param value Value to set for the rosterChangeWindowFrom property.
     */
    public void setRosterChangeWindowFrom(@jakarta.annotation.Nullable final String value) {
        this.rosterChangeWindowFrom = value;
    }
    /**
     * Sets the rulesId property value. The rulesId property
     * @param value Value to set for the rulesId property.
     */
    public void setRulesId(@jakarta.annotation.Nullable final String value) {
        this.rulesId = value;
    }
    /**
     * Sets the success property value. The success property
     * @param value Value to set for the success property.
     */
    public void setSuccess(@jakarta.annotation.Nullable final Boolean value) {
        this.success = value;
    }
    /**
     * Sets the timestamp property value. The timestamp property
     * @param value Value to set for the timestamp property.
     */
    public void setTimestamp(@jakarta.annotation.Nullable final String value) {
        this.timestamp = value;
    }
}
