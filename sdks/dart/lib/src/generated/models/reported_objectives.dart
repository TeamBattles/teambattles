// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// The objectives that were reported with the last score of a match.
class ReportedObjectives implements Parsable {
    ///  Objective IDs of this team.
    Iterable<String>? acceptedTeam;
    ///  Objective IDs of this team.
    Iterable<String>? creatorTeam;
    ///  Whether the other team has agreed to it.
    bool? isConfirmed;
    ///  The team that sent the report, or null if a game server or the league did.
    String? reportedByTeamId;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static ReportedObjectives createFromDiscriminatorValue(ParseNode parseNode) {
        return ReportedObjectives();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['acceptedTeam'] = (node) => acceptedTeam = node.getCollectionOfPrimitiveValues<String>();
        deserializerMap['creatorTeam'] = (node) => creatorTeam = node.getCollectionOfPrimitiveValues<String>();
        deserializerMap['isConfirmed'] = (node) => isConfirmed = node.getBoolValue();
        deserializerMap['reportedByTeamId'] = (node) => reportedByTeamId = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeCollectionOfPrimitiveValues<String?>('acceptedTeam', acceptedTeam);
        writer.writeCollectionOfPrimitiveValues<String?>('creatorTeam', creatorTeam);
        writer.writeBoolValue('isConfirmed', value:isConfirmed);
        writer.writeStringValue('reportedByTeamId', reportedByTeamId);
    }
}
