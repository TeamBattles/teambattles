from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .roster_change_window_time import RosterChangeWindow_time

@dataclass
class RosterChangeWindow(Parsable):
    # The days property
    days: Optional[list[str]] = None
    # The time property
    time: Optional[RosterChangeWindow_time] = None
    # The timezone property
    timezone: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> RosterChangeWindow:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: RosterChangeWindow
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return RosterChangeWindow()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .roster_change_window_time import RosterChangeWindow_time

        from .roster_change_window_time import RosterChangeWindow_time

        fields: dict[str, Callable[[Any], None]] = {
            "days": lambda n : setattr(self, 'days', n.get_collection_of_primitive_values(str)),
            "time": lambda n : setattr(self, 'time', n.get_object_value(RosterChangeWindow_time)),
            "timezone": lambda n : setattr(self, 'timezone', n.get_str_value()),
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
        writer.write_collection_of_primitive_values("days", self.days)
        writer.write_object_value("time", self.time)
        writer.write_str_value("timezone", self.timezone)
    

