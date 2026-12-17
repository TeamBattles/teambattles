// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// Returns the API key owner's payment history, newest first, with cursor pagination. Provider order and invoice ids are not exposed, and a gift purchase is flagged with isGift without naming the recipient. The user is always derived from the API key. Requires billing:read on a personal key; developer-app keys are refused.
class PaymentsRequestBuilderGetQueryParameters implements AbstractQueryParameters {
    ///  Opaque continuation cursor from a prior page's nextCursor.
    String? cursor;
    ///  Page size, 1-100. Defaults to 25.
    int? limit;
    /// Extracts the query parameters into a map for the URI template parsing.
    @override
    Map<String, dynamic> toMap() {
        return {
            'cursor' : cursor,
            'limit' : limit,
        };
    }
}
