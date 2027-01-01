from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

@dataclass
class ApiOwnConnection(Parsable):
    """
    API-safe connection for the API key owner, including private fields.
    """
    # ISO 8601 timestamp.
    connected_at: Optional[str] = None
    # Gaming platform (e.g. pc / console), when set.
    gaming_platform: Optional[str] = None
    # Connection ID.
    id: Optional[str] = None
    # The isPrimary property
    is_primary: Optional[bool] = None
    # True when the connection was typed in by hand. Use isVerified to tell whether the account is proven: an older connection that was typed in first and linked later can have both.
    is_self_reported: Optional[bool] = None
    # True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
    is_verified: Optional[bool] = None
    # Connected platform.
    platform: Optional[str] = None
    # Connection region, when set.
    region: Optional[str] = None
    # Whether the owner has chosen to show this connection on their profile.
    show_on_profile: Optional[bool] = None
    # The url property
    url: Optional[str] = None
    # The username property
    username: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> ApiOwnConnection:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: ApiOwnConnection
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return ApiOwnConnection()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        fields: dict[str, Callable[[Any], None]] = {
            "connectedAt": lambda n : setattr(self, 'connected_at', n.get_str_value()),
            "gamingPlatform": lambda n : setattr(self, 'gaming_platform', n.get_str_value()),
            "id": lambda n : setattr(self, 'id', n.get_str_value()),
            "isPrimary": lambda n : setattr(self, 'is_primary', n.get_bool_value()),
            "isSelfReported": lambda n : setattr(self, 'is_self_reported', n.get_bool_value()),
            "isVerified": lambda n : setattr(self, 'is_verified', n.get_bool_value()),
            "platform": lambda n : setattr(self, 'platform', n.get_str_value()),
            "region": lambda n : setattr(self, 'region', n.get_str_value()),
            "showOnProfile": lambda n : setattr(self, 'show_on_profile', n.get_bool_value()),
            "url": lambda n : setattr(self, 'url', n.get_str_value()),
            "username": lambda n : setattr(self, 'username', n.get_str_value()),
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
        writer.write_str_value("connectedAt", self.connected_at)
        writer.write_str_value("gamingPlatform", self.gaming_platform)
        writer.write_str_value("id", self.id)
        writer.write_bool_value("isPrimary", self.is_primary)
        writer.write_bool_value("isSelfReported", self.is_self_reported)
        writer.write_bool_value("isVerified", self.is_verified)
        writer.write_str_value("platform", self.platform)
        writer.write_str_value("region", self.region)
        writer.write_bool_value("showOnProfile", self.show_on_profile)
        writer.write_str_value("url", self.url)
        writer.write_str_value("username", self.username)
    

