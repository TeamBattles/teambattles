from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

@dataclass
class UpdateAttendanceResponse(Parsable):
    # True when the answer was saved and the captain told, but nobody was swapped because the match may have begun.
    line_up_stays: Optional[bool] = None
    # The message property
    message: Optional[str] = None
    # The reclaimedSpot property
    reclaimed_spot: Optional[bool] = None
    # The replacedBy property
    replaced_by: Optional[str] = None
    # The success property
    success: Optional[bool] = None
    # The timestamp property
    timestamp: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> UpdateAttendanceResponse:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: UpdateAttendanceResponse
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return UpdateAttendanceResponse()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        fields: dict[str, Callable[[Any], None]] = {
            "lineUpStays": lambda n : setattr(self, 'line_up_stays', n.get_bool_value()),
            "message": lambda n : setattr(self, 'message', n.get_str_value()),
            "reclaimedSpot": lambda n : setattr(self, 'reclaimed_spot', n.get_bool_value()),
            "replacedBy": lambda n : setattr(self, 'replaced_by', n.get_str_value()),
            "success": lambda n : setattr(self, 'success', n.get_bool_value()),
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
        writer.write_bool_value("lineUpStays", self.line_up_stays)
        writer.write_str_value("message", self.message)
        writer.write_bool_value("reclaimedSpot", self.reclaimed_spot)
        writer.write_str_value("replacedBy", self.replaced_by)
        writer.write_bool_value("success", self.success)
        writer.write_str_value("timestamp", self.timestamp)
    

