// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// The match objectives each team reached, as confirmed when the match was completed. Both lists are empty before that and when nothing was confirmed.
class ReachedObjectivesOutput implements Parsable {
    ///  Objective IDs of this team.
    Iterable<String>? acceptedTeam;
    ///  Objective IDs of this team.
    Iterable<String>? creatorTeam;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static ReachedObjectivesOutput createFromDiscriminatorValue(ParseNode parseNode) {
        return ReachedObjectivesOutput();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['acceptedTeam'] = (node) => acceptedTeam = node.getCollectionOfPrimitiveValues<String>();
        deserializerMap['creatorTeam'] = (node) => creatorTeam = node.getCollectionOfPrimitiveValues<String>();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeCollectionOfPrimitiveValues<String?>('acceptedTeam', acceptedTeam);
        writer.writeCollectionOfPrimitiveValues<String?>('creatorTeam', creatorTeam);
    }
}
