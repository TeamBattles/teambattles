// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './kick_recorded_stream_recording.dart';

/// auto generated
/// One recorded Kick stream.
class KickRecordedStream implements Parsable {
    ///  Seconds from the start to the end, or to when it was last seen live.
    int? durationSeconds;
    ///  Stream end (ISO 8601); null while it was still live at the last pass.
    String? endedAt;
    ///  Category name, when Kick reported one.
    String? game;
    ///  Always null on Kick; recording_url locates it.
    UntypedNode? host;
    ///  Channel slug when the stream ran.
    String? login;
    ///  Always null on Kick; recording_url locates it.
    UntypedNode? pathTimestamp;
    ///  available: found on Kick's video CDN. unverified: not checked yet, or not found. removed: Kick deleted it (only sent when the index keeps removed recordings).
    KickRecordedStreamRecording? recording;
    ///  The recording's playlist URL. Present only while recording is available, even when the index holds a URL for an unverified or removed stream.
    String? recordingUrl;
    ///  When the recording was found removed (ISO 8601), else null.
    String? removedAt;
    ///  Stream start (ISO 8601).
    String? startedAt;
    ///  Kick livestream id (a UUID).
    String? streamId;
    ///  Stream title from Kick's live list; empty when Kick gave none, and on streams that ended before the index stored Kick titles (2026-12-12).
    String? title;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static KickRecordedStream createFromDiscriminatorValue(ParseNode parseNode) {
        return KickRecordedStream();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['duration_seconds'] = (node) => durationSeconds = node.getIntValue();
        deserializerMap['ended_at'] = (node) => endedAt = node.getStringValue();
        deserializerMap['game'] = (node) => game = node.getStringValue();
        deserializerMap['host'] = (node) => host = node.getObjectValue<UntypedNode>(UntypedNode.createFromDiscriminatorValue);
        deserializerMap['login'] = (node) => login = node.getStringValue();
        deserializerMap['path_timestamp'] = (node) => pathTimestamp = node.getObjectValue<UntypedNode>(UntypedNode.createFromDiscriminatorValue);
        deserializerMap['recording'] = (node) => recording = node.getEnumValue<KickRecordedStreamRecording>((stringValue) => KickRecordedStreamRecording.values.where((enumVal) => enumVal.value == stringValue).firstOrNull);
        deserializerMap['recording_url'] = (node) => recordingUrl = node.getStringValue();
        deserializerMap['removed_at'] = (node) => removedAt = node.getStringValue();
        deserializerMap['started_at'] = (node) => startedAt = node.getStringValue();
        deserializerMap['stream_id'] = (node) => streamId = node.getStringValue();
        deserializerMap['title'] = (node) => title = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeIntValue('duration_seconds', durationSeconds);
        writer.writeStringValue('ended_at', endedAt);
        writer.writeStringValue('game', game);
        writer.writeObjectValue<UntypedNode>('host', host);
        writer.writeStringValue('login', login);
        writer.writeObjectValue<UntypedNode>('path_timestamp', pathTimestamp);
        writer.writeEnumValue<KickRecordedStreamRecording>('recording', recording, (e) => e?.value);
        writer.writeStringValue('recording_url', recordingUrl);
        writer.writeStringValue('removed_at', removedAt);
        writer.writeStringValue('started_at', startedAt);
        writer.writeStringValue('stream_id', streamId);
        writer.writeStringValue('title', title);
    }
}
