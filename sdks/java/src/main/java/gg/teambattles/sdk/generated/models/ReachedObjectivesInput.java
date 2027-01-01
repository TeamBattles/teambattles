package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReachedObjectivesInput implements AdditionalDataHolder, Parsable {
    /**
     * Objective IDs of this team. Each must be in the match&apos;s selectedObjectives.
     */
    private java.util.List<String> acceptedTeam;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Objective IDs of this team. Each must be in the match&apos;s selectedObjectives.
     */
    private java.util.List<String> creatorTeam;
    /**
     * Instantiates a new {@link ReachedObjectivesInput} and sets the default values.
     */
    public ReachedObjectivesInput() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReachedObjectivesInput}
     */
    @jakarta.annotation.Nonnull
    public static ReachedObjectivesInput createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReachedObjectivesInput();
    }
    /**
     * Gets the acceptedTeam property value. Objective IDs of this team. Each must be in the match&apos;s selectedObjectives.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAcceptedTeam() {
        return this.acceptedTeam;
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
     * Gets the creatorTeam property value. Objective IDs of this team. Each must be in the match&apos;s selectedObjectives.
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
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the acceptedTeam property value. Objective IDs of this team. Each must be in the match&apos;s selectedObjectives.
     * @param value Value to set for the acceptedTeam property.
     */
    public void setAcceptedTeam(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.acceptedTeam = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the creatorTeam property value. Objective IDs of this team. Each must be in the match&apos;s selectedObjectives.
     * @param value Value to set for the creatorTeam property.
     */
    public void setCreatorTeam(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.creatorTeam = value;
    }
}
