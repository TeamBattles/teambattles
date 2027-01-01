package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RosterChangeWindow implements Parsable {
    /**
     * The days property
     */
    private java.util.List<String> days;
    /**
     * The time property
     */
    private RosterChangeWindow_time time;
    /**
     * The timezone property
     */
    private String timezone;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RosterChangeWindow}
     */
    @jakarta.annotation.Nonnull
    public static RosterChangeWindow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RosterChangeWindow();
    }
    /**
     * Gets the days property value. The days property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getDays() {
        return this.days;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("days", (n) -> { this.setDays(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("time", (n) -> { this.setTime(n.getObjectValue(RosterChangeWindow_time::createFromDiscriminatorValue)); });
        deserializerMap.put("timezone", (n) -> { this.setTimezone(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the time property value. The time property
     * @return a {@link RosterChangeWindow_time}
     */
    @jakarta.annotation.Nullable
    public RosterChangeWindow_time getTime() {
        return this.time;
    }
    /**
     * Gets the timezone property value. The timezone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimezone() {
        return this.timezone;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("days", this.getDays());
        writer.writeObjectValue("time", this.getTime());
        writer.writeStringValue("timezone", this.getTimezone());
    }
    /**
     * Sets the days property value. The days property
     * @param value Value to set for the days property.
     */
    public void setDays(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.days = value;
    }
    /**
     * Sets the time property value. The time property
     * @param value Value to set for the time property.
     */
    public void setTime(@jakarta.annotation.Nullable final RosterChangeWindow_time value) {
        this.time = value;
    }
    /**
     * Sets the timezone property value. The timezone property
     * @param value Value to set for the timezone property.
     */
    public void setTimezone(@jakarta.annotation.Nullable final String value) {
        this.timezone = value;
    }
}
