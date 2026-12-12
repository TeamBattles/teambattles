from enum import Enum

class KickRecordedStream_recording(str, Enum):
    Available = "available",
    Unverified = "unverified",
    Removed = "removed",

