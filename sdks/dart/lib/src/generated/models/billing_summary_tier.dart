// ignore_for_file: type=lint
/// auto generated
///  The owner's effective consumer tier, including any active referral trial. default means no paid tier.
enum BillingSummaryTier {
    default_('default'),
    basic('basic'),
    standard('standard'),
    premium('premium');
    const BillingSummaryTier(this.value);
    final String value;
}
