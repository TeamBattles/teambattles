// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './billing_payment_items.dart';
import './billing_payment_status.dart';

/// auto generated
/// One payment made by the API key owner.
class BillingPayment implements Parsable {
    ///  Total amount in the smallest unit of the currency, as a string: "1999" is 19.99 USD.
    String? amount;
    ///  ISO 8601 timestamp.
    String? createdAt;
    ///  ISO 4217 currency code.
    String? currency;
    ///  Payment ID.
    String? id;
    ///  True when the owner bought this for another user. The recipient is not disclosed.
    bool? isGift;
    ///  The items property
    Iterable<BillingPaymentItems>? items;
    ///  The paymentMethod property
    String? paymentMethod;
    ///  The status property
    BillingPaymentStatus? status;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static BillingPayment createFromDiscriminatorValue(ParseNode parseNode) {
        return BillingPayment();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['amount'] = (node) => amount = node.getStringValue();
        deserializerMap['createdAt'] = (node) => createdAt = node.getStringValue();
        deserializerMap['currency'] = (node) => currency = node.getStringValue();
        deserializerMap['id'] = (node) => id = node.getStringValue();
        deserializerMap['isGift'] = (node) => isGift = node.getBoolValue();
        deserializerMap['items'] = (node) => items = node.getCollectionOfObjectValues<BillingPaymentItems>(BillingPaymentItems.createFromDiscriminatorValue);
        deserializerMap['paymentMethod'] = (node) => paymentMethod = node.getStringValue();
        deserializerMap['status'] = (node) => status = node.getEnumValue<BillingPaymentStatus>((stringValue) => BillingPaymentStatus.values.where((enumVal) => enumVal.value == stringValue).firstOrNull);
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeStringValue('amount', amount);
        writer.writeStringValue('createdAt', createdAt);
        writer.writeStringValue('currency', currency);
        writer.writeStringValue('id', id);
        writer.writeBoolValue('isGift', value:isGift);
        writer.writeCollectionOfObjectValues<BillingPaymentItems>('items', items);
        writer.writeStringValue('paymentMethod', paymentMethod);
        writer.writeEnumValue<BillingPaymentStatus>('status', status, (e) => e?.value);
    }
}
