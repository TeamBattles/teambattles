from enum import Enum

class BillingPayment_status(str, Enum):
    Pending = "pending",
    Completed = "completed",
    Refunded = "refunded",

