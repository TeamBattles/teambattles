from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .league_season_season import LeagueSeason_season

@dataclass
class LeagueSeason(Parsable):
    """
    Single league season response.
    """
    # The requested league season. createdBy is null and createdAsStaff is true when TeamBattles staff created it as Platform Staff.
    season: Optional[LeagueSeason_season] = None
    # Response generation time (ISO 8601).
    timestamp: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> LeagueSeason:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: LeagueSeason
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return LeagueSeason()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .league_season_season import LeagueSeason_season

        from .league_season_season import LeagueSeason_season

        fields: dict[str, Callable[[Any], None]] = {
            "season": lambda n : setattr(self, 'season', n.get_object_value(LeagueSeason_season)),
            "timestamp": lambda n : setattr(self, 'timestamp', n.get_str_value()),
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
        writer.write_object_value("season", self.season)
        writer.write_str_value("timestamp", self.timestamp)
    

