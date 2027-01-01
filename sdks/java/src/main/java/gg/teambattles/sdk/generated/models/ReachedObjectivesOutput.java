package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * The match objectives each team reached, as confirmed when the match was completed. Both lists are empty before that and when nothing was confirmed.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReachedObjectivesOutput implements Parsable {
    /**
     * Objective IDs of this team.
     */
    private java.util.List<String> acceptedTeam;
    /**
     * Objective IDs of this team.
     */
    private java.util.List<String> creatorTeam;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReachedObjectivesOutput}
     */
    @jakarta.annotation.Nonnull
    public static ReachedObjectivesOutput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReachedObjectivesOutput();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("acceptedTeam", (n) -> { this.setAcceptedTeam(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("creatorTeam", (n) -> { this.setCreatorTeam(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("acceptedTeam", this.getAcceptedTeam());
        writer.writeCollectionOfPrimitiveValues("creatorTeam", this.getCreatorTeam());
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
}
