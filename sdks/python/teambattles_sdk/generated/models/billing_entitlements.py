from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

@dataclass
class BillingEntitlements(Parsable):
    """
    Feature keys the owner is entitled to.
    """
    # API features the owner's developer plan unlocks (for example webhooks, writes).
    api_features: Optional[list[str]] = None
    # Account features the owner's consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity's tier and are not listed.
    features: Optional[list[str]] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> BillingEntitlements:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: BillingEntitlements
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return BillingEntitlements()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        fields: dict[str, Callable[[Any], None]] = {
            "apiFeatures": lambda n : setattr(self, 'api_features', n.get_collection_of_primitive_values(str)),
            "features": lambda n : setattr(self, 'features', n.get_collection_of_primitive_values(str)),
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
        writer.write_collection_of_primitive_values("apiFeatures", self.api_features)
        writer.write_collection_of_primitive_values("features", self.features)
    

