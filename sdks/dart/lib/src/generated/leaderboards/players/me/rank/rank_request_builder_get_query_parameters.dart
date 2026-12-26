// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import '../../../../models/leaderboard_sort_by.dart';

/// auto generated
/// Returns the API key owner's own rank in the global player leaderboard (the principal is ranked, so there is no identifier path param, unlike the team and organization rank endpoints). Sort with sortBy (wins, winRate, or experience; default wins). Ranks are recalculated about every 15 minutes, so a rank can lag behind the latest matches. rank is null when the owner has no completed matches, has a private profile, or is currently banned, and until the first recalculation after the first match. gameSlug is not supported and returns 400. Requires users.profile:read.
class RankRequestBuilderGetQueryParameters implements AbstractQueryParameters {
    LeaderboardSortBy? sortBy;
    /// Extracts the query parameters into a map for the URI template parsing.
    @override
    Map<String, dynamic> toMap() {
        return {
            'sortBy' : sortBy,
        };
    }
}
