from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import AdditionalDataHolder, Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .reached_objectives_input import ReachedObjectivesInput

@dataclass
class ConfirmScoreBody(AdditionalDataHolder, Parsable):
    """
    Confirmation payload identifying the map score to confirm.
    """
    # Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    additional_data: dict[str, Any] = field(default_factory=dict)

    # Zero-based map index to confirm. Must be a non-negative integer.
    map_index: Optional[int] = None
    # Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
    reached_objectives: Optional[ReachedObjectivesInput] = None
    # Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
    version: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> ConfirmScoreBody:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: ConfirmScoreBody
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return ConfirmScoreBody()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .reached_objectives_input import ReachedObjectivesInput

        from .reached_objectives_input import ReachedObjectivesInput

        fields: dict[str, Callable[[Any], None]] = {
            "mapIndex": lambda n : setattr(self, 'map_index', n.get_int_value()),
            "reachedObjectives": lambda n : setattr(self, 'reached_objectives', n.get_object_value(ReachedObjectivesInput)),
            "version": lambda n : setattr(self, 'version', n.get_str_value()),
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
        writer.write_int_value("mapIndex", self.map_index)
        writer.write_object_value("reachedObjectives", self.reached_objectives)
        writer.write_str_value("version", self.version)
        writer.write_additional_data_value(self.additional_data)
    

