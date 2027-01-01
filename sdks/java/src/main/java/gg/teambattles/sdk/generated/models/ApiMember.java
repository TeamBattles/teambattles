package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * API-safe team or organization member.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiMember implements Parsable {
    /**
     * Membership row ID.
     */
    private String id;
    /**
     * ISO 8601 timestamp.
     */
    private String joinedAt;
    /**
     * Role label within the team or organization.
     */
    private String role;
    /**
     * API-safe public user profile.
     */
    private ApiUserProfile user;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiMember}
     */
    @jakarta.annotation.Nonnull
    public static ApiMember createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiMember();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("joinedAt", (n) -> { this.setJoinedAt(n.getStringValue()); });
        deserializerMap.put("role", (n) -> { this.setRole(n.getStringValue()); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(ApiUserProfile::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Membership row ID.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the joinedAt property value. ISO 8601 timestamp.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getJoinedAt() {
        return this.joinedAt;
    }
    /**
     * Gets the role property value. Role label within the team or organization.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRole() {
        return this.role;
    }
    /**
     * Gets the user property value. API-safe public user profile.
     * @return a {@link ApiUserProfile}
     */
    @jakarta.annotation.Nullable
    public ApiUserProfile getUser() {
        return this.user;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("joinedAt", this.getJoinedAt());
        writer.writeStringValue("role", this.getRole());
        writer.writeObjectValue("user", this.getUser());
    }
    /**
     * Sets the id property value. Membership row ID.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the joinedAt property value. ISO 8601 timestamp.
     * @param value Value to set for the joinedAt property.
     */
    public void setJoinedAt(@jakarta.annotation.Nullable final String value) {
        this.joinedAt = value;
    }
    /**
     * Sets the role property value. Role label within the team or organization.
     * @param value Value to set for the role property.
     */
    public void setRole(@jakarta.annotation.Nullable final String value) {
        this.role = value;
    }
    /**
     * Sets the user property value. API-safe public user profile.
     * @param value Value to set for the user property.
     */
    public void setUser(@jakarta.annotation.Nullable final ApiUserProfile value) {
        this.user = value;
    }
}
