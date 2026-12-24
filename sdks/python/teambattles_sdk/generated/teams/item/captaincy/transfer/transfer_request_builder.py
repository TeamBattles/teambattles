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
    from .....models.transfer_team_captaincy_body import TransferTeamCaptaincyBody
    from .....models.transfer_team_captaincy_response import TransferTeamCaptaincyResponse

class TransferRequestBuilder(BaseRequestBuilder):
    """
    Builds and executes requests for operations under /teams/{identifier}/captaincy/transfer
    """
    def __init__(self,request_adapter: RequestAdapter, path_parameters: Union[str, dict[str, Any]]) -> None:
        """
        Instantiates a new TransferRequestBuilder and sets the default values.
        param path_parameters: The raw url or the url-template parameters for the request.
        param request_adapter: The request adapter to use to execute the requests.
        Returns: None
        """
        super().__init__(request_adapter, "{+baseurl}/teams/{identifier}/captaincy/transfer", path_parameters)
    
    async def post(self,body: TransferTeamCaptaincyBody, request_configuration: Optional[RequestConfiguration[QueryParameters]] = None) -> Optional[TransferTeamCaptaincyResponse]:
        """
        Transfers team captaincy from the caller (key owner) to another active member, who becomes the new captain. The caller must currently be the team captain and is demoted to co-captain. While the team has no captain, because they were banned or removed from the organization, the owner of the team's organization can name one instead. Requires teams.roster:read-write.
        param body: Transfer team captaincy to another member.
        param request_configuration: Configuration for the request such as headers, query parameters, and middleware options.
        Returns: Optional[TransferTeamCaptaincyResponse]
        """
        if body is None:
            raise TypeError("body cannot be null.")
        request_info = self.to_post_request_information(
            body, request_configuration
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
        from .....models.transfer_team_captaincy_response import TransferTeamCaptaincyResponse

        return await self.request_adapter.send_async(request_info, TransferTeamCaptaincyResponse, error_mapping)
    
    def to_post_request_information(self,body: TransferTeamCaptaincyBody, request_configuration: Optional[RequestConfiguration[QueryParameters]] = None) -> RequestInformation:
        """
        Transfers team captaincy from the caller (key owner) to another active member, who becomes the new captain. The caller must currently be the team captain and is demoted to co-captain. While the team has no captain, because they were banned or removed from the organization, the owner of the team's organization can name one instead. Requires teams.roster:read-write.
        param body: Transfer team captaincy to another member.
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
    
    def with_url(self,raw_url: str) -> TransferRequestBuilder:
        """
        Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
        param raw_url: The raw URL to use for the request builder.
        Returns: TransferRequestBuilder
        """
        if raw_url is None:
            raise TypeError("raw_url cannot be null.")
        return TransferRequestBuilder(self.request_adapter, raw_url)
    
    @dataclass
    class TransferRequestBuilderPostRequestConfiguration(RequestConfiguration[QueryParameters]):
        """
        Configuration for the request such as headers, query parameters, and middleware options.
        """
        warn("This class is deprecated. Please use the generic RequestConfiguration class generated by the generator.", DeprecationWarning)
    

