// ignore_for_file: type=lint
/// auto generated
///  Present only when `applied` is `pending`, where it is always AWAITING_APPROVAL. Omitted otherwise. A `noop` leaves the approval status untouched. So does a `direct`, unless it takes back the last change that waited for review, which makes it APPROVED again.
enum TournamentUpdateResponseApprovalStatus {
    notSubmitted('NOT_SUBMITTED'),
    awaitingApproval('AWAITING_APPROVAL'),
    approved('APPROVED'),
    rejected('REJECTED');
    const TournamentUpdateResponseApprovalStatus(this.value);
    final String value;
}
