require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            class ApplyRuleTemplateResponse
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
                @roster_change_window_from
                ## 
                # The rulesId property
                @rules_id
                ## 
                # The success property
                @success
                ## 
                # The timestamp property
                @timestamp
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a apply_rule_template_response
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return ApplyRuleTemplateResponse.new
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "rosterChangeWindowFrom" => lambda {|n| @roster_change_window_from = n.get_string_value() },
                        "rulesId" => lambda {|n| @rules_id = n.get_string_value() },
                        "success" => lambda {|n| @success = n.get_boolean_value() },
                        "timestamp" => lambda {|n| @timestamp = n.get_string_value() },
                    }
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
                ## Gets the rulesId property value. The rulesId property
                ## @return a string
                ## 
                def rules_id
                    return @rules_id
                end
                ## 
                ## Sets the rulesId property value. The rulesId property
                ## @param value Value to set for the rulesId property.
                ## @return a void
                ## 
                def rules_id=(value)
                    @rules_id = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_string_value("rosterChangeWindowFrom", @roster_change_window_from)
                    writer.write_string_value("rulesId", @rules_id)
                    writer.write_boolean_value("success", @success)
                    writer.write_string_value("timestamp", @timestamp)
                end
                ## 
                ## Gets the success property value. The success property
                ## @return a boolean
                ## 
                def success
                    return @success
                end
                ## 
                ## Sets the success property value. The success property
                ## @param value Value to set for the success property.
                ## @return a void
                ## 
                def success=(value)
                    @success = value
                end
                ## 
                ## Gets the timestamp property value. The timestamp property
                ## @return a string
                ## 
                def timestamp
                    return @timestamp
                end
                ## 
                ## Sets the timestamp property value. The timestamp property
                ## @param value Value to set for the timestamp property.
                ## @return a void
                ## 
                def timestamp=(value)
                    @timestamp = value
                end
            end
        end
    end
end
