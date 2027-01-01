from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import AdditionalDataHolder, Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .roster_change_window import RosterChangeWindow

@dataclass
class LeagueGameRules(AdditionalDataHolder, Parsable):
    # Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    additional_data: dict[str, Any] = field(default_factory=dict)

    # The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
    roster_change_window_before: Optional[RosterChangeWindow] = None
    # When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
    roster_change_window_from: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> LeagueGameRules:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: LeagueGameRules
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return LeagueGameRules()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .roster_change_window import RosterChangeWindow

        from .roster_change_window import RosterChangeWindow

        fields: dict[str, Callable[[Any], None]] = {
            "rosterChangeWindowBefore": lambda n : setattr(self, 'roster_change_window_before', n.get_object_value(RosterChangeWindow)),
            "rosterChangeWindowFrom": lambda n : setattr(self, 'roster_change_window_from', n.get_str_value()),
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
        writer.write_object_value("rosterChangeWindowBefore", self.roster_change_window_before)
        writer.write_str_value("rosterChangeWindowFrom", self.roster_change_window_from)
        writer.write_additional_data_value(self.additional_data)
    

