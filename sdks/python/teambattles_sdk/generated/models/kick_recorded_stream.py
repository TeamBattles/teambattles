from __future__ import annotations
from collections.abc import Callable
from dataclasses import dataclass, field
from kiota_abstractions.serialization import Parsable, ParseNode, SerializationWriter
from typing import Any, Optional, TYPE_CHECKING, Union

if TYPE_CHECKING:
    from .kick_recorded_stream_recording import KickRecordedStream_recording

@dataclass
class KickRecordedStream(Parsable):
    """
    One recorded Kick stream.
    """
    # Seconds from the start to the end, or to when it was last seen live.
    duration_seconds: Optional[int] = None
    # Stream end (ISO 8601); null while it was still live at the last pass.
    ended_at: Optional[str] = None
    # Category name, when Kick reported one.
    game: Optional[str] = None
    # Channel slug when the stream ran.
    login: Optional[str] = None
    # available: found on Kick's video CDN. unverified: not checked yet, or not found. removed: Kick deleted it (only sent when the index keeps removed recordings).
    recording: Optional[KickRecordedStream_recording] = None
    # The recording's playlist URL. Present only while recording is available, even when the index holds a URL for an unverified or removed stream.
    recording_url: Optional[str] = None
    # When the recording was found removed (ISO 8601), else null.
    removed_at: Optional[str] = None
    # Stream start (ISO 8601).
    started_at: Optional[str] = None
    # Kick livestream id (a UUID).
    stream_id: Optional[str] = None
    # Stream title from Kick's live list; empty when Kick gave none, and on streams that ended before the index stored Kick titles (2026-12-12).
    title: Optional[str] = None
    
    @staticmethod
    def create_from_discriminator_value(parse_node: ParseNode) -> KickRecordedStream:
        """
        Creates a new instance of the appropriate class based on discriminator value
        param parse_node: The parse node to use to read the discriminator value and create the object
        Returns: KickRecordedStream
        """
        if parse_node is None:
            raise TypeError("parse_node cannot be null.")
        return KickRecordedStream()
    
    def get_field_deserializers(self,) -> dict[str, Callable[[ParseNode], None]]:
        """
        The deserialization information for the current model
        Returns: dict[str, Callable[[ParseNode], None]]
        """
        from .kick_recorded_stream_recording import KickRecordedStream_recording

        from .kick_recorded_stream_recording import KickRecordedStream_recording

        fields: dict[str, Callable[[Any], None]] = {
            "duration_seconds": lambda n : setattr(self, 'duration_seconds', n.get_int_value()),
            "ended_at": lambda n : setattr(self, 'ended_at', n.get_str_value()),
            "game": lambda n : setattr(self, 'game', n.get_str_value()),
            "login": lambda n : setattr(self, 'login', n.get_str_value()),
            "recording": lambda n : setattr(self, 'recording', n.get_enum_value(KickRecordedStream_recording)),
            "recording_url": lambda n : setattr(self, 'recording_url', n.get_str_value()),
            "removed_at": lambda n : setattr(self, 'removed_at', n.get_str_value()),
            "started_at": lambda n : setattr(self, 'started_at', n.get_str_value()),
            "stream_id": lambda n : setattr(self, 'stream_id', n.get_str_value()),
            "title": lambda n : setattr(self, 'title', n.get_str_value()),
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
        writer.write_int_value("duration_seconds", self.duration_seconds)
        writer.write_str_value("ended_at", self.ended_at)
        writer.write_str_value("game", self.game)
        writer.write_str_value("login", self.login)
        writer.write_enum_value("recording", self.recording)
        writer.write_str_value("recording_url", self.recording_url)
        writer.write_str_value("removed_at", self.removed_at)
        writer.write_str_value("started_at", self.started_at)
        writer.write_str_value("stream_id", self.stream_id)
        writer.write_str_value("title", self.title)
    

