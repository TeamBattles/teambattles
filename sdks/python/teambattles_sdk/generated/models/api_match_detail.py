from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .api_match_team import ApiMatchTeam
    from .game import Game
    from .match_status import MatchStatus
    from .reached_objectives_output import ReachedObjectivesOutput

@dataclass
class ApiMatchDetail(Parsable):
    """
    One match, without its lobby code.
    """
    # The acceptedTeam property
    accepted_team: Optional[ApiMatchTeam] = None
    # The bestOf property
    best_of: Optional[int] = None
    # The challengedTeam property
    challenged_team: Optional[ApiMatchTeam] = None
    # The completedAt property
    completed_at: Optional[str] = None
    # The createdAt property
    created_at: Optional[str] = None
    # The creatorTeam property
    creator_team: Optional[ApiMatchTeam] = None
    # Game definition.
    game: Optional[Game] = None
    # The gameMode property
    game_mode: Optional[str] = None
    # The id property
    id: Optional[str] = None
    # The leagueId property
    league_id: Optional[str] = None
    # The leagueSeasonId property
    league_season_id: Optional[str] = None
    # The matchType property
    match_type: Optional[str] = None
    # The platform property
    platform: Optional[str] = None
    # The publishStatus property
    publish_status: Optional[str] = None
    # The match objectives each team reached, as confirmed when the match was completed. Both lists are empty before that and when nothing was confirmed.
    reached_objectives: Optional[ReachedObjectivesOutput] = None
    # The region property
    region: Optional[str] = None
    # The scheduledAt property
    scheduled_at: Optional[str] = None
    # The selectedMaps property
    selected_maps: Optional[list[str]] = None
    # The selectedObjectives property
    selected_objectives: Optional[list[str]] = None
    # The startedAt property
    started_at: Optional[str] = None
    # Lifecycle status of a match.
    status: Optional[MatchStatus] = None
    # The teamSize property
    team_size: Optional[int] = None
    # The winnerTeamId property
    winner_team_id: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> ApiMatchDetail:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: ApiMatchDetail
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return ApiMatchDetail()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .api_match_team import ApiMatchTeam
        from .game import Game
        from .match_status import MatchStatus
        from .reached_objectives_output import ReachedObjectivesOutput

        from .api_match_team import ApiMatchTeam
        from .game import Game
        from .match_status import MatchStatus
        from .reached_objectives_output import ReachedObjectivesOutput

        fields: dict[str, Callable[[Any], None]] = {
            "acceptedTeam": lambda n : setattr(self, 'accepted_team', n.get_object_value(ApiMatchTeam)),
            "bestOf": lambda n : setattr(self, 'best_of', n.get_int_value()),
            "challengedTeam": lambda n : setattr(self, 'challenged_team', n.get_object_value(ApiMatchTeam)),
            "completedAt": lambda n : setattr(self, 'completed_at', n.get_str_value()),
            "createdAt": lambda n : setattr(self, 'created_at', n.get_str_value()),
            "creatorTeam": lambda n : setattr(self, 'creator_team', n.get_object_value(ApiMatchTeam)),
            "game": lambda n : setattr(self, 'game', n.get_object_value(Game)),
            "gameMode": lambda n : setattr(self, 'game_mode', n.get_str_value()),
            "id": lambda n : setattr(self, 'id', n.get_str_value()),
            "leagueId": lambda n : setattr(self, 'league_id', n.get_str_value()),
            "leagueSeasonId": lambda n : setattr(self, 'league_season_id', n.get_str_value()),
            "matchType": lambda n : setattr(self, 'match_type', n.get_str_value()),
            "platform": lambda n : setattr(self, 'platform', n.get_str_value()),
            "publishStatus": lambda n : setattr(self, 'publish_status', n.get_str_value()),
            "reachedObjectives": lambda n : setattr(self, 'reached_objectives', n.get_object_value(ReachedObjectivesOutput)),
            "region": lambda n : setattr(self, 'region', n.get_str_value()),
            "scheduledAt": lambda n : setattr(self, 'scheduled_at', n.get_str_value()),
            "selectedMaps": lambda n : setattr(self, 'selected_maps', n.get_collection_of_primitive_values(str)),
            "selectedObjectives": lambda n : setattr(self, 'selected_objectives', n.get_collection_of_primitive_values(str)),
            "startedAt": lambda n : setattr(self, 'started_at', n.get_str_value()),
            "status": lambda n : setattr(self, 'status', n.get_enum_value(MatchStatus)),
            "teamSize": lambda n : setattr(self, 'team_size', n.get_int_value()),
            "winnerTeamId": lambda n : setattr(self, 'winner_team_id', n.get_str_value()),
        }
        return fields
    
    def serialize(self,writer: SerializationWriter) -> None:
        """
        Serializes information the current object
        param writer: Serialization writer to use to serialize this model
        Returns: None
        """
        if writer is None:
            raise TypeError("writer cannot be null.")
        writer.write_object_value("acceptedTeam", self.accepted_team)
        writer.write_int_value("bestOf", self.best_of)
        writer.write_object_value("challengedTeam", self.challenged_team)
        writer.write_str_value("completedAt", self.completed_at)
        writer.write_str_value("createdAt", self.created_at)
        writer.write_object_value("creatorTeam", self.creator_team)
        writer.write_object_value("game", self.game)
        writer.write_str_value("gameMode", self.game_mode)
        writer.write_str_value("id", self.id)
        writer.write_str_value("leagueId", self.league_id)
        writer.write_str_value("leagueSeasonId", self.league_season_id)
        writer.write_str_value("matchType", self.match_type)
        writer.write_str_value("platform", self.platform)
        writer.write_str_value("publishStatus", self.publish_status)
        writer.write_object_value("reachedObjectives", self.reached_objectives)
        writer.write_str_value("region", self.region)
        writer.write_str_value("scheduledAt", self.scheduled_at)
        writer.write_collection_of_primitive_values("selectedMaps", self.selected_maps)
        writer.write_collection_of_primitive_values("selectedObjectives", self.selected_objectives)
        writer.write_str_value("startedAt", self.started_at)
        writer.write_enum_value("status", self.status)
        writer.write_int_value("teamSize", self.team_size)
        writer.write_str_value("winnerTeamId", self.winner_team_id)
    

