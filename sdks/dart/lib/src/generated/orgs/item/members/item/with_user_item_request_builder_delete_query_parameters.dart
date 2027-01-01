// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// Removes a member from an organization. The caller (key owner) must be an organization admin. The organization owner cannot be removed this way - transfer ownership first. A removed member can come back with a new invite or with an invite link that still works, unless you revoke the open links with `revokeInviteLinks=true`. Requires orgs.roster:read-write.
class WithUserItemRequestBuilderDeleteQueryParameters implements AbstractQueryParameters {
    ///  Set to `true` to also revoke every open invite link of the organization. Has no effect when you remove yourself.
    bool? revokeInviteLinks;
    /// Extracts the query parameters into a map for the URI template parsing.
    @override
    Map<String, dynamic> toMap() {
        return {
            'revokeInviteLinks' : revokeInviteLinks,
        };
    }
}
