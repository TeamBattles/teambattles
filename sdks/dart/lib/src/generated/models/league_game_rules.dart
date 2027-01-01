// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './roster_change_window.dart';

/// auto generated
class LeagueGameRules implements AdditionalDataHolder, Parsable {
    ///  Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    @override
    Map<String, Object?> additionalData;
    ///  The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
    RosterChangeWindow? rosterChangeWindowBefore;
    ///  When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
    String? rosterChangeWindowFrom;
    /// Instantiates a new [LeagueGameRules] and sets the default values.
    LeagueGameRules() :  
        additionalData = {};
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static LeagueGameRules createFromDiscriminatorValue(ParseNode parseNode) {
        return LeagueGameRules();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['rosterChangeWindowBefore'] = (node) => rosterChangeWindowBefore = node.getObjectValue<RosterChangeWindow>(RosterChangeWindow.createFromDiscriminatorValue);
        deserializerMap['rosterChangeWindowFrom'] = (node) => rosterChangeWindowFrom = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeObjectValue<RosterChangeWindow>('rosterChangeWindowBefore', rosterChangeWindowBefore);
        writer.writeStringValue('rosterChangeWindowFrom', rosterChangeWindowFrom);
        writer.writeAdditionalData(additionalData);
    }
}
