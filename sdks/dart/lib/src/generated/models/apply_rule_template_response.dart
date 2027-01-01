// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
class ApplyRuleTemplateResponse implements Parsable {
    ///  When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
    String? rosterChangeWindowFrom;
    ///  The rulesId property
    String? rulesId;
    ///  The success property
    bool? success;
    ///  The timestamp property
    String? timestamp;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static ApplyRuleTemplateResponse createFromDiscriminatorValue(ParseNode parseNode) {
        return ApplyRuleTemplateResponse();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['rosterChangeWindowFrom'] = (node) => rosterChangeWindowFrom = node.getStringValue();
        deserializerMap['rulesId'] = (node) => rulesId = node.getStringValue();
        deserializerMap['success'] = (node) => success = node.getBoolValue();
        deserializerMap['timestamp'] = (node) => timestamp = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeStringValue('rosterChangeWindowFrom', rosterChangeWindowFrom);
        writer.writeStringValue('rulesId', rulesId);
        writer.writeBoolValue('success', value:success);
        writer.writeStringValue('timestamp', timestamp);
    }
}
