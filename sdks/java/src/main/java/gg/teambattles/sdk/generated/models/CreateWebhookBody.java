package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Create a webhook endpoint in the caller&apos;s scope, or for one league, team or organization. Send at most one of leagueId, teamId and organizationId.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateWebhookBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Subscribed event tokens: exact catalog names (e.g. match.completed) or family wildcards (e.g. match.*). At least one required.
     */
    private java.util.List<String> events;
    /**
     * Optional human label for the endpoint.
     */
    private String label;
    /**
     * League id - creates a league-scoped endpoint; requires current league ADMIN membership; gated on the league owner&apos;s plan.
     */
    private String leagueId;
    /**
     * Organization id - creates an endpoint for the events of that organization, its teams and the tournaments it hosts; requires that you are its OWNER or an ADMIN.
     */
    private String organizationId;
    /**
     * Team id - creates an endpoint for the events of that team and its matches; requires that you are its captain or a co-captain.
     */
    private String teamId;
    /**
     * HTTPS endpoint URL. Private/loopback/metadata hosts are rejected.
     */
    private String url;
    /**
     * Instantiates a new {@link CreateWebhookBody} and sets the default values.
     */
    public CreateWebhookBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateWebhookBody}
     */
    @jakarta.annotation.Nonnull
    public static CreateWebhookBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateWebhookBody();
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
     * Gets the events property value. Subscribed event tokens: exact catalog names (e.g. match.completed) or family wildcards (e.g. match.*). At least one required.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getEvents() {
        return this.events;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("events", (n) -> { this.setEvents(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("leagueId", (n) -> { this.setLeagueId(n.getStringValue()); });
        deserializerMap.put("organizationId", (n) -> { this.setOrganizationId(n.getStringValue()); });
        deserializerMap.put("teamId", (n) -> { this.setTeamId(n.getStringValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the label property value. Optional human label for the endpoint.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the leagueId property value. League id - creates a league-scoped endpoint; requires current league ADMIN membership; gated on the league owner&apos;s plan.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeagueId() {
        return this.leagueId;
    }
    /**
     * Gets the organizationId property value. Organization id - creates an endpoint for the events of that organization, its teams and the tournaments it hosts; requires that you are its OWNER or an ADMIN.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationId() {
        return this.organizationId;
    }
    /**
     * Gets the teamId property value. Team id - creates an endpoint for the events of that team and its matches; requires that you are its captain or a co-captain.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTeamId() {
        return this.teamId;
    }
    /**
     * Gets the url property value. HTTPS endpoint URL. Private/loopback/metadata hosts are rejected.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("events", this.getEvents());
        writer.writeStringValue("label", this.getLabel());
        writer.writeStringValue("leagueId", this.getLeagueId());
        writer.writeStringValue("organizationId", this.getOrganizationId());
        writer.writeStringValue("teamId", this.getTeamId());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the events property value. Subscribed event tokens: exact catalog names (e.g. match.completed) or family wildcards (e.g. match.*). At least one required.
     * @param value Value to set for the events property.
     */
    public void setEvents(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.events = value;
    }
    /**
     * Sets the label property value. Optional human label for the endpoint.
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the leagueId property value. League id - creates a league-scoped endpoint; requires current league ADMIN membership; gated on the league owner&apos;s plan.
     * @param value Value to set for the leagueId property.
     */
    public void setLeagueId(@jakarta.annotation.Nullable final String value) {
        this.leagueId = value;
    }
    /**
     * Sets the organizationId property value. Organization id - creates an endpoint for the events of that organization, its teams and the tournaments it hosts; requires that you are its OWNER or an ADMIN.
     * @param value Value to set for the organizationId property.
     */
    public void setOrganizationId(@jakarta.annotation.Nullable final String value) {
        this.organizationId = value;
    }
    /**
     * Sets the teamId property value. Team id - creates an endpoint for the events of that team and its matches; requires that you are its captain or a co-captain.
     * @param value Value to set for the teamId property.
     */
    public void setTeamId(@jakarta.annotation.Nullable final String value) {
        this.teamId = value;
    }
    /**
     * Sets the url property value. HTTPS endpoint URL. Private/loopback/metadata hosts are rejected.
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
