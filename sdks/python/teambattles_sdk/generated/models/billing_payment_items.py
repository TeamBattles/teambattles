from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

@dataclass
class BillingPayment_items(Parsable):
    # Line amount in the smallest unit of the currency, as a string.
    amount: Optional[str] = None
    # What was bought, for example "Premium" or "Premium (Annual)". Left out when the product is not in the catalog.
    name: Optional[str] = None
    # The quantity property
    quantity: Optional[int] = None
    # Key of a one-time item, or the payment provider's product id for a plan. Use name to tell plans apart.
    sku: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> BillingPayment_items:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: BillingPayment_items
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return BillingPayment_items()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        fields: dict[str, Callable[[Any], None]] = {
            "amount": lambda n : setattr(self, 'amount', n.get_str_value()),
            "name": lambda n : setattr(self, 'name', n.get_str_value()),
            "quantity": lambda n : setattr(self, 'quantity', n.get_int_value()),
            "sku": lambda n : setattr(self, 'sku', n.get_str_value()),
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
        writer.write_str_value("amount", self.amount)
        writer.write_str_value("name", self.name)
        writer.write_int_value("quantity", self.quantity)
        writer.write_str_value("sku", self.sku)
    

