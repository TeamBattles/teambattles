require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            class RosterChangeWindow
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # The days property
                @days
                ## 
                # The time property
                @time
                ## 
                # The timezone property
                @timezone
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a roster_change_window
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return RosterChangeWindow.new
                end
                ## 
                ## Gets the days property value. The days property
                ## @return a string
                ## 
                def days
                    return @days
                end
                ## 
                ## Sets the days property value. The days property
                ## @param value Value to set for the days property.
                ## @return a void
                ## 
                def days=(value)
                    @days = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "days" => lambda {|n| @days = n.get_collection_of_primitive_values(String) },
                        "time" => lambda {|n| @time = n.get_object_value(lambda {|pn| TeamBattlesSdk::Generated::Models::RosterChangeWindow_time.create_from_discriminator_value(pn) }) },
                        "timezone" => lambda {|n| @timezone = n.get_string_value() },
                    }
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_collection_of_primitive_values("days", @days)
                    writer.write_object_value("time", @time)
                    writer.write_string_value("timezone", @timezone)
                end
                ## 
                ## Gets the time property value. The time property
                ## @return a roster_change_window_time
                ## 
                def time
                    return @time
                end
                ## 
                ## Sets the time property value. The time property
                ## @param value Value to set for the time property.
                ## @return a void
                ## 
                def time=(value)
                    @time = value
                end
                ## 
                ## Gets the timezone property value. The timezone property
                ## @return a string
                ## 
                def timezone
                    return @timezone
                end
                ## 
                ## Sets the timezone property value. The timezone property
                ## @param value Value to set for the timezone property.
                ## @return a void
                ## 
                def timezone=(value)
                    @timezone = value
                end
            end
        end
    end
end
