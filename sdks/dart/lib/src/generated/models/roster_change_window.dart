// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './roster_change_window_time.dart';

/// auto generated
class RosterChangeWindow implements Parsable {
    ///  The days property
    Iterable<String>? days;
    ///  The time property
    RosterChangeWindow_time? time;
    ///  The timezone property
    String? timezone;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static RosterChangeWindow createFromDiscriminatorValue(ParseNode parseNode) {
        return RosterChangeWindow();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['days'] = (node) => days = node.getCollectionOfPrimitiveValues<String>();
        deserializerMap['time'] = (node) => time = node.getObjectValue<RosterChangeWindow_time>(RosterChangeWindow_time.createFromDiscriminatorValue);
        deserializerMap['timezone'] = (node) => timezone = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeCollectionOfPrimitiveValues<String?>('days', days);
        writer.writeObjectValue<RosterChangeWindow_time>('time', time);
        writer.writeStringValue('timezone', timezone);
    }
}
