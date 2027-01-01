// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import '../../../../models/error.dart';
import '../../../../models/remove_team_member_response.dart';
import './role/role_request_builder.dart';
import './with_user_item_request_builder_delete_query_parameters.dart';

/// auto generated
/// Builds and executes requests for operations under \teams\{identifier}\members\{userId}
class WithUserItemRequestBuilder extends BaseRequestBuilder<WithUserItemRequestBuilder> {
    ///  The role property
    RoleRequestBuilder get role {
        return RoleRequestBuilder(pathParameters, requestAdapter);
    }
    /// Clones the requestbuilder.
    @override
    WithUserItemRequestBuilder clone() {
        return WithUserItemRequestBuilder(pathParameters, requestAdapter);
    }
    /// Instantiates a new [WithUserItemRequestBuilder] and sets the default values.
    ///  [pathParameters] Path parameters for the request
    ///  [requestAdapter] The request adapter to use to execute the requests.
    WithUserItemRequestBuilder(Map<String, dynamic> pathParameters, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/teams/{identifier}/members/{userId}{?revokeInviteLinks*}", pathParameters) ;
    /// Instantiates a new [WithUserItemRequestBuilder] and sets the default values.
    ///  [rawUrl] The raw URL to use for the request builder.
    ///  [requestAdapter] The request adapter to use to execute the requests.
    WithUserItemRequestBuilder.withUrl(String rawUrl, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/teams/{identifier}/members/{userId}{?revokeInviteLinks*}", {RequestInformation.rawUrlKey : rawUrl}) ;
    /// Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team's organization; any member may remove themselves. A co-captain cannot remove another co-captain. The team captain cannot be removed this way - disband the team or transfer captaincy first. A removed member can come back with a new invite or with an invite link that still works, unless you revoke the open links with `revokeInviteLinks=true`. Nobody else is ever kept on a team, but when the team plays in a league, the league's roster rules apply to removing another member: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
    ///  [requestConfiguration] Configuration for the request such as headers, query parameters, and middleware options.
    Future<RemoveTeamMemberResponse?> deleteAsync([void Function(RequestConfiguration<WithUserItemRequestBuilderDeleteQueryParameters>)? requestConfiguration]) async {
        var requestInfo = toDeleteRequestInformation(requestConfiguration);
        final errorMapping = <String, ParsableFactory<Parsable>>{
            '400' :  Error.createFromDiscriminatorValue,
            '401' :  Error.createFromDiscriminatorValue,
            '403' :  Error.createFromDiscriminatorValue,
            '404' :  Error.createFromDiscriminatorValue,
            '429' :  Error.createFromDiscriminatorValue,
            '500' :  Error.createFromDiscriminatorValue,
        };
        return await requestAdapter.send<RemoveTeamMemberResponse>(requestInfo, RemoveTeamMemberResponse.createFromDiscriminatorValue, errorMapping);
    }
    /// Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team's organization; any member may remove themselves. A co-captain cannot remove another co-captain. The team captain cannot be removed this way - disband the team or transfer captaincy first. A removed member can come back with a new invite or with an invite link that still works, unless you revoke the open links with `revokeInviteLinks=true`. Nobody else is ever kept on a team, but when the team plays in a league, the league's roster rules apply to removing another member: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
    ///  [requestConfiguration] Configuration for the request such as headers, query parameters, and middleware options.
    RequestInformation toDeleteRequestInformation([void Function(RequestConfiguration<WithUserItemRequestBuilderDeleteQueryParameters>)? requestConfiguration]) {
        var requestInfo = RequestInformation(httpMethod : HttpMethod.delete, urlTemplate : urlTemplate, pathParameters :  pathParameters);
        requestInfo.configure<WithUserItemRequestBuilderDeleteQueryParameters>(requestConfiguration, () => WithUserItemRequestBuilderDeleteQueryParameters());
        requestInfo.headers.put('Accept', 'application/json');
        return requestInfo;
    }
}
