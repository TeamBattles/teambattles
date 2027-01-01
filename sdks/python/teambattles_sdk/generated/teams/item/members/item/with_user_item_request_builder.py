from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.base_request_builder import BaseRequestBuilder
from kiota_abstractions.base_request_configuration import RequestConfiguration
from kiota_abstractions.default_query_parameters import QueryParameters
from kiota_abstractions.get_path_parameters import get_path_parameters
from kiota_abstractions.method import Method
from kiota_abstractions.request_adapter import RequestAdapter
from kiota_abstractions.request_information import RequestInformation
from kiota_abstractions.request_option import RequestOption
from kiota_abstractions.serialization import Parsable, ParsableFactory
from typing import Any, Optional, TYPE_CHECKING, Union
from warnings import warn

if TYPE_CHECKING:
    from .....models.error import Error
    from .....models.remove_team_member_response import RemoveTeamMemberResponse
    from .role.role_request_builder import RoleRequestBuilder

class WithUserItemRequestBuilder(BaseRequestBuilder):
    """
    Builds and executes requests for operations under /teams/{identifier}/members/{userId}
    """
    def __init__(self,request_adapter: RequestAdapter, path_parameters: Union[str, dict[str, Any]]) -> None:
        """
        Instantiates a new WithUserItemRequestBuilder and sets the default values.
        param path_parameters: The raw url or the url-template parameters for the request.
        param request_adapter: The request adapter to use to execute the requests.
        Returns: None
        """
        super().__init__(request_adapter, "{+baseurl}/teams/{identifier}/members/{userId}{?revokeInviteLinks*}", path_parameters)
    
    async def delete(self,request_configuration: Optional[RequestConfiguration[WithUserItemRequestBuilderDeleteQueryParameters]] = None) -> Optional[RemoveTeamMemberResponse]:
        """
        Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team's organization; any member may remove themselves. A co-captain cannot remove another co-captain. The team captain cannot be removed this way - disband the team or transfer captaincy first. A removed member can come back with a new invite or with an invite link that still works, unless you revoke the open links with `revokeInviteLinks=true`. Nobody else is ever kept on a team, but when the team plays in a league, the league's roster rules apply to removing another member: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
        param request_configuration: Configuration for the request such as headers, query parameters, and middleware options.
        Returns: Optional[RemoveTeamMemberResponse]
        """
        request_info = self.to_delete_request_information(
            request_configuration
        )
        from .....models.error import Error

        error_mapping: dict[str, type[ParsableFactory]] = {
            "400": Error,
            "401": Error,
            "403": Error,
            "404": Error,
            "429": Error,
            "500": Error,
        }
        if not self.request_adapter:
            raise Exception("Http core is null") 
        from .....models.remove_team_member_response import RemoveTeamMemberResponse

        return await self.request_adapter.send_async(request_info, RemoveTeamMemberResponse, error_mapping)
    
    def to_delete_request_information(self,request_configuration: Optional[RequestConfiguration[WithUserItemRequestBuilderDeleteQueryParameters]] = None) -> RequestInformation:
        """
        Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team's organization; any member may remove themselves. A co-captain cannot remove another co-captain. The team captain cannot be removed this way - disband the team or transfer captaincy first. A removed member can come back with a new invite or with an invite link that still works, unless you revoke the open links with `revokeInviteLinks=true`. Nobody else is ever kept on a team, but when the team plays in a league, the league's roster rules apply to removing another member: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
        param request_configuration: Configuration for the request such as headers, query parameters, and middleware options.
        Returns: RequestInformation
        """
        request_info = RequestInformation(Method.DELETE, self.url_template, self.path_parameters)
        request_info.configure(request_configuration)
        request_info.headers.try_add("Accept", "application/json")
        return request_info
    
    def with_url(self,raw_url: str) -> WithUserItemRequestBuilder:
        """
        Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
        param raw_url: The raw URL to use for the request builder.
        Returns: WithUserItemRequestBuilder
        """
        if raw_url is None:
            raise TypeError("raw_url cannot be null.")
        return WithUserItemRequestBuilder(self.request_adapter, raw_url)
    
    @property
    def role(self) -> RoleRequestBuilder:
        """
        The role property
        """
        from .role.role_request_builder import RoleRequestBuilder

        return RoleRequestBuilder(self.request_adapter, self.path_parameters)
    
    @dataclass
    class WithUserItemRequestBuilderDeleteQueryParameters():
        """
        Removes a member from a team, or removes yourself to leave it. To remove another member, the caller (key owner) must be the team captain, a co-captain, or the owner of the team's organization; any member may remove themselves. A co-captain cannot remove another co-captain. The team captain cannot be removed this way - disband the team or transfer captaincy first. A removed member can come back with a new invite or with an invite link that still works, unless you revoke the open links with `revokeInviteLinks=true`. Nobody else is ever kept on a team, but when the team plays in a league, the league's roster rules apply to removing another member: the call is refused with 400 below the minimum roster size, 403 while the roster is locked, and 429 when the team has used up its roster changes for the week. A league can also make players wait after they leave or are removed: until then they cannot join another of its teams. Requires teams.roster:read-write.
        """
        def get_query_parameter(self,original_name: str) -> str:
            """
            Maps the query parameters names to their encoded names for the URI template parsing.
            param original_name: The original query parameter name in the class.
            Returns: str
            """
            if original_name is None:
                raise TypeError("original_name cannot be null.")
            if original_name == "revoke_invite_links":
                return "revokeInviteLinks"
            return original_name
        
        # Set to `true` to also revoke every open invite link of the team. Has no effect when you remove yourself.
        revoke_invite_links: Optional[bool] = None

    
    @dataclass
    class WithUserItemRequestBuilderDeleteRequestConfiguration(RequestConfiguration[WithUserItemRequestBuilderDeleteQueryParameters]):
        """
        Configuration for the request such as headers, query parameters, and middleware options.
        """
        warn("This class is deprecated. Please use the generic RequestConfiguration class generated by the generator.", DeprecationWarning)
    

