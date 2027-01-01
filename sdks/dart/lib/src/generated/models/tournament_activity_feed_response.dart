// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './tournament_activity_entry.dart';

/// auto generated
/// The tournament organizer activity feed.
class TournamentActivityFeedResponse implements Parsable {
    ///  Activity entries of this page, newest first.
    Iterable<TournamentActivityEntry>? activities;
    ///  Number of entries on this page.
    int? count;
    ///  Whether there are older entries.
    bool? hasMore;
    ///  Send it back as `cursor` for the next page. Null on the last one.
    String? nextCursor;
    ///  Response generation time (ISO 8601).
    String? timestamp;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static TournamentActivityFeedResponse createFromDiscriminatorValue(ParseNode parseNode) {
        return TournamentActivityFeedResponse();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['activities'] = (node) => activities = node.getCollectionOfObjectValues<TournamentActivityEntry>(TournamentActivityEntry.createFromDiscriminatorValue);
        deserializerMap['count'] = (node) => count = node.getIntValue();
        deserializerMap['hasMore'] = (node) => hasMore = node.getBoolValue();
        deserializerMap['nextCursor'] = (node) => nextCursor = node.getStringValue();
        deserializerMap['timestamp'] = (node) => timestamp = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeCollectionOfObjectValues<TournamentActivityEntry>('activities', activities);
        writer.writeIntValue('count', count);
        writer.writeBoolValue('hasMore', value:hasMore);
        writer.writeStringValue('nextCursor', nextCursor);
        writer.writeStringValue('timestamp', timestamp);
    }
}
