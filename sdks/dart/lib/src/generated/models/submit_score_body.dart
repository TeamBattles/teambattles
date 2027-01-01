// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './reached_objectives_input.dart';

/// auto generated
/// Map score submission payload for a single map.
class SubmitScoreBody implements AdditionalDataHolder, Parsable {
    ///  Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    @override
    Map<String, Object?> additionalData;
    ///  Creator team score (integer, 0-1000).
    int? creatorTeamScore;
    ///  Map identifier string (e.g. dust2).
    String? mapId;
    ///  Zero-based map index. Must be a non-negative integer.
    int? mapIndex;
    ///  Accepted/opponent team score (integer, 0-1000).
    int? opponentTeamScore;
    ///  Optional. The match objectives each team reached. Counts only with the score that can decide the match, and replaces an earlier report. The other team has to confirm it with the score. What both teams have already agreed on stays confirmed, whether you send it again or not, and objectives of the other team's report that you send back count as agreed. Without this field an earlier report stays. But if this score replaces the last one of the other team that still waited for you, an unconfirmed report of that team is dropped, except for what both teams have already agreed on.
    ReachedObjectivesInput? reachedObjectives;
    ///  Optional storage IDs from POST /api/v1/uploads/image-url (validated for size, content-type and ownership, max 10; preferred over screenshotUrls). Send an ID within an hour after the upload.
    Iterable<String>? screenshotStorageIds;
    ///  Optional external screenshot URLs (validated as public https server-side, max 10). Prefer screenshotStorageIds for validated blobs.
    Iterable<String>? screenshotUrls;
    /// Instantiates a new [SubmitScoreBody] and sets the default values.
    SubmitScoreBody() :  
        additionalData = {};
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static SubmitScoreBody createFromDiscriminatorValue(ParseNode parseNode) {
        return SubmitScoreBody();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['creatorTeamScore'] = (node) => creatorTeamScore = node.getIntValue();
        deserializerMap['mapId'] = (node) => mapId = node.getStringValue();
        deserializerMap['mapIndex'] = (node) => mapIndex = node.getIntValue();
        deserializerMap['opponentTeamScore'] = (node) => opponentTeamScore = node.getIntValue();
        deserializerMap['reachedObjectives'] = (node) => reachedObjectives = node.getObjectValue<ReachedObjectivesInput>(ReachedObjectivesInput.createFromDiscriminatorValue);
        deserializerMap['screenshotStorageIds'] = (node) => screenshotStorageIds = node.getCollectionOfPrimitiveValues<String>();
        deserializerMap['screenshotUrls'] = (node) => screenshotUrls = node.getCollectionOfPrimitiveValues<String>();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeIntValue('creatorTeamScore', creatorTeamScore);
        writer.writeStringValue('mapId', mapId);
        writer.writeIntValue('mapIndex', mapIndex);
        writer.writeIntValue('opponentTeamScore', opponentTeamScore);
        writer.writeObjectValue<ReachedObjectivesInput>('reachedObjectives', reachedObjectives);
        writer.writeCollectionOfPrimitiveValues<String?>('screenshotStorageIds', screenshotStorageIds);
        writer.writeCollectionOfPrimitiveValues<String?>('screenshotUrls', screenshotUrls);
        writer.writeAdditionalData(additionalData);
    }
}
