// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
class BillingPaymentItems implements Parsable {
    ///  Line amount in the smallest unit of the currency, as a string.
    String? amount;
    ///  What was bought, for example "Premium" or "Premium (Annual)". Left out when the product is not in the catalog.
    String? name;
    ///  The quantity property
    int? quantity;
    ///  Key of a one-time item, or the payment provider's product id for a plan. Use name to tell plans apart.
    String? sku;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static BillingPaymentItems createFromDiscriminatorValue(ParseNode parseNode) {
        return BillingPaymentItems();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['amount'] = (node) => amount = node.getStringValue();
        deserializerMap['name'] = (node) => name = node.getStringValue();
        deserializerMap['quantity'] = (node) => quantity = node.getIntValue();
        deserializerMap['sku'] = (node) => sku = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeStringValue('amount', amount);
        writer.writeStringValue('name', name);
        writer.writeIntValue('quantity', quantity);
        writer.writeStringValue('sku', sku);
    }
}
