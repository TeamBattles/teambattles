// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './kick_stream_signals_body_channels_kind.dart';

/// auto generated
class KickStreamSignalsBodyChannels implements AdditionalDataHolder, Parsable {
    ///  Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    @override
    Map<String, Object?> additionalData;
    ///  Kick user id of the broadcaster. Send exactly one of id or slug.
    String? id;
    ///  favorite: a user starred the channel. follow: a user follows it on Kick. watch: a user watched it live.
    KickStreamSignalsBodyChannelsKind? kind;
    ///  The name in the channel's kick.com URL, in any case: the route lower-cases it before testing the pattern, and the index resolves it to whoever holds it now. Send exactly one of id or slug.
    String? slug;
    /// Instantiates a new [KickStreamSignalsBodyChannels] and sets the default values.
    KickStreamSignalsBodyChannels() :  
        additionalData = {};
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static KickStreamSignalsBodyChannels createFromDiscriminatorValue(ParseNode parseNode) {
        return KickStreamSignalsBodyChannels();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['id'] = (node) => id = node.getStringValue();
        deserializerMap['kind'] = (node) => kind = node.getEnumValue<KickStreamSignalsBodyChannelsKind>((stringValue) => KickStreamSignalsBodyChannelsKind.values.where((enumVal) => enumVal.value == stringValue).firstOrNull);
        deserializerMap['slug'] = (node) => slug = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeStringValue('id', id);
        writer.writeEnumValue<KickStreamSignalsBodyChannelsKind>('kind', kind, (e) => e?.value);
        writer.writeStringValue('slug', slug);
        writer.writeAdditionalData(additionalData);
    }
}
