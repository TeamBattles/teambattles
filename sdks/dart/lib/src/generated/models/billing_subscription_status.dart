// ignore_for_file: type=lint
/// auto generated
///  active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
enum BillingSubscriptionStatus {
    active('active'),
    trialing('trialing'),
    nonRenewing('non_renewing');
    const BillingSubscriptionStatus(this.value);
    final String value;
}
