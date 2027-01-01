from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .org_invite_status import OrgInvite_status

@dataclass
class OrgInvite(Parsable):
    """
    A personal invite to an organization.
    """
    # Invite time (ISO 8601).
    created_at: Optional[str] = None
    # Invite ID.
    id: Optional[str] = None
    # PENDING: the player has not answered the new invite yet.
    status: Optional[OrgInvite_status] = None
    # User ID of the invited player.
    user_id: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> OrgInvite:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: OrgInvite
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return OrgInvite()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .org_invite_status import OrgInvite_status

        from .org_invite_status import OrgInvite_status

        fields: dict[str, Callable[[Any], None]] = {
            "createdAt": lambda n : setattr(self, 'created_at', n.get_str_value()),
            "id": lambda n : setattr(self, 'id', n.get_str_value()),
            "status": lambda n : setattr(self, 'status', n.get_enum_value(OrgInvite_status)),
            "userId": lambda n : setattr(self, 'user_id', n.get_str_value()),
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
        writer.write_str_value("createdAt", self.created_at)
        writer.write_str_value("id", self.id)
        writer.write_enum_value("status", self.status)
        writer.write_str_value("userId", self.user_id)
    

