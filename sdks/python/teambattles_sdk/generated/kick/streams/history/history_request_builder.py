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
    from ....models.kick_stream_history import KickStreamHistory

class HistoryRequestBuilder(BaseRequestBuilder):
    """
    Builds and executes requests for operations under /kick/streams/history
    """
    def __init__(self,request_adapter: RequestAdapter, path_parameters: Union[str, dict[str, Any]]) -> None:
        """
        Instantiates a new HistoryRequestBuilder and sets the default values.
        param path_parameters: The raw url or the url-template parameters for the request.
        param request_adapter: The request adapter to use to execute the requests.
        Returns: None
        """
        super().__init__(request_adapter, "{+baseurl}/kick/streams/history{?id*,slug*}", path_parameters)
    
    async def get(self,request_configuration: Optional[RequestConfiguration[HistoryRequestBuilderGetQueryParameters]] = None) -> Optional[KickStreamHistory]:
        """
        Returns the streams the Battles Replay Indexer recorded for a Kick channel, with the playlist URL of every recording it found. Provide exactly one of the slug or id query parameters. Public: no API key. A channel that is not indexed yet is added by the lookup and answers with an empty list and the warning_index_just_added warning. Unlike Twitch answers, a recording is located by recording_url (host and path_timestamp are null), title is a string that can be empty rather than null, and the warning_index_outage and warning_history_starts_at_index_start warnings never appear. Answers carry codes and values, never sentences. Successful answers are cached for five minutes.
        param request_configuration: Configuration for the request such as headers, query parameters, and middleware options.
        Returns: Optional[KickStreamHistory]
        """
        request_info = self.to_get_request_information(
            request_configuration
        )
        from ....models.error import Error

        error_mapping: dict[str, type[ParsableFactory]] = {
            "400": Error,
            "404": Error,
            "429": Error,
            "503": Error,
        }
        if not self.request_adapter:
            raise Exception("Http core is null") 
        from ....models.kick_stream_history import KickStreamHistory

        return await self.request_adapter.send_async(request_info, KickStreamHistory, error_mapping)
    
    def to_get_request_information(self,request_configuration: Optional[RequestConfiguration[HistoryRequestBuilderGetQueryParameters]] = None) -> RequestInformation:
        """
        Returns the streams the Battles Replay Indexer recorded for a Kick channel, with the playlist URL of every recording it found. Provide exactly one of the slug or id query parameters. Public: no API key. A channel that is not indexed yet is added by the lookup and answers with an empty list and the warning_index_just_added warning. Unlike Twitch answers, a recording is located by recording_url (host and path_timestamp are null), title is a string that can be empty rather than null, and the warning_index_outage and warning_history_starts_at_index_start warnings never appear. Answers carry codes and values, never sentences. Successful answers are cached for five minutes.
        param request_configuration: Configuration for the request such as headers, query parameters, and middleware options.
        Returns: RequestInformation
        """
        request_info = RequestInformation(Method.GET, self.url_template, self.path_parameters)
        request_info.configure(request_configuration)
        request_info.headers.try_add("Accept", "application/json")
        return request_info
    
    def with_url(self,raw_url: str) -> HistoryRequestBuilder:
        """
        Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
        param raw_url: The raw URL to use for the request builder.
        Returns: HistoryRequestBuilder
        """
        if raw_url is None:
            raise TypeError("raw_url cannot be null.")
        return HistoryRequestBuilder(self.request_adapter, raw_url)
    
    @dataclass
    class HistoryRequestBuilderGetQueryParameters():
        """
        Returns the streams the Battles Replay Indexer recorded for a Kick channel, with the playlist URL of every recording it found. Provide exactly one of the slug or id query parameters. Public: no API key. A channel that is not indexed yet is added by the lookup and answers with an empty list and the warning_index_just_added warning. Unlike Twitch answers, a recording is located by recording_url (host and path_timestamp are null), title is a string that can be empty rather than null, and the warning_index_outage and warning_history_starts_at_index_start warnings never appear. Answers carry codes and values, never sentences. Successful answers are cached for five minutes.
        """
        # Kick user id of the broadcaster. Provide exactly one of slug or id.
        id: Optional[str] = None

        # Channel slug, the name in the channel's kick.com URL; any case. Provide exactly one of slug or id.
        slug: Optional[str] = None

    
    @dataclass
    class HistoryRequestBuilderGetRequestConfiguration(RequestConfiguration[HistoryRequestBuilderGetQueryParameters]):
        """
        Configuration for the request such as headers, query parameters, and middleware options.
        """
        warn("This class is deprecated. Please use the generic RequestConfiguration class generated by the generator.", DeprecationWarning)
    

