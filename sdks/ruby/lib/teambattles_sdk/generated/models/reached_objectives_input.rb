require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
            class ReachedObjectivesInput
                include MicrosoftKiotaAbstractions::AdditionalDataHolder, MicrosoftKiotaAbstractions::Parsable
                ## 
                # Objective IDs of this team. Each must be in the match's selectedObjectives.
                @accepted_team
                ## 
                # Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
                @additional_data
                ## 
                # Objective IDs of this team. Each must be in the match's selectedObjectives.
                @creator_team
                ## 
                ## Gets the acceptedTeam property value. Objective IDs of this team. Each must be in the match's selectedObjectives.
                ## @return a string
                ## 
                def accepted_team
                    return @accepted_team
                end
                ## 
                ## Sets the acceptedTeam property value. Objective IDs of this team. Each must be in the match's selectedObjectives.
                ## @param value Value to set for the acceptedTeam property.
                ## @return a void
                ## 
                def accepted_team=(value)
                    @accepted_team = value
                end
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
                ## Instantiates a new ReachedObjectivesInput and sets the default values.
                ## @return a void
                ## 
                def initialize()
                    @additional_data = Hash.new
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a reached_objectives_input
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return ReachedObjectivesInput.new
                end
                ## 
                ## Gets the creatorTeam property value. Objective IDs of this team. Each must be in the match's selectedObjectives.
                ## @return a string
                ## 
                def creator_team
                    return @creator_team
                end
                ## 
                ## Sets the creatorTeam property value. Objective IDs of this team. Each must be in the match's selectedObjectives.
                ## @param value Value to set for the creatorTeam property.
                ## @return a void
                ## 
                def creator_team=(value)
                    @creator_team = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "acceptedTeam" => lambda {|n| @accepted_team = n.get_collection_of_primitive_values(String) },
                        "creatorTeam" => lambda {|n| @creator_team = n.get_collection_of_primitive_values(String) },
                    }
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_collection_of_primitive_values("acceptedTeam", @accepted_team)
                    writer.write_collection_of_primitive_values("creatorTeam", @creator_team)
                    writer.write_additional_data(@additional_data)
                end
            end
        end
    end
end
