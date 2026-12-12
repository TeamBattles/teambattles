// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './kick_recorded_stream.dart';
import './stream_index_warning.dart';

/// auto generated
/// A Kick channel's recorded stream history from the Battles Replay Indexer.
class KickStreamHistory implements Parsable {
    ///  Kick user id of the broadcaster, the key the index uses.
    String? broadcasterId;
    ///  Channel slug, lower case, as the index last saw it.
    String? broadcasterLogin;
    ///  When the index started recording this channel (ISO 8601).
    String? indexedSince;
    ///  Always kick.
    String? platform;
    ///  Recorded streams, newest first.
    Iterable<KickRecordedStream>? streams;
    ///  Response generation time (ISO 8601).
    String? timestamp;
    ///  Coverage warnings, each a code with its values. warning_index_outage and warning_history_starts_at_index_start never appear on Kick.
    Iterable<StreamIndexWarning>? warnings;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static KickStreamHistory createFromDiscriminatorValue(ParseNode parseNode) {
        return KickStreamHistory();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['broadcaster_id'] = (node) => broadcasterId = node.getStringValue();
        deserializerMap['broadcaster_login'] = (node) => broadcasterLogin = node.getStringValue();
        deserializerMap['indexed_since'] = (node) => indexedSince = node.getStringValue();
        deserializerMap['platform'] = (node) => platform = node.getStringValue();
        deserializerMap['streams'] = (node) => streams = node.getCollectionOfObjectValues<KickRecordedStream>(KickRecordedStream.createFromDiscriminatorValue);
        deserializerMap['timestamp'] = (node) => timestamp = node.getStringValue();
        deserializerMap['warnings'] = (node) => warnings = node.getCollectionOfObjectValues<StreamIndexWarning>(StreamIndexWarning.createFromDiscriminatorValue);
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeStringValue('broadcaster_id', broadcasterId);
        writer.writeStringValue('broadcaster_login', broadcasterLogin);
        writer.writeStringValue('indexed_since', indexedSince);
        writer.writeStringValue('platform', platform);
        writer.writeCollectionOfObjectValues<KickRecordedStream>('streams', streams);
        writer.writeStringValue('timestamp', timestamp);
        writer.writeCollectionOfObjectValues<StreamIndexWarning>('warnings', warnings);
    }
}
