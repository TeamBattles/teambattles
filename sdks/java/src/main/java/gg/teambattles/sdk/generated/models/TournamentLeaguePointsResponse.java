package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * The league placement-points configuration now in effect.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TournamentLeaguePointsResponse implements Parsable {
    /**
     * The leaguePointsEnabled property
     */
    private Boolean leaguePointsEnabled;
    /**
     * Number of rows in the stored curve, or null when no explicit curve is stored and the platform default applies.
     */
    private Integer placementCount;
    /**
     * The success property
     */
    private Boolean success;
    /**
     * The timestamp property
     */
    private String timestamp;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TournamentLeaguePointsResponse}
     */
    @jakarta.annotation.Nonnull
    public static TournamentLeaguePointsResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TournamentLeaguePointsResponse();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("leaguePointsEnabled", (n) -> { this.setLeaguePointsEnabled(n.getBooleanValue()); });
        deserializerMap.put("placementCount", (n) -> { this.setPlacementCount(n.getIntegerValue()); });
        deserializerMap.put("success", (n) -> { this.setSuccess(n.getBooleanValue()); });
        deserializerMap.put("timestamp", (n) -> { this.setTimestamp(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the leaguePointsEnabled property value. The leaguePointsEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLeaguePointsEnabled() {
        return this.leaguePointsEnabled;
    }
    /**
     * Gets the placementCount property value. Number of rows in the stored curve, or null when no explicit curve is stored and the platform default applies.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPlacementCount() {
        return this.placementCount;
    }
    /**
     * Gets the success property value. The success property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSuccess() {
        return this.success;
    }
    /**
     * Gets the timestamp property value. The timestamp property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimestamp() {
        return this.timestamp;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("leaguePointsEnabled", this.getLeaguePointsEnabled());
        writer.writeIntegerValue("placementCount", this.getPlacementCount());
        writer.writeBooleanValue("success", this.getSuccess());
        writer.writeStringValue("timestamp", this.getTimestamp());
    }
    /**
     * Sets the leaguePointsEnabled property value. The leaguePointsEnabled property
     * @param value Value to set for the leaguePointsEnabled property.
     */
    public void setLeaguePointsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.leaguePointsEnabled = value;
    }
    /**
     * Sets the placementCount property value. Number of rows in the stored curve, or null when no explicit curve is stored and the platform default applies.
     * @param value Value to set for the placementCount property.
     */
    public void setPlacementCount(@jakarta.annotation.Nullable final Integer value) {
        this.placementCount = value;
    }
    /**
     * Sets the success property value. The success property
     * @param value Value to set for the success property.
     */
    public void setSuccess(@jakarta.annotation.Nullable final Boolean value) {
        this.success = value;
    }
    /**
     * Sets the timestamp property value. The timestamp property
     * @param value Value to set for the timestamp property.
     */
    public void setTimestamp(@jakarta.annotation.Nullable final String value) {
        this.timestamp = value;
    }
}
