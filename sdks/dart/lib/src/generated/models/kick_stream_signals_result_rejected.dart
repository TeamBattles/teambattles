// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
class KickStreamSignalsResultRejected implements Parsable {
    ///  Why: error_kick_channel_not_found or error_stream_index_add_limit.
    String? code;
    ///  Kick user id as sent; exactly one of id and slug is present.
    String? id;
    ///  Channel slug as sent, in lower case; exactly one of id and slug is present.
    String? slug;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static KickStreamSignalsResultRejected createFromDiscriminatorValue(ParseNode parseNode) {
        return KickStreamSignalsResultRejected();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['code'] = (node) => code = node.getStringValue();
        deserializerMap['id'] = (node) => id = node.getStringValue();
        deserializerMap['slug'] = (node) => slug = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeStringValue('code', code);
        writer.writeStringValue('id', id);
        writer.writeStringValue('slug', slug);
    }
}
