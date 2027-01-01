package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * API-safe shareable strategy.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiStrategy implements Parsable {
    /**
     * ISO 8601 timestamp.
     */
    private String createdAt;
    /**
     * Author description, when set.
     */
    private String description;
    /**
     * Game slug the strategy targets.
     */
    private String game;
    /**
     * Strategy ID.
     */
    private String id;
    /**
     * Built-in map slug, or the sentinel &quot;__custom&quot; for a custom map.
     */
    private String mapId;
    /**
     * Map render orientation in degrees (0, 90, 180, or 270).
     */
    private Double mapRotation;
    /**
     * Strategy name.
     */
    private String name;
    /**
     * Owning user ID.
     */
    private String ownerId;
    /**
     * Whether frame playback wraps from the last stage to the first.
     */
    private Boolean playbackLoop;
    /**
     * Freshly signed preview image URL, when a preview has been rendered.
     */
    private String previewUrl;
    /**
     * Public share slug.
     */
    private String shareSlug;
    /**
     * The stageCount property
     */
    private Integer stageCount;
    /**
     * The stages property
     */
    private java.util.List<ApiStrategyStage> stages;
    /**
     * ISO 8601 timestamp.
     */
    private String updatedAt;
    /**
     * Strategy share visibility setting.
     */
    private StrategyVisibility visibility;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiStrategy}
     */
    @jakarta.annotation.Nonnull
    public static ApiStrategy createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiStrategy();
    }
    /**
     * Gets the createdAt property value. ISO 8601 timestamp.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the description property value. Author description, when set.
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(15);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("game", (n) -> { this.setGame(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("mapId", (n) -> { this.setMapId(n.getStringValue()); });
        deserializerMap.put("mapRotation", (n) -> { this.setMapRotation(n.getDoubleValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("ownerId", (n) -> { this.setOwnerId(n.getStringValue()); });
        deserializerMap.put("playbackLoop", (n) -> { this.setPlaybackLoop(n.getBooleanValue()); });
        deserializerMap.put("previewUrl", (n) -> { this.setPreviewUrl(n.getStringValue()); });
        deserializerMap.put("shareSlug", (n) -> { this.setShareSlug(n.getStringValue()); });
        deserializerMap.put("stageCount", (n) -> { this.setStageCount(n.getIntegerValue()); });
        deserializerMap.put("stages", (n) -> { this.setStages(n.getCollectionOfObjectValues(ApiStrategyStage::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
        deserializerMap.put("visibility", (n) -> { this.setVisibility(n.getEnumValue(StrategyVisibility::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the game property value. Game slug the strategy targets.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGame() {
        return this.game;
    }
    /**
     * Gets the id property value. Strategy ID.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the mapId property value. Built-in map slug, or the sentinel &quot;__custom&quot; for a custom map.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMapId() {
        return this.mapId;
    }
    /**
     * Gets the mapRotation property value. Map render orientation in degrees (0, 90, 180, or 270).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMapRotation() {
        return this.mapRotation;
    }
    /**
     * Gets the name property value. Strategy name.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the ownerId property value. Owning user ID.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwnerId() {
        return this.ownerId;
    }
    /**
     * Gets the playbackLoop property value. Whether frame playback wraps from the last stage to the first.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPlaybackLoop() {
        return this.playbackLoop;
    }
    /**
     * Gets the previewUrl property value. Freshly signed preview image URL, when a preview has been rendered.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPreviewUrl() {
        return this.previewUrl;
    }
    /**
     * Gets the shareSlug property value. Public share slug.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getShareSlug() {
        return this.shareSlug;
    }
    /**
     * Gets the stageCount property value. The stageCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getStageCount() {
        return this.stageCount;
    }
    /**
     * Gets the stages property value. The stages property
     * @return a {@link java.util.List<ApiStrategyStage>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ApiStrategyStage> getStages() {
        return this.stages;
    }
    /**
     * Gets the updatedAt property value. ISO 8601 timestamp.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the visibility property value. Strategy share visibility setting.
     * @return a {@link StrategyVisibility}
     */
    @jakarta.annotation.Nullable
    public StrategyVisibility getVisibility() {
        return this.visibility;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("game", this.getGame());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("mapId", this.getMapId());
        writer.writeDoubleValue("mapRotation", this.getMapRotation());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("ownerId", this.getOwnerId());
        writer.writeBooleanValue("playbackLoop", this.getPlaybackLoop());
        writer.writeStringValue("previewUrl", this.getPreviewUrl());
        writer.writeStringValue("shareSlug", this.getShareSlug());
        writer.writeIntegerValue("stageCount", this.getStageCount());
        writer.writeCollectionOfObjectValues("stages", this.getStages());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
        writer.writeEnumValue("visibility", this.getVisibility());
    }
    /**
     * Sets the createdAt property value. ISO 8601 timestamp.
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the description property value. Author description, when set.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the game property value. Game slug the strategy targets.
     * @param value Value to set for the game property.
     */
    public void setGame(@jakarta.annotation.Nullable final String value) {
        this.game = value;
    }
    /**
     * Sets the id property value. Strategy ID.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the mapId property value. Built-in map slug, or the sentinel &quot;__custom&quot; for a custom map.
     * @param value Value to set for the mapId property.
     */
    public void setMapId(@jakarta.annotation.Nullable final String value) {
        this.mapId = value;
    }
    /**
     * Sets the mapRotation property value. Map render orientation in degrees (0, 90, 180, or 270).
     * @param value Value to set for the mapRotation property.
     */
    public void setMapRotation(@jakarta.annotation.Nullable final Double value) {
        this.mapRotation = value;
    }
    /**
     * Sets the name property value. Strategy name.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the ownerId property value. Owning user ID.
     * @param value Value to set for the ownerId property.
     */
    public void setOwnerId(@jakarta.annotation.Nullable final String value) {
        this.ownerId = value;
    }
    /**
     * Sets the playbackLoop property value. Whether frame playback wraps from the last stage to the first.
     * @param value Value to set for the playbackLoop property.
     */
    public void setPlaybackLoop(@jakarta.annotation.Nullable final Boolean value) {
        this.playbackLoop = value;
    }
    /**
     * Sets the previewUrl property value. Freshly signed preview image URL, when a preview has been rendered.
     * @param value Value to set for the previewUrl property.
     */
    public void setPreviewUrl(@jakarta.annotation.Nullable final String value) {
        this.previewUrl = value;
    }
    /**
     * Sets the shareSlug property value. Public share slug.
     * @param value Value to set for the shareSlug property.
     */
    public void setShareSlug(@jakarta.annotation.Nullable final String value) {
        this.shareSlug = value;
    }
    /**
     * Sets the stageCount property value. The stageCount property
     * @param value Value to set for the stageCount property.
     */
    public void setStageCount(@jakarta.annotation.Nullable final Integer value) {
        this.stageCount = value;
    }
    /**
     * Sets the stages property value. The stages property
     * @param value Value to set for the stages property.
     */
    public void setStages(@jakarta.annotation.Nullable final java.util.List<ApiStrategyStage> value) {
        this.stages = value;
    }
    /**
     * Sets the updatedAt property value. ISO 8601 timestamp.
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
    /**
     * Sets the visibility property value. Strategy share visibility setting.
     * @param value Value to set for the visibility property.
     */
    public void setVisibility(@jakarta.annotation.Nullable final StrategyVisibility value) {
        this.visibility = value;
    }
}
