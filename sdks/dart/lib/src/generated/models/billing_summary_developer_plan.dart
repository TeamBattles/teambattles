// ignore_for_file: type=lint
/// auto generated
///  The owner's API plan. api_free means no developer subscription.
enum BillingSummaryDeveloperPlan {
    apiFree('api_free'),
    apiPro('api_pro'),
    apiBusiness('api_business');
    const BillingSummaryDeveloperPlan(this.value);
    final String value;
}
