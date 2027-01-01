package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * API-safe public account connection.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiUserConnection implements Parsable {
    /**
     * ISO 8601 timestamp.
     */
    private String connectedAt;
    /**
     * Connection ID.
     */
    private String id;
    /**
     * The isPrimary property
     */
    private Boolean isPrimary;
    /**
     * True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
     */
    private Boolean isVerified;
    /**
     * Connected platform.
     */
    private String platform;
    /**
     * The url property
     */
    private String url;
    /**
     * The username property
     */
    private String username;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiUserConnection}
     */
    @jakarta.annotation.Nonnull
    public static ApiUserConnection createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiUserConnection();
    }
    /**
     * Gets the connectedAt property value. ISO 8601 timestamp.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConnectedAt() {
        return this.connectedAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("connectedAt", (n) -> { this.setConnectedAt(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isPrimary", (n) -> { this.setIsPrimary(n.getBooleanValue()); });
        deserializerMap.put("isVerified", (n) -> { this.setIsVerified(n.getBooleanValue()); });
        deserializerMap.put("platform", (n) -> { this.setPlatform(n.getStringValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("username", (n) -> { this.setUsername(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Connection ID.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the isPrimary property value. The isPrimary property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsPrimary() {
        return this.isPrimary;
    }
    /**
     * Gets the isVerified property value. True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsVerified() {
        return this.isVerified;
    }
    /**
     * Gets the platform property value. Connected platform.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlatform() {
        return this.platform;
    }
    /**
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Gets the username property value. The username property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUsername() {
        return this.username;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("connectedAt", this.getConnectedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isPrimary", this.getIsPrimary());
        writer.writeBooleanValue("isVerified", this.getIsVerified());
        writer.writeStringValue("platform", this.getPlatform());
        writer.writeStringValue("url", this.getUrl());
        writer.writeStringValue("username", this.getUsername());
    }
    /**
     * Sets the connectedAt property value. ISO 8601 timestamp.
     * @param value Value to set for the connectedAt property.
     */
    public void setConnectedAt(@jakarta.annotation.Nullable final String value) {
        this.connectedAt = value;
    }
    /**
     * Sets the id property value. Connection ID.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isPrimary property value. The isPrimary property
     * @param value Value to set for the isPrimary property.
     */
    public void setIsPrimary(@jakarta.annotation.Nullable final Boolean value) {
        this.isPrimary = value;
    }
    /**
     * Sets the isVerified property value. True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
     * @param value Value to set for the isVerified property.
     */
    public void setIsVerified(@jakarta.annotation.Nullable final Boolean value) {
        this.isVerified = value;
    }
    /**
     * Sets the platform property value. Connected platform.
     * @param value Value to set for the platform property.
     */
    public void setPlatform(@jakarta.annotation.Nullable final String value) {
        this.platform = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Sets the username property value. The username property
     * @param value Value to set for the username property.
     */
    public void setUsername(@jakarta.annotation.Nullable final String value) {
        this.username = value;
    }
}
