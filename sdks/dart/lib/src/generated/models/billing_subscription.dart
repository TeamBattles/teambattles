// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './billing_assigned_org.dart';
import './billing_subscription_category.dart';
import './billing_subscription_status.dart';

/// auto generated
/// One of the API key owner's active subscriptions.
class BillingSubscription implements Parsable {
    ///  Organization this subscription's tier is assigned to, if any.
    BillingAssignedOrg? assignedOrg;
    ///  Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
    BillingSubscriptionCategory? category;
    ///  End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
    String? currentPeriodEnd;
    ///  When the subscription ends (ISO 8601). Null while it renews automatically.
    String? endsAt;
    ///  Subscription ID at the payment provider.
    String? id;
    ///  Billing interval: month or year. Null when the plan has none (for example Enterprise).
    String? interval;
    ///  ISO 8601 timestamp.
    String? startedAt;
    ///  active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
    BillingSubscriptionStatus? status;
    ///  Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
    String? tier;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static BillingSubscription createFromDiscriminatorValue(ParseNode parseNode) {
        return BillingSubscription();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['assignedOrg'] = (node) => assignedOrg = node.getObjectValue<BillingAssignedOrg>(BillingAssignedOrg.createFromDiscriminatorValue);
        deserializerMap['category'] = (node) => category = node.getEnumValue<BillingSubscriptionCategory>((stringValue) => BillingSubscriptionCategory.values.where((enumVal) => enumVal.value == stringValue).firstOrNull);
        deserializerMap['currentPeriodEnd'] = (node) => currentPeriodEnd = node.getStringValue();
        deserializerMap['endsAt'] = (node) => endsAt = node.getStringValue();
        deserializerMap['id'] = (node) => id = node.getStringValue();
        deserializerMap['interval'] = (node) => interval = node.getStringValue();
        deserializerMap['startedAt'] = (node) => startedAt = node.getStringValue();
        deserializerMap['status'] = (node) => status = node.getEnumValue<BillingSubscriptionStatus>((stringValue) => BillingSubscriptionStatus.values.where((enumVal) => enumVal.value == stringValue).firstOrNull);
        deserializerMap['tier'] = (node) => tier = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeObjectValue<BillingAssignedOrg>('assignedOrg', assignedOrg);
        writer.writeEnumValue<BillingSubscriptionCategory>('category', category, (e) => e?.value);
        writer.writeStringValue('currentPeriodEnd', currentPeriodEnd);
        writer.writeStringValue('endsAt', endsAt);
        writer.writeStringValue('id', id);
        writer.writeStringValue('interval', interval);
        writer.writeStringValue('startedAt', startedAt);
        writer.writeEnumValue<BillingSubscriptionStatus>('status', status, (e) => e?.value);
        writer.writeStringValue('tier', tier);
    }
}
