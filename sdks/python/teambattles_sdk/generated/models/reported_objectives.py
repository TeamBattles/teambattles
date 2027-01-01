from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

@dataclass
class ReportedObjectives(Parsable):
    """
    The objectives that were reported with the last score of a match.
    """
    # Objective IDs of this team.
    accepted_team: Optional[list[str]] = None
    # Objective IDs of this team.
    creator_team: Optional[list[str]] = None
    # Whether the other team has agreed to it.
    is_confirmed: Optional[bool] = None
    # The team that sent the report, or null if a game server or the league did.
    reported_by_team_id: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> ReportedObjectives:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: ReportedObjectives
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return ReportedObjectives()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        fields: dict[str, Callable[[Any], None]] = {
            "acceptedTeam": lambda n : setattr(self, 'accepted_team', n.get_collection_of_primitive_values(str)),
            "creatorTeam": lambda n : setattr(self, 'creator_team', n.get_collection_of_primitive_values(str)),
            "isConfirmed": lambda n : setattr(self, 'is_confirmed', n.get_bool_value()),
            "reportedByTeamId": lambda n : setattr(self, 'reported_by_team_id', n.get_str_value()),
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
        writer.write_collection_of_primitive_values("acceptedTeam", self.accepted_team)
        writer.write_collection_of_primitive_values("creatorTeam", self.creator_team)
        writer.write_bool_value("isConfirmed", self.is_confirmed)
        writer.write_str_value("reportedByTeamId", self.reported_by_team_id)
    

