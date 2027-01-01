// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './org_invite_status.dart';

/// auto generated
/// A personal invite to an organization.
class OrgInvite implements Parsable {
    ///  Invite time (ISO 8601).
    String? createdAt;
    ///  Invite ID.
    String? id;
    ///  PENDING: the player has not answered the new invite yet.
    OrgInviteStatus? status;
    ///  User ID of the invited player.
    String? userId;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static OrgInvite createFromDiscriminatorValue(ParseNode parseNode) {
        return OrgInvite();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['createdAt'] = (node) => createdAt = node.getStringValue();
        deserializerMap['id'] = (node) => id = node.getStringValue();
        deserializerMap['status'] = (node) => status = node.getEnumValue<OrgInviteStatus>((stringValue) => OrgInviteStatus.values.where((enumVal) => enumVal.value == stringValue).firstOrNull);
        deserializerMap['userId'] = (node) => userId = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeStringValue('createdAt', createdAt);
        writer.writeStringValue('id', id);
        writer.writeEnumValue<OrgInviteStatus>('status', status, (e) => e?.value);
        writer.writeStringValue('userId', userId);
    }
}
