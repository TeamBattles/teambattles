require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # Confirmation payload identifying the map score to confirm.
            class ConfirmScoreBody
                include MicrosoftKiotaAbstractions::AdditionalDataHolder, MicrosoftKiotaAbstractions::Parsable
                ## 
                # Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
                @additional_data
                ## 
                # Zero-based map index to confirm. Must be a non-negative integer.
                @map_index
                ## 
                # Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
                @reached_objectives
                ## 
                # Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
                @version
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
                ## Instantiates a new ConfirmScoreBody and sets the default values.
                ## @return a void
                ## 
                def initialize()
                    @additional_data = Hash.new
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a confirm_score_body
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return ConfirmScoreBody.new
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "mapIndex" => lambda {|n| @map_index = n.get_number_value() },
                        "reachedObjectives" => lambda {|n| @reached_objectives = n.get_object_value(lambda {|pn| TeamBattlesSdk::Generated::Models::ReachedObjectivesInput.create_from_discriminator_value(pn) }) },
                        "version" => lambda {|n| @version = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the mapIndex property value. Zero-based map index to confirm. Must be a non-negative integer.
                ## @return a integer
                ## 
                def map_index
                    return @map_index
                end
                ## 
                ## Sets the mapIndex property value. Zero-based map index to confirm. Must be a non-negative integer.
                ## @param value Value to set for the mapIndex property.
                ## @return a void
                ## 
                def map_index=(value)
                    @map_index = value
                end
                ## 
                ## Gets the reachedObjectives property value. Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
                ## @return a reached_objectives_input
                ## 
                def reached_objectives
                    return @reached_objectives
                end
                ## 
                ## Sets the reachedObjectives property value. Optional. The reported objectives your team agrees to, see reportedObjectives in GET /matches/{matchId}/scores. What you leave out is refused, and what was not reported is ignored. What both teams have already agreed on stays confirmed, whether you send it again or not. Without this field nothing new is confirmed.
                ## @param value Value to set for the reachedObjectives property.
                ## @return a void
                ## 
                def reached_objectives=(value)
                    @reached_objectives = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_number_value("mapIndex", @map_index)
                    writer.write_object_value("reachedObjectives", @reached_objectives)
                    writer.write_string_value("version", @version)
                    writer.write_additional_data(@additional_data)
                end
                ## 
                ## Gets the version property value. Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
                ## @return a string
                ## 
                def version
                    return @version
                end
                ## 
                ## Sets the version property value. Optional. The version of the score you have seen, from GET /matches/{matchId}/scores. If the other team has sent another one since, nothing is confirmed and you get 409 error_score_changed. Without this field the current score is confirmed, whatever it is.
                ## @param value Value to set for the version property.
                ## @return a void
                ## 
                def version=(value)
                    @version = value
                end
            end
        end
    end
end
