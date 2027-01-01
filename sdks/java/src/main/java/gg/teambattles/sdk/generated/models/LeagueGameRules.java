package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LeagueGameRules implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
     */
    private RosterChangeWindow rosterChangeWindowBefore;
    /**
     * When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league&apos;s owner, other days or hours count only after the ones before have come around once more.
     */
    private String rosterChangeWindowFrom;
    /**
     * Instantiates a new {@link LeagueGameRules} and sets the default values.
     */
    public LeagueGameRules() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LeagueGameRules}
     */
    @jakarta.annotation.Nonnull
    public static LeagueGameRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LeagueGameRules();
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
        deserializerMap.put("rosterChangeWindowBefore", (n) -> { this.setRosterChangeWindowBefore(n.getObjectValue(RosterChangeWindow::createFromDiscriminatorValue)); });
        deserializerMap.put("rosterChangeWindowFrom", (n) -> { this.setRosterChangeWindowFrom(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the rosterChangeWindowBefore property value. The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
     * @return a {@link RosterChangeWindow}
     */
    @jakarta.annotation.Nullable
    public RosterChangeWindow getRosterChangeWindowBefore() {
        return this.rosterChangeWindowBefore;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("rosterChangeWindowBefore", this.getRosterChangeWindowBefore());
        writer.writeStringValue("rosterChangeWindowFrom", this.getRosterChangeWindowFrom());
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
     * Sets the rosterChangeWindowBefore property value. The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
     * @param value Value to set for the rosterChangeWindowBefore property.
     */
    public void setRosterChangeWindowBefore(@jakarta.annotation.Nullable final RosterChangeWindow value) {
        this.rosterChangeWindowBefore = value;
    }
    /**
     * Sets the rosterChangeWindowFrom property value. When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league&apos;s owner, other days or hours count only after the ones before have come around once more.
     * @param value Value to set for the rosterChangeWindowFrom property.
     */
    public void setRosterChangeWindowFrom(@jakarta.annotation.Nullable final String value) {
        this.rosterChangeWindowFrom = value;
    }
}
