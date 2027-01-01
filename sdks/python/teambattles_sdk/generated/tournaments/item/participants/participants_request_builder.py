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
    from ....models.error import Error
    from ....models.tournament_participants_response import TournamentParticipantsResponse
    from .item.with_participant_item_request_builder import WithParticipantItemRequestBuilder

class ParticipantsRequestBuilder(BaseRequestBuilder):
    """
    Builds and executes requests for operations under /tournaments/{identifier}/participants
    """
    def __init__(self,request_adapter: RequestAdapter, path_parameters: Union[str, dict[str, Any]]) -> None:
        """
        Instantiates a new ParticipantsRequestBuilder and sets the default values.
        param path_parameters: The raw url or the url-template parameters for the request.
        param request_adapter: The request adapter to use to execute the requests.
        Returns: None
        """
        super().__init__(request_adapter, "{+baseurl}/tournaments/{identifier}/participants", path_parameters)
    
    def by_participant_id(self,participant_id: str) -> WithParticipantItemRequestBuilder:
        """
        Gets an item from the teambattles_sdk.generated.tournaments.item.participants.item collection
        param participant_id: Tournament participant ID.
        Returns: WithParticipantItemRequestBuilder
        """
        if participant_id is None:
            raise TypeError("participant_id cannot be null.")
        from .item.with_participant_item_request_builder import WithParticipantItemRequestBuilder

        url_tpl_params = get_path_parameters(self.path_parameters)
        url_tpl_params["participantId"] = participant_id
        return WithParticipantItemRequestBuilder(self.request_adapter, url_tpl_params)
    
    async def get(self,request_configuration: Optional[RequestConfiguration[QueryParameters]] = None) -> Optional[TournamentParticipantsResponse]:
        """
        Returns the teams in the tournament with their tournament rosters, resolved by slug. Everybody gets the approved and the disqualified teams - filter on `status` for the active field. The hosts and the staff of the tournament also get the applications that are pending or were denied, and the teams that withdrew or were removed. Your own application is always at GET /tournaments/{identifier}/me. A tournament you may not view answers 404. Requires tournaments.tournament_public:read.
        param request_configuration: Configuration for the request such as headers, query parameters, and middleware options.
        Returns: Optional[TournamentParticipantsResponse]
        """
        request_info = self.to_get_request_information(
            request_configuration
        )
        from ....models.error import Error

        error_mapping: dict[str, type[ParsableFactory]] = {
            "401": Error,
            "403": Error,
            "404": Error,
            "429": Error,
            "500": Error,
        }
        if not self.request_adapter:
            raise Exception("Http core is null") 
        from ....models.tournament_participants_response import TournamentParticipantsResponse

        return await self.request_adapter.send_async(request_info, TournamentParticipantsResponse, error_mapping)
    
    def to_get_request_information(self,request_configuration: Optional[RequestConfiguration[QueryParameters]] = None) -> RequestInformation:
        """
        Returns the teams in the tournament with their tournament rosters, resolved by slug. Everybody gets the approved and the disqualified teams - filter on `status` for the active field. The hosts and the staff of the tournament also get the applications that are pending or were denied, and the teams that withdrew or were removed. Your own application is always at GET /tournaments/{identifier}/me. A tournament you may not view answers 404. Requires tournaments.tournament_public:read.
        param request_configuration: Configuration for the request such as headers, query parameters, and middleware options.
        Returns: RequestInformation
        """
        request_info = RequestInformation(Method.GET, self.url_template, self.path_parameters)
        request_info.configure(request_configuration)
        request_info.headers.try_add("Accept", "application/json")
        return request_info
    
    def with_url(self,raw_url: str) -> ParticipantsRequestBuilder:
        """
        Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
        param raw_url: The raw URL to use for the request builder.
        Returns: ParticipantsRequestBuilder
        """
        if raw_url is None:
            raise TypeError("raw_url cannot be null.")
        return ParticipantsRequestBuilder(self.request_adapter, raw_url)
    
    @dataclass
    class ParticipantsRequestBuilderGetRequestConfiguration(RequestConfiguration[QueryParameters]):
        """
        Configuration for the request such as headers, query parameters, and middleware options.
        """
        warn("This class is deprecated. Please use the generic RequestConfiguration class generated by the generator.", DeprecationWarning)
    

