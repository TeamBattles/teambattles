// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// Feature keys the owner is entitled to.
class BillingEntitlements implements Parsable {
    ///  API features the owner's developer plan unlocks (for example webhooks, writes).
    Iterable<String>? apiFeatures;
    ///  Account features the owner's consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity's tier and are not listed.
    Iterable<String>? features;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static BillingEntitlements createFromDiscriminatorValue(ParseNode parseNode) {
        return BillingEntitlements();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['apiFeatures'] = (node) => apiFeatures = node.getCollectionOfPrimitiveValues<String>();
        deserializerMap['features'] = (node) => features = node.getCollectionOfPrimitiveValues<String>();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeCollectionOfPrimitiveValues<String?>('apiFeatures', apiFeatures);
        writer.writeCollectionOfPrimitiveValues<String?>('features', features);
    }
}
