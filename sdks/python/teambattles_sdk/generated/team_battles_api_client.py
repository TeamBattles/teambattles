from __future__ import annotations
from collections.abc import Callable
from kiota_abstractions.api_client_builder import enable_backing_store_for_serialization_writer_factory, register_default_deserializer, register_default_serializer
from kiota_abstractions.base_request_builder import BaseRequestBuilder
from kiota_abstractions.get_path_parameters import get_path_parameters
from kiota_abstractions.request_adapter import RequestAdapter
from kiota_abstractions.serialization import ParseNodeFactoryRegistry, SerializationWriterFactoryRegistry
from kiota_serialization_form.form_parse_node_factory import FormParseNodeFactory
from kiota_serialization_form.form_serialization_writer_factory import FormSerializationWriterFactory
from kiota_serialization_json.json_parse_node_factory import JsonParseNodeFactory
from kiota_serialization_json.json_serialization_writer_factory import JsonSerializationWriterFactory
from kiota_serialization_multipart.multipart_serialization_writer_factory import MultipartSerializationWriterFactory
from kiota_serialization_text.text_parse_node_factory import TextParseNodeFactory
from kiota_serialization_text.text_serialization_writer_factory import TextSerializationWriterFactory
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .chat.chat_request_builder import ChatRequestBuilder
    from .game.game_request_builder import GameRequestBuilder
    from .games.games_request_builder import GamesRequestBuilder
    from .kick.kick_request_builder import KickRequestBuilder
    from .leaderboards.leaderboards_request_builder import LeaderboardsRequestBuilder
    from .leagues.leagues_request_builder import LeaguesRequestBuilder
    from .matches.matches_request_builder import MatchesRequestBuilder
    from .orgs.orgs_request_builder import OrgsRequestBuilder
    from .strategies.strategies_request_builder import StrategiesRequestBuilder
    from .streams.streams_request_builder import StreamsRequestBuilder
    from .teams.teams_request_builder import TeamsRequestBuilder
    from .tickets.tickets_request_builder import TicketsRequestBuilder
    from .tournaments.tournaments_request_builder import TournamentsRequestBuilder
    from .twitch.twitch_request_builder import TwitchRequestBuilder
    from .uploads.uploads_request_builder import UploadsRequestBuilder
    from .user.user_request_builder import UserRequestBuilder
    from .users.users_request_builder import UsersRequestBuilder
    from .webhooks.webhooks_request_builder import WebhooksRequestBuilder

class TeamBattlesApiClient(BaseRequestBuilder):
    """
    The main entry point of the SDK, exposes the configuration and the fluent API.
    """
    def __init__(self,request_adapter: RequestAdapter) -> None:
        """
        Instantiates a new TeamBattlesApiClient and sets the default values.
        param request_adapter: The request adapter to use to execute the requests.
        Returns: None
        """
        if request_adapter is None:
            raise TypeError("request_adapter cannot be null.")
        super().__init__(request_adapter, "{+baseurl}", None)
        register_default_serializer(JsonSerializationWriterFactory)
        register_default_serializer(TextSerializationWriterFactory)
        register_default_serializer(FormSerializationWriterFactory)
        register_default_serializer(MultipartSerializationWriterFactory)
        register_default_deserializer(JsonParseNodeFactory)
        register_default_deserializer(TextParseNodeFactory)
        register_default_deserializer(FormParseNodeFactory)
        if not self.request_adapter.base_url:
            self.request_adapter.base_url = "https://teambattles.gg/api/v1"
        self.path_parameters["base_url"] = self.request_adapter.base_url
    
    @property
    def chat(self) -> ChatRequestBuilder:
        """
        The chat property
        """
        from .chat.chat_request_builder import ChatRequestBuilder

        return ChatRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def game(self) -> GameRequestBuilder:
        """
        The game property
        """
        from .game.game_request_builder import GameRequestBuilder

        return GameRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def games(self) -> GamesRequestBuilder:
        """
        The games property
        """
        from .games.games_request_builder import GamesRequestBuilder

        return GamesRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def kick(self) -> KickRequestBuilder:
        """
        The kick property
        """
        from .kick.kick_request_builder import KickRequestBuilder

        return KickRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def leaderboards(self) -> LeaderboardsRequestBuilder:
        """
        The leaderboards property
        """
        from .leaderboards.leaderboards_request_builder import LeaderboardsRequestBuilder

        return LeaderboardsRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def leagues(self) -> LeaguesRequestBuilder:
        """
        The leagues property
        """
        from .leagues.leagues_request_builder import LeaguesRequestBuilder

        return LeaguesRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def matches(self) -> MatchesRequestBuilder:
        """
        The matches property
        """
        from .matches.matches_request_builder import MatchesRequestBuilder

        return MatchesRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def orgs(self) -> OrgsRequestBuilder:
        """
        The orgs property
        """
        from .orgs.orgs_request_builder import OrgsRequestBuilder

        return OrgsRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def strategies(self) -> StrategiesRequestBuilder:
        """
        The strategies property
        """
        from .strategies.strategies_request_builder import StrategiesRequestBuilder

        return StrategiesRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def streams(self) -> StreamsRequestBuilder:
        """
        The streams property
        """
        from .streams.streams_request_builder import StreamsRequestBuilder

        return StreamsRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def teams(self) -> TeamsRequestBuilder:
        """
        The teams property
        """
        from .teams.teams_request_builder import TeamsRequestBuilder

        return TeamsRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def tickets(self) -> TicketsRequestBuilder:
        """
        The tickets property
        """
        from .tickets.tickets_request_builder import TicketsRequestBuilder

        return TicketsRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def tournaments(self) -> TournamentsRequestBuilder:
        """
        The tournaments property
        """
        from .tournaments.tournaments_request_builder import TournamentsRequestBuilder

        return TournamentsRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def twitch(self) -> TwitchRequestBuilder:
        """
        The twitch property
        """
        from .twitch.twitch_request_builder import TwitchRequestBuilder

        return TwitchRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def uploads(self) -> UploadsRequestBuilder:
        """
        The uploads property
        """
        from .uploads.uploads_request_builder import UploadsRequestBuilder

        return UploadsRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def user(self) -> UserRequestBuilder:
        """
        The user property
        """
        from .user.user_request_builder import UserRequestBuilder

        return UserRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def users(self) -> UsersRequestBuilder:
        """
        The users property
        """
        from .users.users_request_builder import UsersRequestBuilder

        return UsersRequestBuilder(self.request_adapter, self.path_parameters)
    
    @property
    def webhooks(self) -> WebhooksRequestBuilder:
        """
        The webhooks property
        """
        from .webhooks.webhooks_request_builder import WebhooksRequestBuilder

        return WebhooksRequestBuilder(self.request_adapter, self.path_parameters)
    

