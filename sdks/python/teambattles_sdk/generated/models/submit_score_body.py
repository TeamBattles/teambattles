from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import AdditionalDataHolder, Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .reached_objectives_input import ReachedObjectivesInput

@dataclass
class SubmitScoreBody(AdditionalDataHolder, Parsable):
    """
    Map score submission payload for a single map.
    """
    # Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    additional_data: dict[str, Any] = field(default_factory=dict)

    # Creator team score (integer, 0-1000).
    creator_team_score: Optional[int] = None
    # Map identifier string (e.g. dust2).
    map_id: Optional[str] = None
    # Zero-based map index. Must be a non-negative integer.
    map_index: Optional[int] = None
    # Accepted/opponent team score (integer, 0-1000).
    opponent_team_score: Optional[int] = None
    # Optional. The match objectives each team reached. Counts only with the score that can decide the match, and replaces an earlier report. The other team has to confirm it with the score. What both teams have already agreed on stays confirmed, whether you send it again or not, and objectives of the other team's report that you send back count as agreed. Without this field an earlier report stays. But if this score replaces the last one of the other team that still waited for you, an unconfirmed report of that team is dropped, except for what both teams have already agreed on.
    reached_objectives: Optional[ReachedObjectivesInput] = None
    # Optional storage IDs from POST /api/v1/uploads/image-url (validated for size, content-type and ownership, max 10; preferred over screenshotUrls). Send an ID within an hour after the upload.
    screenshot_storage_ids: Optional[list[str]] = None
    # Optional external screenshot URLs (validated as public https server-side, max 10). Prefer screenshotStorageIds for validated blobs.
    screenshot_urls: Optional[list[str]] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> SubmitScoreBody:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: SubmitScoreBody
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return SubmitScoreBody()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .reached_objectives_input import ReachedObjectivesInput

        from .reached_objectives_input import ReachedObjectivesInput

        fields: dict[str, Callable[[Any], None]] = {
            "creatorTeamScore": lambda n : setattr(self, 'creator_team_score', n.get_int_value()),
            "mapId": lambda n : setattr(self, 'map_id', n.get_str_value()),
            "mapIndex": lambda n : setattr(self, 'map_index', n.get_int_value()),
            "opponentTeamScore": lambda n : setattr(self, 'opponent_team_score', n.get_int_value()),
            "reachedObjectives": lambda n : setattr(self, 'reached_objectives', n.get_object_value(ReachedObjectivesInput)),
            "screenshotStorageIds": lambda n : setattr(self, 'screenshot_storage_ids', n.get_collection_of_primitive_values(str)),
            "screenshotUrls": lambda n : setattr(self, 'screenshot_urls', n.get_collection_of_primitive_values(str)),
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
        writer.write_int_value("creatorTeamScore", self.creator_team_score)
        writer.write_str_value("mapId", self.map_id)
        writer.write_int_value("mapIndex", self.map_index)
        writer.write_int_value("opponentTeamScore", self.opponent_team_score)
        writer.write_object_value("reachedObjectives", self.reached_objectives)
        writer.write_collection_of_primitive_values("screenshotStorageIds", self.screenshot_storage_ids)
        writer.write_collection_of_primitive_values("screenshotUrls", self.screenshot_urls)
        writer.write_additional_data_value(self.additional_data)
    

