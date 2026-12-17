from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .billing_entitlements import BillingEntitlements
    from .billing_subscription import BillingSubscription
    from .billing_summary_developer_plan import BillingSummary_developerPlan
    from .billing_summary_tier import BillingSummary_tier

@dataclass
class BillingSummary(Parsable):
    """
    The API key owner's billing state.
    """
    # The owner's API plan. api_free means no developer subscription.
    developer_plan: Optional[BillingSummary_developerPlan] = None
    # Feature keys the owner is entitled to.
    entitlements: Optional[BillingEntitlements] = None
    # Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
    subscriptions: Optional[list[BillingSubscription]] = None
    # The owner's effective consumer tier, including any active referral trial. default means no paid tier.
    tier: Optional[BillingSummary_tier] = None
    # ISO 8601 timestamp.
    timestamp: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> BillingSummary:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: BillingSummary
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return BillingSummary()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .billing_entitlements import BillingEntitlements
        from .billing_subscription import BillingSubscription
        from .billing_summary_developer_plan import BillingSummary_developerPlan
        from .billing_summary_tier import BillingSummary_tier

        from .billing_entitlements import BillingEntitlements
        from .billing_subscription import BillingSubscription
        from .billing_summary_developer_plan import BillingSummary_developerPlan
        from .billing_summary_tier import BillingSummary_tier

        fields: dict[str, Callable[[Any], None]] = {
            "developerPlan": lambda n : setattr(self, 'developer_plan', n.get_enum_value(BillingSummary_developerPlan)),
            "entitlements": lambda n : setattr(self, 'entitlements', n.get_object_value(BillingEntitlements)),
            "subscriptions": lambda n : setattr(self, 'subscriptions', n.get_collection_of_object_values(BillingSubscription)),
            "tier": lambda n : setattr(self, 'tier', n.get_enum_value(BillingSummary_tier)),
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
        writer.write_enum_value("developerPlan", self.developer_plan)
        writer.write_object_value("entitlements", self.entitlements)
        writer.write_collection_of_object_values("subscriptions", self.subscriptions)
        writer.write_enum_value("tier", self.tier)
        writer.write_str_value("timestamp", self.timestamp)
    

