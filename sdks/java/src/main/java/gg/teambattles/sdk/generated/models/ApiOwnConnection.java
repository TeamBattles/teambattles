package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * API-safe connection for the API key owner, including private fields.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiOwnConnection implements Parsable {
    /**
     * ISO 8601 timestamp.
     */
    private String connectedAt;
    /**
     * Gaming platform (e.g. pc / console), when set.
     */
    private String gamingPlatform;
    /**
     * Connection ID.
     */
    private String id;
    /**
     * The isPrimary property
     */
    private Boolean isPrimary;
    /**
     * True when the connection was typed in by hand. Use isVerified to tell whether the account is proven: an older connection that was typed in first and linked later can have both.
     */
    private Boolean isSelfReported;
    /**
     * True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
     */
    private Boolean isVerified;
    /**
     * Connected platform.
     */
    private String platform;
    /**
     * Connection region, when set.
     */
    private String region;
    /**
     * Whether the owner has chosen to show this connection on their profile.
     */
    private Boolean showOnProfile;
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
     * @return a {@link ApiOwnConnection}
     */
    @jakarta.annotation.Nonnull
    public static ApiOwnConnection createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiOwnConnection();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("connectedAt", (n) -> { this.setConnectedAt(n.getStringValue()); });
        deserializerMap.put("gamingPlatform", (n) -> { this.setGamingPlatform(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isPrimary", (n) -> { this.setIsPrimary(n.getBooleanValue()); });
        deserializerMap.put("isSelfReported", (n) -> { this.setIsSelfReported(n.getBooleanValue()); });
        deserializerMap.put("isVerified", (n) -> { this.setIsVerified(n.getBooleanValue()); });
        deserializerMap.put("platform", (n) -> { this.setPlatform(n.getStringValue()); });
        deserializerMap.put("region", (n) -> { this.setRegion(n.getStringValue()); });
        deserializerMap.put("showOnProfile", (n) -> { this.setShowOnProfile(n.getBooleanValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("username", (n) -> { this.setUsername(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the gamingPlatform property value. Gaming platform (e.g. pc / console), when set.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGamingPlatform() {
        return this.gamingPlatform;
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
     * Gets the isSelfReported property value. True when the connection was typed in by hand. Use isVerified to tell whether the account is proven: an older connection that was typed in first and linked later can have both.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsSelfReported() {
        return this.isSelfReported;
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
     * Gets the region property value. Connection region, when set.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRegion() {
        return this.region;
    }
    /**
     * Gets the showOnProfile property value. Whether the owner has chosen to show this connection on their profile.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowOnProfile() {
        return this.showOnProfile;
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
        writer.writeStringValue("gamingPlatform", this.getGamingPlatform());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isPrimary", this.getIsPrimary());
        writer.writeBooleanValue("isSelfReported", this.getIsSelfReported());
        writer.writeBooleanValue("isVerified", this.getIsVerified());
        writer.writeStringValue("platform", this.getPlatform());
        writer.writeStringValue("region", this.getRegion());
        writer.writeBooleanValue("showOnProfile", this.getShowOnProfile());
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
     * Sets the gamingPlatform property value. Gaming platform (e.g. pc / console), when set.
     * @param value Value to set for the gamingPlatform property.
     */
    public void setGamingPlatform(@jakarta.annotation.Nullable final String value) {
        this.gamingPlatform = value;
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
     * Sets the isSelfReported property value. True when the connection was typed in by hand. Use isVerified to tell whether the account is proven: an older connection that was typed in first and linked later can have both.
     * @param value Value to set for the isSelfReported property.
     */
    public void setIsSelfReported(@jakarta.annotation.Nullable final Boolean value) {
        this.isSelfReported = value;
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
     * Sets the region property value. Connection region, when set.
     * @param value Value to set for the region property.
     */
    public void setRegion(@jakarta.annotation.Nullable final String value) {
        this.region = value;
    }
    /**
     * Sets the showOnProfile property value. Whether the owner has chosen to show this connection on their profile.
     * @param value Value to set for the showOnProfile property.
     */
    public void setShowOnProfile(@jakarta.annotation.Nullable final Boolean value) {
        this.showOnProfile = value;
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
