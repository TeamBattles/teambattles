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
    from ......models.error import Error
    from ......models.tournament_remove_participant_body import TournamentRemoveParticipantBody
    from ......models.tournament_write_ack import TournamentWriteAck

class RemoveRequestBuilder(BaseRequestBuilder):
    """
    Builds and executes requests for operations under /tournaments/{identifier}/participants/{participantId}/remove
    """
    def __init__(self,request_adapter: RequestAdapter, path_parameters: Union[str, dict[str, Any]]) -> None:
        """
        Instantiates a new RemoveRequestBuilder and sets the default values.
        param path_parameters: The raw url or the url-template parameters for the request.
        param request_adapter: The request adapter to use to execute the requests.
        Returns: None
        """
        super().__init__(request_adapter, "{+baseurl}/tournaments/{identifier}/participants/{participantId}/remove", path_parameters)
    
    async def post(self,body: TournamentRemoveParticipantBody, request_configuration: Optional[RequestConfiguration[QueryParameters]] = None) -> Optional[TournamentWriteAck]:
        """
        Takes a team out of a tournament. Before the start, the participant becomes REMOVED, and the participant count goes down by one if the team was APPROVED. The team's captains are notified that it was removed, without the `reason`, which only the activity feed shows.Once the tournament has started, an APPROVED team has its places in the bracket, so removing it does exactly what POST /tournaments/{identifier}/participants/{participantId}/disqualify does: the participant becomes DISQUALIFIED, its remaining opponents advance by walkover, its linked matches are terminated, and its captain is notified. The participant count stays as it is, except in a SWISS, where it goes down by one and a waiting application can take the place while another round will follow. Re-read the bracket afterwards. A team that is disqualified already stays so.In both cases the team's outbound free-agent offers are expired and the free agents it had picked up are released back to the pool. Requires the tournaments registration capability and MANAGER authority on the tournament - a tournament MODERATOR qualifies.
        param body: Participant removal payload.
        param request_configuration: Configuration for the request such as headers, query parameters, and middleware options.
        Returns: Optional[TournamentWriteAck]
        """
        if body is None:
            raise TypeError("body cannot be null.")
        request_info = self.to_post_request_information(
            body, request_configuration
        )
        from ......models.error import Error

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
        from ......models.tournament_write_ack import TournamentWriteAck

        return await self.request_adapter.send_async(request_info, TournamentWriteAck, error_mapping)
    
    def to_post_request_information(self,body: TournamentRemoveParticipantBody, request_configuration: Optional[RequestConfiguration[QueryParameters]] = None) -> RequestInformation:
        """
        Takes a team out of a tournament. Before the start, the participant becomes REMOVED, and the participant count goes down by one if the team was APPROVED. The team's captains are notified that it was removed, without the `reason`, which only the activity feed shows.Once the tournament has started, an APPROVED team has its places in the bracket, so removing it does exactly what POST /tournaments/{identifier}/participants/{participantId}/disqualify does: the participant becomes DISQUALIFIED, its remaining opponents advance by walkover, its linked matches are terminated, and its captain is notified. The participant count stays as it is, except in a SWISS, where it goes down by one and a waiting application can take the place while another round will follow. Re-read the bracket afterwards. A team that is disqualified already stays so.In both cases the team's outbound free-agent offers are expired and the free agents it had picked up are released back to the pool. Requires the tournaments registration capability and MANAGER authority on the tournament - a tournament MODERATOR qualifies.
        param body: Participant removal payload.
        param request_configuration: Configuration for the request such as headers, query parameters, and middleware options.
        Returns: RequestInformation
        """
        if body is None:
            raise TypeError("body cannot be null.")
        request_info = RequestInformation(Method.POST, self.url_template, self.path_parameters)
        request_info.configure(request_configuration)
        request_info.headers.try_add("Accept", "application/json")
        request_info.set_content_from_parsable(self.request_adapter, "application/json", body)
        return request_info
    
    def with_url(self,raw_url: str) -> RemoveRequestBuilder:
        """
        Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
        param raw_url: The raw URL to use for the request builder.
        Returns: RemoveRequestBuilder
        """
        if raw_url is None:
            raise TypeError("raw_url cannot be null.")
        return RemoveRequestBuilder(self.request_adapter, raw_url)
    
    @dataclass
    class RemoveRequestBuilderPostRequestConfiguration(RequestConfiguration[QueryParameters]):
        """
        Configuration for the request such as headers, query parameters, and middleware options.
        """
        warn("This class is deprecated. Please use the generic RequestConfiguration class generated by the generator.", DeprecationWarning)
    

