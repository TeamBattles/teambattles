package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * A Kick channel&apos;s recorded stream history from the Battles Replay Indexer.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class KickStreamHistory implements Parsable {
    /**
     * Kick user id of the broadcaster, the key the index uses.
     */
    private String broadcasterId;
    /**
     * Channel slug, lower case, as the index last saw it.
     */
    private String broadcasterLogin;
    /**
     * When the index started recording this channel (ISO 8601).
     */
    private String indexedSince;
    /**
     * Always kick.
     */
    private String platform;
    /**
     * Recorded streams, newest first.
     */
    private java.util.List<KickRecordedStream> streams;
    /**
     * Response generation time (ISO 8601).
     */
    private String timestamp;
    /**
     * Coverage warnings, each a code with its values. warning_index_outage and warning_history_starts_at_index_start never appear on Kick.
     */
    private java.util.List<StreamIndexWarning> warnings;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link KickStreamHistory}
     */
    @jakarta.annotation.Nonnull
    public static KickStreamHistory createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new KickStreamHistory();
    }
    /**
     * Gets the broadcaster_id property value. Kick user id of the broadcaster, the key the index uses.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBroadcasterId() {
        return this.broadcasterId;
    }
    /**
     * Gets the broadcaster_login property value. Channel slug, lower case, as the index last saw it.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBroadcasterLogin() {
        return this.broadcasterLogin;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("broadcaster_id", (n) -> { this.setBroadcasterId(n.getStringValue()); });
        deserializerMap.put("broadcaster_login", (n) -> { this.setBroadcasterLogin(n.getStringValue()); });
        deserializerMap.put("indexed_since", (n) -> { this.setIndexedSince(n.getStringValue()); });
        deserializerMap.put("platform", (n) -> { this.setPlatform(n.getStringValue()); });
        deserializerMap.put("streams", (n) -> { this.setStreams(n.getCollectionOfObjectValues(KickRecordedStream::createFromDiscriminatorValue)); });
        deserializerMap.put("timestamp", (n) -> { this.setTimestamp(n.getStringValue()); });
        deserializerMap.put("warnings", (n) -> { this.setWarnings(n.getCollectionOfObjectValues(StreamIndexWarning::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the indexed_since property value. When the index started recording this channel (ISO 8601).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIndexedSince() {
        return this.indexedSince;
    }
    /**
     * Gets the platform property value. Always kick.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlatform() {
        return this.platform;
    }
    /**
     * Gets the streams property value. Recorded streams, newest first.
     * @return a {@link java.util.List<KickRecordedStream>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<KickRecordedStream> getStreams() {
        return this.streams;
    }
    /**
     * Gets the timestamp property value. Response generation time (ISO 8601).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimestamp() {
        return this.timestamp;
    }
    /**
     * Gets the warnings property value. Coverage warnings, each a code with its values. warning_index_outage and warning_history_starts_at_index_start never appear on Kick.
     * @return a {@link java.util.List<StreamIndexWarning>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<StreamIndexWarning> getWarnings() {
        return this.warnings;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("broadcaster_id", this.getBroadcasterId());
        writer.writeStringValue("broadcaster_login", this.getBroadcasterLogin());
        writer.writeStringValue("indexed_since", this.getIndexedSince());
        writer.writeStringValue("platform", this.getPlatform());
        writer.writeCollectionOfObjectValues("streams", this.getStreams());
        writer.writeStringValue("timestamp", this.getTimestamp());
        writer.writeCollectionOfObjectValues("warnings", this.getWarnings());
    }
    /**
     * Sets the broadcaster_id property value. Kick user id of the broadcaster, the key the index uses.
     * @param value Value to set for the broadcaster_id property.
     */
    public void setBroadcasterId(@jakarta.annotation.Nullable final String value) {
        this.broadcasterId = value;
    }
    /**
     * Sets the broadcaster_login property value. Channel slug, lower case, as the index last saw it.
     * @param value Value to set for the broadcaster_login property.
     */
    public void setBroadcasterLogin(@jakarta.annotation.Nullable final String value) {
        this.broadcasterLogin = value;
    }
    /**
     * Sets the indexed_since property value. When the index started recording this channel (ISO 8601).
     * @param value Value to set for the indexed_since property.
     */
    public void setIndexedSince(@jakarta.annotation.Nullable final String value) {
        this.indexedSince = value;
    }
    /**
     * Sets the platform property value. Always kick.
     * @param value Value to set for the platform property.
     */
    public void setPlatform(@jakarta.annotation.Nullable final String value) {
        this.platform = value;
    }
    /**
     * Sets the streams property value. Recorded streams, newest first.
     * @param value Value to set for the streams property.
     */
    public void setStreams(@jakarta.annotation.Nullable final java.util.List<KickRecordedStream> value) {
        this.streams = value;
    }
    /**
     * Sets the timestamp property value. Response generation time (ISO 8601).
     * @param value Value to set for the timestamp property.
     */
    public void setTimestamp(@jakarta.annotation.Nullable final String value) {
        this.timestamp = value;
    }
    /**
     * Sets the warnings property value. Coverage warnings, each a code with its values. warning_index_outage and warning_history_starts_at_index_start never appear on Kick.
     * @param value Value to set for the warnings property.
     */
    public void setWarnings(@jakarta.annotation.Nullable final java.util.List<StreamIndexWarning> value) {
        this.warnings = value;
    }
}
