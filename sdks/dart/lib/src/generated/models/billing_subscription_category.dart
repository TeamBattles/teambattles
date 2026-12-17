// ignore_for_file: type=lint
/// auto generated
///  Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
enum BillingSubscriptionCategory {
    consumer('consumer'),
    developer('developer');
    const BillingSubscriptionCategory(this.value);
    final String value;
}
