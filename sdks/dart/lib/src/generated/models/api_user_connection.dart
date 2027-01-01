// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// API-safe public account connection.
class ApiUserConnection implements Parsable {
    ///  ISO 8601 timestamp.
    String? connectedAt;
    ///  Connection ID.
    String? id;
    ///  The isPrimary property
    bool? isPrimary;
    ///  True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
    bool? isVerified;
    ///  Connected platform.
    String? platform;
    ///  The url property
    String? url;
    ///  The username property
    String? username;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static ApiUserConnection createFromDiscriminatorValue(ParseNode parseNode) {
        return ApiUserConnection();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['connectedAt'] = (node) => connectedAt = node.getStringValue();
        deserializerMap['id'] = (node) => id = node.getStringValue();
        deserializerMap['isPrimary'] = (node) => isPrimary = node.getBoolValue();
        deserializerMap['isVerified'] = (node) => isVerified = node.getBoolValue();
        deserializerMap['platform'] = (node) => platform = node.getStringValue();
        deserializerMap['url'] = (node) => url = node.getStringValue();
        deserializerMap['username'] = (node) => username = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeStringValue('connectedAt', connectedAt);
        writer.writeStringValue('id', id);
        writer.writeBoolValue('isPrimary', value:isPrimary);
        writer.writeBoolValue('isVerified', value:isVerified);
        writer.writeStringValue('platform', platform);
        writer.writeStringValue('url', url);
        writer.writeStringValue('username', username);
    }
}
