// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './reached_objectives_input.dart';

/// auto generated
/// Confirmation payload identifying the map score to confirm.
class ConfirmScoreBody implements AdditionalDataHolder, Parsable {
    ///  Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    @override
    Map<String, Object?> additionalData;
    ///  Zero-based map index to confirm. Must be a non-negative integer.
    int? mapIndex;
    ///  Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
    ReachedObjectivesInput? reachedObjectives;
    ///  Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
    String? version;
    /// Instantiates a new [ConfirmScoreBody] and sets the default values.
    ConfirmScoreBody() :  
        additionalData = {};
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static ConfirmScoreBody createFromDiscriminatorValue(ParseNode parseNode) {
        return ConfirmScoreBody();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['mapIndex'] = (node) => mapIndex = node.getIntValue();
        deserializerMap['reachedObjectives'] = (node) => reachedObjectives = node.getObjectValue<ReachedObjectivesInput>(ReachedObjectivesInput.createFromDiscriminatorValue);
        deserializerMap['version'] = (node) => version = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeIntValue('mapIndex', mapIndex);
        writer.writeObjectValue<ReachedObjectivesInput>('reachedObjectives', reachedObjectives);
        writer.writeStringValue('version', version);
        writer.writeAdditionalData(additionalData);
    }
}
