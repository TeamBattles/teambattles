package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * One recorded Kick stream.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class KickRecordedStream implements Parsable {
    /**
     * Seconds from the start to the end, or to when it was last seen live.
     */
    private Integer durationSeconds;
    /**
     * Stream end (ISO 8601); null while it was still live at the last pass.
     */
    private String endedAt;
    /**
     * Category name, when Kick reported one.
     */
    private String game;
    /**
     * Always null on Kick; recording_url locates it.
     */
    private UntypedNode host;
    /**
     * Channel slug when the stream ran.
     */
    private String login;
    /**
     * Always null on Kick; recording_url locates it.
     */
    private UntypedNode pathTimestamp;
    /**
     * available: found on Kick&apos;s video CDN. unverified: not checked yet, or not found. removed: Kick deleted it (only sent when the index keeps removed recordings).
     */
    private KickRecordedStreamRecording recording;
    /**
     * The recording&apos;s playlist URL. Present only while recording is available, even when the index holds a URL for an unverified or removed stream.
     */
    private String recordingUrl;
    /**
     * When the recording was found removed (ISO 8601), else null.
     */
    private String removedAt;
    /**
     * Stream start (ISO 8601).
     */
    private String startedAt;
    /**
     * Kick livestream id (a UUID).
     */
    private String streamId;
    /**
     * Stream title from Kick&apos;s live list; empty when Kick gave none, and on streams that ended before the index stored Kick titles (2026-12-12).
     */
    private String title;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link KickRecordedStream}
     */
    @jakarta.annotation.Nonnull
    public static KickRecordedStream createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new KickRecordedStream();
    }
    /**
     * Gets the duration_seconds property value. Seconds from the start to the end, or to when it was last seen live.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getDurationSeconds() {
        return this.durationSeconds;
    }
    /**
     * Gets the ended_at property value. Stream end (ISO 8601); null while it was still live at the last pass.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEndedAt() {
        return this.endedAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("duration_seconds", (n) -> { this.setDurationSeconds(n.getIntegerValue()); });
        deserializerMap.put("ended_at", (n) -> { this.setEndedAt(n.getStringValue()); });
        deserializerMap.put("game", (n) -> { this.setGame(n.getStringValue()); });
        deserializerMap.put("host", (n) -> { this.setHost(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("login", (n) -> { this.setLogin(n.getStringValue()); });
        deserializerMap.put("path_timestamp", (n) -> { this.setPathTimestamp(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("recording", (n) -> { this.setRecording(n.getEnumValue(KickRecordedStreamRecording::forValue)); });
        deserializerMap.put("recording_url", (n) -> { this.setRecordingUrl(n.getStringValue()); });
        deserializerMap.put("removed_at", (n) -> { this.setRemovedAt(n.getStringValue()); });
        deserializerMap.put("started_at", (n) -> { this.setStartedAt(n.getStringValue()); });
        deserializerMap.put("stream_id", (n) -> { this.setStreamId(n.getStringValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the game property value. Category name, when Kick reported one.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGame() {
        return this.game;
    }
    /**
     * Gets the host property value. Always null on Kick; recording_url locates it.
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getHost() {
        return this.host;
    }
    /**
     * Gets the login property value. Channel slug when the stream ran.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLogin() {
        return this.login;
    }
    /**
     * Gets the path_timestamp property value. Always null on Kick; recording_url locates it.
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getPathTimestamp() {
        return this.pathTimestamp;
    }
    /**
     * Gets the recording property value. available: found on Kick&apos;s video CDN. unverified: not checked yet, or not found. removed: Kick deleted it (only sent when the index keeps removed recordings).
     * @return a {@link KickRecordedStreamRecording}
     */
    @jakarta.annotation.Nullable
    public KickRecordedStreamRecording getRecording() {
        return this.recording;
    }
    /**
     * Gets the recording_url property value. The recording&apos;s playlist URL. Present only while recording is available, even when the index holds a URL for an unverified or removed stream.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRecordingUrl() {
        return this.recordingUrl;
    }
    /**
     * Gets the removed_at property value. When the recording was found removed (ISO 8601), else null.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRemovedAt() {
        return this.removedAt;
    }
    /**
     * Gets the started_at property value. Stream start (ISO 8601).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStartedAt() {
        return this.startedAt;
    }
    /**
     * Gets the stream_id property value. Kick livestream id (a UUID).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStreamId() {
        return this.streamId;
    }
    /**
     * Gets the title property value. Stream title from Kick&apos;s live list; empty when Kick gave none, and on streams that ended before the index stored Kick titles (2026-12-12).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("duration_seconds", this.getDurationSeconds());
        writer.writeStringValue("ended_at", this.getEndedAt());
        writer.writeStringValue("game", this.getGame());
        writer.writeObjectValue("host", this.getHost());
        writer.writeStringValue("login", this.getLogin());
        writer.writeObjectValue("path_timestamp", this.getPathTimestamp());
        writer.writeEnumValue("recording", this.getRecording());
        writer.writeStringValue("recording_url", this.getRecordingUrl());
        writer.writeStringValue("removed_at", this.getRemovedAt());
        writer.writeStringValue("started_at", this.getStartedAt());
        writer.writeStringValue("stream_id", this.getStreamId());
        writer.writeStringValue("title", this.getTitle());
    }
    /**
     * Sets the duration_seconds property value. Seconds from the start to the end, or to when it was last seen live.
     * @param value Value to set for the duration_seconds property.
     */
    public void setDurationSeconds(@jakarta.annotation.Nullable final Integer value) {
        this.durationSeconds = value;
    }
    /**
     * Sets the ended_at property value. Stream end (ISO 8601); null while it was still live at the last pass.
     * @param value Value to set for the ended_at property.
     */
    public void setEndedAt(@jakarta.annotation.Nullable final String value) {
        this.endedAt = value;
    }
    /**
     * Sets the game property value. Category name, when Kick reported one.
     * @param value Value to set for the game property.
     */
    public void setGame(@jakarta.annotation.Nullable final String value) {
        this.game = value;
    }
    /**
     * Sets the host property value. Always null on Kick; recording_url locates it.
     * @param value Value to set for the host property.
     */
    public void setHost(@jakarta.annotation.Nullable final UntypedNode value) {
        this.host = value;
    }
    /**
     * Sets the login property value. Channel slug when the stream ran.
     * @param value Value to set for the login property.
     */
    public void setLogin(@jakarta.annotation.Nullable final String value) {
        this.login = value;
    }
    /**
     * Sets the path_timestamp property value. Always null on Kick; recording_url locates it.
     * @param value Value to set for the path_timestamp property.
     */
    public void setPathTimestamp(@jakarta.annotation.Nullable final UntypedNode value) {
        this.pathTimestamp = value;
    }
    /**
     * Sets the recording property value. available: found on Kick&apos;s video CDN. unverified: not checked yet, or not found. removed: Kick deleted it (only sent when the index keeps removed recordings).
     * @param value Value to set for the recording property.
     */
    public void setRecording(@jakarta.annotation.Nullable final KickRecordedStreamRecording value) {
        this.recording = value;
    }
    /**
     * Sets the recording_url property value. The recording&apos;s playlist URL. Present only while recording is available, even when the index holds a URL for an unverified or removed stream.
     * @param value Value to set for the recording_url property.
     */
    public void setRecordingUrl(@jakarta.annotation.Nullable final String value) {
        this.recordingUrl = value;
    }
    /**
     * Sets the removed_at property value. When the recording was found removed (ISO 8601), else null.
     * @param value Value to set for the removed_at property.
     */
    public void setRemovedAt(@jakarta.annotation.Nullable final String value) {
        this.removedAt = value;
    }
    /**
     * Sets the started_at property value. Stream start (ISO 8601).
     * @param value Value to set for the started_at property.
     */
    public void setStartedAt(@jakarta.annotation.Nullable final String value) {
        this.startedAt = value;
    }
    /**
     * Sets the stream_id property value. Kick livestream id (a UUID).
     * @param value Value to set for the stream_id property.
     */
    public void setStreamId(@jakarta.annotation.Nullable final String value) {
        this.streamId = value;
    }
    /**
     * Sets the title property value. Stream title from Kick&apos;s live list; empty when Kick gave none, and on streams that ended before the index stored Kick titles (2026-12-12).
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
}
