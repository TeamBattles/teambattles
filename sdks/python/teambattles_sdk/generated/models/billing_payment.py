from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .billing_payment_items import BillingPayment_items
    from .billing_payment_status import BillingPayment_status

@dataclass
class BillingPayment(Parsable):
    """
    One payment made by the API key owner.
    """
    # Total amount in the smallest unit of the currency, as a string: "1999" is 19.99 USD.
    amount: Optional[str] = None
    # ISO 8601 timestamp.
    created_at: Optional[str] = None
    # ISO 4217 currency code.
    currency: Optional[str] = None
    # Payment ID.
    id: Optional[str] = None
    # True when the owner bought this for another user. The recipient is not disclosed.
    is_gift: Optional[bool] = None
    # The items property
    items: Optional[list[BillingPayment_items]] = None
    # The paymentMethod property
    payment_method: Optional[str] = None
    # The status property
    status: Optional[BillingPayment_status] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> BillingPayment:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: BillingPayment
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return BillingPayment()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .billing_payment_items import BillingPayment_items
        from .billing_payment_status import BillingPayment_status

        from .billing_payment_items import BillingPayment_items
        from .billing_payment_status import BillingPayment_status

        fields: dict[str, Callable[[Any], None]] = {
            "amount": lambda n : setattr(self, 'amount', n.get_str_value()),
            "createdAt": lambda n : setattr(self, 'created_at', n.get_str_value()),
            "currency": lambda n : setattr(self, 'currency', n.get_str_value()),
            "id": lambda n : setattr(self, 'id', n.get_str_value()),
            "isGift": lambda n : setattr(self, 'is_gift', n.get_bool_value()),
            "items": lambda n : setattr(self, 'items', n.get_collection_of_object_values(BillingPayment_items)),
            "paymentMethod": lambda n : setattr(self, 'payment_method', n.get_str_value()),
            "status": lambda n : setattr(self, 'status', n.get_enum_value(BillingPayment_status)),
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
        writer.write_str_value("createdAt", self.created_at)
        writer.write_str_value("currency", self.currency)
        writer.write_str_value("id", self.id)
        writer.write_bool_value("isGift", self.is_gift)
        writer.write_collection_of_object_values("items", self.items)
        writer.write_str_value("paymentMethod", self.payment_method)
        writer.write_enum_value("status", self.status)
    

