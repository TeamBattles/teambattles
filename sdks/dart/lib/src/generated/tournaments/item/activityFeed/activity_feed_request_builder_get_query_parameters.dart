// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// Returns the tournament's organizer audit log in pages, newest first, resolved by slug. Send `nextCursor` back as `cursor` while `hasMore` is true. `action` is open-ended and grows with new organizer surfaces; treat an unrecognised value as informational. Requires tournaments.tournament_admin:read on the key AND that the caller manages the tournament - the host, a tournament ADMIN, or a tournament MODERATOR. Tournament API access is gated at api_pro on the tournament HOST OWNER's personal developer plan. An organization holding a consumer subscription does not satisfy this - the developer plan ladder has no organization arm.
class ActivityFeedRequestBuilderGetQueryParameters implements AbstractQueryParameters {
    ///  nextCursor of the page before. Leave it out for the first page.
    String? cursor;
    ///  Entries per page, 1-100. Defaults to 50.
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
