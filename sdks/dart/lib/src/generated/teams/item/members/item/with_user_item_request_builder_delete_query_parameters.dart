// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team's organization; any member may remove themselves. A co-captain cannot remove another co-captain. The team captain cannot be removed this way - disband the team or transfer captaincy first. A removed member can come back with a new invite or with an invite link that still works, unless you revoke the open links with `revokeInviteLinks=true`. Nobody else is ever kept on a team, but when the team plays in a league, the league's roster rules apply to removing another member: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
class WithUserItemRequestBuilderDeleteQueryParameters implements AbstractQueryParameters {
    ///  Set to `true` to also revoke every open invite link of the team. Has no effect when you remove yourself.
    bool? revokeInviteLinks;
    /// Extracts the query parameters into a map for the URI template parsing.
    @override
    Map<String, dynamic> toMap() {
        return {
            'revokeInviteLinks' : revokeInviteLinks,
        };
    }
}
