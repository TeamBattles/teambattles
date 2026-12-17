// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './billing_entitlements.dart';
import './billing_subscription.dart';
import './billing_summary_developer_plan.dart';
import './billing_summary_tier.dart';

/// auto generated
/// The API key owner's billing state.
class BillingSummary implements Parsable {
    ///  The owner's API plan. api_free means no developer subscription.
    BillingSummaryDeveloperPlan? developerPlan;
    ///  Feature keys the owner is entitled to.
    BillingEntitlements? entitlements;
    ///  Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
    Iterable<BillingSubscription>? subscriptions;
    ///  The owner's effective consumer tier, including any active referral trial. default means no paid tier.
    BillingSummaryTier? tier;
    ///  ISO 8601 timestamp.
    String? timestamp;
    /// Creates a new instance of the appropriate class based on discriminator value
    ///  [parseNode] The parse node to use to read the discriminator value and create the object
    static BillingSummary createFromDiscriminatorValue(ParseNode parseNode) {
        return BillingSummary();
    }
    /// The deserialization information for the current model
    @override
    Map<String, void Function(ParseNode)> getFieldDeserializers() {
        var deserializerMap = <String, void Function(ParseNode)>{};
        deserializerMap['developerPlan'] = (node) => developerPlan = node.getEnumValue<BillingSummaryDeveloperPlan>((stringValue) => BillingSummaryDeveloperPlan.values.where((enumVal) => enumVal.value == stringValue).firstOrNull);
        deserializerMap['entitlements'] = (node) => entitlements = node.getObjectValue<BillingEntitlements>(BillingEntitlements.createFromDiscriminatorValue);
        deserializerMap['subscriptions'] = (node) => subscriptions = node.getCollectionOfObjectValues<BillingSubscription>(BillingSubscription.createFromDiscriminatorValue);
        deserializerMap['tier'] = (node) => tier = node.getEnumValue<BillingSummaryTier>((stringValue) => BillingSummaryTier.values.where((enumVal) => enumVal.value == stringValue).firstOrNull);
        deserializerMap['timestamp'] = (node) => timestamp = node.getStringValue();
        return deserializerMap;
    }
    /// Serializes information the current object
    ///  [writer] Serialization writer to use to serialize this model
    @override
    void serialize(SerializationWriter writer) {
        writer.writeEnumValue<BillingSummaryDeveloperPlan>('developerPlan', developerPlan, (e) => e?.value);
        writer.writeObjectValue<BillingEntitlements>('entitlements', entitlements);
        writer.writeCollectionOfObjectValues<BillingSubscription>('subscriptions', subscriptions);
        writer.writeEnumValue<BillingSummaryTier>('tier', tier, (e) => e?.value);
        writer.writeStringValue('timestamp', timestamp);
    }
}
