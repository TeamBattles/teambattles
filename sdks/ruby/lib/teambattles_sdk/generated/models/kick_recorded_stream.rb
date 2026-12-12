require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # One recorded Kick stream.
            class KickRecordedStream
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # Seconds from the start to the end, or to when it was last seen live.
                @duration_seconds
                ## 
                # Stream end (ISO 8601); null while it was still live at the last pass.
                @ended_at
                ## 
                # Category name, when Kick reported one.
                @game
                ## 
                # Channel slug when the stream ran.
                @login
                ## 
                # available: found on Kick's video CDN. unverified: not checked yet, or not found. removed: Kick deleted it (only sent when the index keeps removed recordings).
                @recording
                ## 
                # The recording's playlist URL. Present only while recording is available, even when the index holds a URL for an unverified or removed stream.
                @recording_url
                ## 
                # When the recording was found removed (ISO 8601), else null.
                @removed_at
                ## 
                # Stream start (ISO 8601).
                @started_at
                ## 
                # Kick livestream id (a UUID).
                @stream_id
                ## 
                # Stream title from Kick's live list; empty when Kick gave none, and on streams that ended before the index stored Kick titles (2026-12-12).
                @title
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a kick_recorded_stream
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return KickRecordedStream.new
                end
                ## 
                ## Gets the duration_seconds property value. Seconds from the start to the end, or to when it was last seen live.
                ## @return a integer
                ## 
                def duration_seconds
                    return @duration_seconds
                end
                ## 
                ## Sets the duration_seconds property value. Seconds from the start to the end, or to when it was last seen live.
                ## @param value Value to set for the duration_seconds property.
                ## @return a void
                ## 
                def duration_seconds=(value)
                    @duration_seconds = value
                end
                ## 
                ## Gets the ended_at property value. Stream end (ISO 8601); null while it was still live at the last pass.
                ## @return a string
                ## 
                def ended_at
                    return @ended_at
                end
                ## 
                ## Sets the ended_at property value. Stream end (ISO 8601); null while it was still live at the last pass.
                ## @param value Value to set for the ended_at property.
                ## @return a void
                ## 
                def ended_at=(value)
                    @ended_at = value
                end
                ## 
                ## Gets the game property value. Category name, when Kick reported one.
                ## @return a string
                ## 
                def game
                    return @game
                end
                ## 
                ## Sets the game property value. Category name, when Kick reported one.
                ## @param value Value to set for the game property.
                ## @return a void
                ## 
                def game=(value)
                    @game = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "duration_seconds" => lambda {|n| @duration_seconds = n.get_number_value() },
                        "ended_at" => lambda {|n| @ended_at = n.get_string_value() },
                        "game" => lambda {|n| @game = n.get_string_value() },
                        "login" => lambda {|n| @login = n.get_string_value() },
                        "recording" => lambda {|n| @recording = n.get_enum_value(TeamBattlesSdk::Generated::Models::KickRecordedStreamRecording) },
                        "recording_url" => lambda {|n| @recording_url = n.get_string_value() },
                        "removed_at" => lambda {|n| @removed_at = n.get_string_value() },
                        "started_at" => lambda {|n| @started_at = n.get_string_value() },
                        "stream_id" => lambda {|n| @stream_id = n.get_string_value() },
                        "title" => lambda {|n| @title = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the login property value. Channel slug when the stream ran.
                ## @return a string
                ## 
                def login
                    return @login
                end
                ## 
                ## Sets the login property value. Channel slug when the stream ran.
                ## @param value Value to set for the login property.
                ## @return a void
                ## 
                def login=(value)
                    @login = value
                end
                ## 
                ## Gets the recording property value. available: found on Kick's video CDN. unverified: not checked yet, or not found. removed: Kick deleted it (only sent when the index keeps removed recordings).
                ## @return a kick_recorded_stream_recording
                ## 
                def recording
                    return @recording
                end
                ## 
                ## Sets the recording property value. available: found on Kick's video CDN. unverified: not checked yet, or not found. removed: Kick deleted it (only sent when the index keeps removed recordings).
                ## @param value Value to set for the recording property.
                ## @return a void
                ## 
                def recording=(value)
                    @recording = value
                end
                ## 
                ## Gets the recording_url property value. The recording's playlist URL. Present only while recording is available, even when the index holds a URL for an unverified or removed stream.
                ## @return a string
                ## 
                def recording_url
                    return @recording_url
                end
                ## 
                ## Sets the recording_url property value. The recording's playlist URL. Present only while recording is available, even when the index holds a URL for an unverified or removed stream.
                ## @param value Value to set for the recording_url property.
                ## @return a void
                ## 
                def recording_url=(value)
                    @recording_url = value
                end
                ## 
                ## Gets the removed_at property value. When the recording was found removed (ISO 8601), else null.
                ## @return a string
                ## 
                def removed_at
                    return @removed_at
                end
                ## 
                ## Sets the removed_at property value. When the recording was found removed (ISO 8601), else null.
                ## @param value Value to set for the removed_at property.
                ## @return a void
                ## 
                def removed_at=(value)
                    @removed_at = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_number_value("duration_seconds", @duration_seconds)
                    writer.write_string_value("ended_at", @ended_at)
                    writer.write_string_value("game", @game)
                    writer.write_string_value("login", @login)
                    writer.write_enum_value("recording", @recording)
                    writer.write_string_value("recording_url", @recording_url)
                    writer.write_string_value("removed_at", @removed_at)
                    writer.write_string_value("started_at", @started_at)
                    writer.write_string_value("stream_id", @stream_id)
                    writer.write_string_value("title", @title)
                end
                ## 
                ## Gets the started_at property value. Stream start (ISO 8601).
                ## @return a string
                ## 
                def started_at
                    return @started_at
                end
                ## 
                ## Sets the started_at property value. Stream start (ISO 8601).
                ## @param value Value to set for the started_at property.
                ## @return a void
                ## 
                def started_at=(value)
                    @started_at = value
                end
                ## 
                ## Gets the stream_id property value. Kick livestream id (a UUID).
                ## @return a string
                ## 
                def stream_id
                    return @stream_id
                end
                ## 
                ## Sets the stream_id property value. Kick livestream id (a UUID).
                ## @param value Value to set for the stream_id property.
                ## @return a void
                ## 
                def stream_id=(value)
                    @stream_id = value
                end
                ## 
                ## Gets the title property value. Stream title from Kick's live list; empty when Kick gave none, and on streams that ended before the index stored Kick titles (2026-12-12).
                ## @return a string
                ## 
                def title
                    return @title
                end
                ## 
                ## Sets the title property value. Stream title from Kick's live list; empty when Kick gave none, and on streams that ended before the index stored Kick titles (2026-12-12).
                ## @param value Value to set for the title property.
                ## @return a void
                ## 
                def title=(value)
                    @title = value
                end
            end
        end
    end
end
