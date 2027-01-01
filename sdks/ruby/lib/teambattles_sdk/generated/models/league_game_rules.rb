require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            class LeagueGameRules
                include MicrosoftKiotaAbstractions::AdditionalDataHolder, MicrosoftKiotaAbstractions::Parsable
                ## 
                # Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
                @additional_data
                ## 
                # The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
                @roster_change_window_before
                ## 
                # When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
                @roster_change_window_from
                ## 
                ## Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
                ## @return a i_dictionary
                ## 
                def additional_data
                    return @additional_data
                end
                ## 
                ## Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
                ## @param value Value to set for the AdditionalData property.
                ## @return a void
                ## 
                def additional_data=(value)
                    @additional_data = value
                end
                ## 
                ## Instantiates a new LeagueGameRules and sets the default values.
                ## @return a void
                ## 
                def initialize()
                    @additional_data = Hash.new
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a league_game_rules
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return LeagueGameRules.new
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "rosterChangeWindowBefore" => lambda {|n| @roster_change_window_before = n.get_object_value(lambda {|pn| TeamBattlesSdk::Generated::Models::RosterChangeWindow.create_from_discriminator_value(pn) }) },
                        "rosterChangeWindowFrom" => lambda {|n| @roster_change_window_from = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the rosterChangeWindowBefore property value. The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
                ## @return a roster_change_window
                ## 
                def roster_change_window_before
                    return @roster_change_window_before
                end
                ## 
                ## Sets the rosterChangeWindowBefore property value. The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
                ## @param value Value to set for the rosterChangeWindowBefore property.
                ## @return a void
                ## 
                def roster_change_window_before=(value)
                    @roster_change_window_before = value
                end
                ## 
                ## Gets the rosterChangeWindowFrom property value. When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
                ## @return a string
                ## 
                def roster_change_window_from
                    return @roster_change_window_from
                end
                ## 
                ## Sets the rosterChangeWindowFrom property value. When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
                ## @param value Value to set for the rosterChangeWindowFrom property.
                ## @return a void
                ## 
                def roster_change_window_from=(value)
                    @roster_change_window_from = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_object_value("rosterChangeWindowBefore", @roster_change_window_before)
                    writer.write_string_value("rosterChangeWindowFrom", @roster_change_window_from)
                    writer.write_additional_data(@additional_data)
                end
            end
        end
    end
end
