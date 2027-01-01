// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
class ReachedObjectivesInput implements AdditionalDataHolder, Parsable {
    ///  Objective IDs of this team. Each must be in the match's selectedObjectives.
    Iterable<String>? acceptedTeam;
    ///  Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    @override
    Map<String, Object?> additionalData;
    ///  Objective IDs of this team. Each must be in the match's selectedObjectives.
    Iterable<String>? creatorTeam;
    /// Instantiates a new [ReachedObjectivesInput] and sets the default values.
    ReachedObjectivesInput() :  
        additionalData = {};
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static ReachedObjectivesInput createFromDiscriminatorValue(ParseNode parseNode) {
        return ReachedObjectivesInput();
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
        writer.writeAdditionalData(additionalData);
    }
}
