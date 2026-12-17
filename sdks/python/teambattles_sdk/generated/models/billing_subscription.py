from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .billing_assigned_org import BillingAssignedOrg
    from .billing_subscription_category import BillingSubscription_category
    from .billing_subscription_status import BillingSubscription_status

@dataclass
class BillingSubscription(Parsable):
    """
    One of the API key owner's active subscriptions.
    """
    # Organization this subscription's tier is assigned to, if any.
    assigned_org: Optional[BillingAssignedOrg] = None
    # Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
    category: Optional[BillingSubscription_category] = None
    # End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
    current_period_end: Optional[str] = None
    # When the subscription ends (ISO 8601). Null while it renews automatically.
    ends_at: Optional[str] = None
    # Subscription ID at the payment provider.
    id: Optional[str] = None
    # Billing interval: month or year. Null when the plan has none (for example Enterprise).
    interval: Optional[str] = None
    # ISO 8601 timestamp.
    started_at: Optional[str] = None
    # active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
    status: Optional[BillingSubscription_status] = None
    # Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
    tier: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> BillingSubscription:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: BillingSubscription
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return BillingSubscription()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .billing_assigned_org import BillingAssignedOrg
        from .billing_subscription_category import BillingSubscription_category
        from .billing_subscription_status import BillingSubscription_status

        from .billing_assigned_org import BillingAssignedOrg
        from .billing_subscription_category import BillingSubscription_category
        from .billing_subscription_status import BillingSubscription_status

        fields: dict[str, Callable[[Any], None]] = {
            "assignedOrg": lambda n : setattr(self, 'assigned_org', n.get_object_value(BillingAssignedOrg)),
            "category": lambda n : setattr(self, 'category', n.get_enum_value(BillingSubscription_category)),
            "currentPeriodEnd": lambda n : setattr(self, 'current_period_end', n.get_str_value()),
            "endsAt": lambda n : setattr(self, 'ends_at', n.get_str_value()),
            "id": lambda n : setattr(self, 'id', n.get_str_value()),
            "interval": lambda n : setattr(self, 'interval', n.get_str_value()),
            "startedAt": lambda n : setattr(self, 'started_at', n.get_str_value()),
            "status": lambda n : setattr(self, 'status', n.get_enum_value(BillingSubscription_status)),
            "tier": lambda n : setattr(self, 'tier', n.get_str_value()),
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
        writer.write_object_value("assignedOrg", self.assigned_org)
        writer.write_enum_value("category", self.category)
        writer.write_str_value("currentPeriodEnd", self.current_period_end)
        writer.write_str_value("endsAt", self.ends_at)
        writer.write_str_value("id", self.id)
        writer.write_str_value("interval", self.interval)
        writer.write_str_value("startedAt", self.started_at)
        writer.write_enum_value("status", self.status)
        writer.write_str_value("tier", self.tier)
    

