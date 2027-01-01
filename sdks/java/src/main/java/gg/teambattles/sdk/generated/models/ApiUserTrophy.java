package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * API-safe user trophy. Event linkage fields are intentionally omitted.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiUserTrophy implements Parsable {
    /**
     * ISO 8601 timestamp.
     */
    private String awardedAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The iconUrl property
     */
    private String iconUrl;
    /**
     * Trophy award ID.
     */
    private String id;
    /**
     * The rarity property
     */
    private String rarity;
    /**
     * The title property
     */
    private String title;
    /**
     * Trophy definition ID.
     */
    private String trophyId;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiUserTrophy}
     */
    @jakarta.annotation.Nonnull
    public static ApiUserTrophy createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiUserTrophy();
    }
    /**
     * Gets the awardedAt property value. ISO 8601 timestamp.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAwardedAt() {
        return this.awardedAt;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("awardedAt", (n) -> { this.setAwardedAt(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("iconUrl", (n) -> { this.setIconUrl(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("rarity", (n) -> { this.setRarity(n.getStringValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("trophyId", (n) -> { this.setTrophyId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the iconUrl property value. The iconUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIconUrl() {
        return this.iconUrl;
    }
    /**
     * Gets the id property value. Trophy award ID.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the rarity property value. The rarity property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRarity() {
        return this.rarity;
    }
    /**
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Gets the trophyId property value. Trophy definition ID.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTrophyId() {
        return this.trophyId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("awardedAt", this.getAwardedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("iconUrl", this.getIconUrl());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("rarity", this.getRarity());
        writer.writeStringValue("title", this.getTitle());
        writer.writeStringValue("trophyId", this.getTrophyId());
    }
    /**
     * Sets the awardedAt property value. ISO 8601 timestamp.
     * @param value Value to set for the awardedAt property.
     */
    public void setAwardedAt(@jakarta.annotation.Nullable final String value) {
        this.awardedAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the iconUrl property value. The iconUrl property
     * @param value Value to set for the iconUrl property.
     */
    public void setIconUrl(@jakarta.annotation.Nullable final String value) {
        this.iconUrl = value;
    }
    /**
     * Sets the id property value. Trophy award ID.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the rarity property value. The rarity property
     * @param value Value to set for the rarity property.
     */
    public void setRarity(@jakarta.annotation.Nullable final String value) {
        this.rarity = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the trophyId property value. Trophy definition ID.
     * @param value Value to set for the trophyId property.
     */
    public void setTrophyId(@jakarta.annotation.Nullable final String value) {
        this.trophyId = value;
    }
}
