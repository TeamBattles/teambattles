// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
class RosterChangeWindow_time implements Parsable {
    ///  The end property
    String? end;
    ///  The start property
    String? start;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static RosterChangeWindow_time createFromDiscriminatorValue(ParseNode parseNode) {
        return RosterChangeWindow_time();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['end'] = (node) => end = node.getStringValue();
        deserializerMap['start'] = (node) => start = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeStringValue('end', end);
        writer.writeStringValue('start', start);
    }
}
