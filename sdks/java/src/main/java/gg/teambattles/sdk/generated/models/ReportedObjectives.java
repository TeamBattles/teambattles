package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * The objectives that were reported with the last score of a match.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReportedObjectives implements Parsable {
    /**
     * Objective IDs of this team.
     */
    private java.util.List<String> acceptedTeam;
    /**
     * Objective IDs of this team.
     */
    private java.util.List<String> creatorTeam;
    /**
     * Whether the other team has agreed to it.
     */
    private Boolean isConfirmed;
    /**
     * The team that sent the report, or null if a game server or the league did.
     */
    private String reportedByTeamId;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReportedObjectives}
     */
    @jakarta.annotation.Nonnull
    public static ReportedObjectives createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReportedObjectives();
    }
    /**
     * Gets the acceptedTeam property value. Objective IDs of this team.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAcceptedTeam() {
        return this.acceptedTeam;
    }
    /**
     * Gets the creatorTeam property value. Objective IDs of this team.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getCreatorTeam() {
        return this.creatorTeam;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("acceptedTeam", (n) -> { this.setAcceptedTeam(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("creatorTeam", (n) -> { this.setCreatorTeam(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("isConfirmed", (n) -> { this.setIsConfirmed(n.getBooleanValue()); });
        deserializerMap.put("reportedByTeamId", (n) -> { this.setReportedByTeamId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the isConfirmed property value. Whether the other team has agreed to it.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsConfirmed() {
        return this.isConfirmed;
    }
    /**
     * Gets the reportedByTeamId property value. The team that sent the report, or null if a game server or the league did.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReportedByTeamId() {
        return this.reportedByTeamId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("acceptedTeam", this.getAcceptedTeam());
        writer.writeCollectionOfPrimitiveValues("creatorTeam", this.getCreatorTeam());
        writer.writeBooleanValue("isConfirmed", this.getIsConfirmed());
        writer.writeStringValue("reportedByTeamId", this.getReportedByTeamId());
    }
    /**
     * Sets the acceptedTeam property value. Objective IDs of this team.
     * @param value Value to set for the acceptedTeam property.
     */
    public void setAcceptedTeam(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.acceptedTeam = value;
    }
    /**
     * Sets the creatorTeam property value. Objective IDs of this team.
     * @param value Value to set for the creatorTeam property.
     */
    public void setCreatorTeam(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.creatorTeam = value;
    }
    /**
     * Sets the isConfirmed property value. Whether the other team has agreed to it.
     * @param value Value to set for the isConfirmed property.
     */
    public void setIsConfirmed(@jakarta.annotation.Nullable final Boolean value) {
        this.isConfirmed = value;
    }
    /**
     * Sets the reportedByTeamId property value. The team that sent the report, or null if a game server or the league did.
     * @param value Value to set for the reportedByTeamId property.
     */
    public void setReportedByTeamId(@jakarta.annotation.Nullable final String value) {
        this.reportedByTeamId = value;
    }
}
