from __future__ import annotations
from collections.abc import Callable
from kiota_abstractions.base_request_builder import BaseRequestBuilder
from kiota_abstractions.get_path_parameters import get_path_parameters
from kiota_abstractions.request_adapter import RequestAdapter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .billing.billing_request_builder import BillingRequestBuilder
    from .connections.connections_request_builder import ConnectionsRequestBuilder
    from .game_ranks.game_ranks_request_builder import GameRanksRequestBuilder
    from .matches.matches_request_builder import MatchesRequestBuilder
    from .ongoing_matches.ongoing_matches_request_builder import OngoingMatchesRequestBuilder
    from .tournaments.tournaments_request_builder import TournamentsRequestBuilder

class UserRequestBuilder(BaseRequestBuilder):
    """
    Builds and executes requests for operations under /user
    """
    def __init__(self,request_adapter: RequestAdapter, path_parameters: Union[str, dict[str, Any]]) -> None:
        """
        Instantiates a new UserRequestBuilder and sets the default values.
        param path_parameters: The raw url or the url-template parameters for the request.
        param request_adapter: The request adapter to use to execute the requests.
        Returns: None
        """
        super().__init__(request_adapter, "{+baseurl}/user", path_parameters)
    
    @property
    def billing(self) -> BillingRequestBuilder:
        """
        The billing property
        """
        from .billing.billing_request_builder import BillingRequestBuilder

        return BillingRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def connections(self) -> ConnectionsRequestBuilder:
        """
        The connections property
        """
        from .connections.connections_request_builder import ConnectionsRequestBuilder

        return ConnectionsRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def game_ranks(self) -> GameRanksRequestBuilder:
        """
        The gameRanks property
        """
        from .game_ranks.game_ranks_request_builder import GameRanksRequestBuilder

        return GameRanksRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def matches(self) -> MatchesRequestBuilder:
        """
        The matches property
        """
        from .matches.matches_request_builder import MatchesRequestBuilder

        return MatchesRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def ongoing_matches(self) -> OngoingMatchesRequestBuilder:
        """
        The ongoingMatches property
        """
        from .ongoing_matches.ongoing_matches_request_builder import OngoingMatchesRequestBuilder

        return OngoingMatchesRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def tournaments(self) -> TournamentsRequestBuilder:
        """
        The tournaments property
        """
        from .tournaments.tournaments_request_builder import TournamentsRequestBuilder

        return TournamentsRequestBuilder(self.request_adapter, self.path_parameters)
    

