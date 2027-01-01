require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # The objectives that were reported with the last score of a match.
            class ReportedObjectives
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # Objective IDs of this team.
                @accepted_team
                ## 
                # Objective IDs of this team.
                @creator_team
                ## 
                # Whether the other team has agreed to it.
                @is_confirmed
                ## 
                # The team that sent the report, or null if a game server or the league did.
                @reported_by_team_id
                ## 
                ## Gets the acceptedTeam property value. Objective IDs of this team.
                ## @return a string
                ## 
                def accepted_team
                    return @accepted_team
                end
                ## 
                ## Sets the acceptedTeam property value. Objective IDs of this team.
                ## @param value Value to set for the acceptedTeam property.
                ## @return a void
                ## 
                def accepted_team=(value)
                    @accepted_team = value
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a reported_objectives
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return ReportedObjectives.new
                end
                ## 
                ## Gets the creatorTeam property value. Objective IDs of this team.
                ## @return a string
                ## 
                def creator_team
                    return @creator_team
                end
                ## 
                ## Sets the creatorTeam property value. Objective IDs of this team.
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
                        "isConfirmed" => lambda {|n| @is_confirmed = n.get_boolean_value() },
                        "reportedByTeamId" => lambda {|n| @reported_by_team_id = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the isConfirmed property value. Whether the other team has agreed to it.
                ## @return a boolean
                ## 
                def is_confirmed
                    return @is_confirmed
                end
                ## 
                ## Sets the isConfirmed property value. Whether the other team has agreed to it.
                ## @param value Value to set for the isConfirmed property.
                ## @return a void
                ## 
                def is_confirmed=(value)
                    @is_confirmed = value
                end
                ## 
                ## Gets the reportedByTeamId property value. The team that sent the report, or null if a game server or the league did.
                ## @return a string
                ## 
                def reported_by_team_id
                    return @reported_by_team_id
                end
                ## 
                ## Sets the reportedByTeamId property value. The team that sent the report, or null if a game server or the league did.
                ## @param value Value to set for the reportedByTeamId property.
                ## @return a void
                ## 
                def reported_by_team_id=(value)
                    @reported_by_team_id = value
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
                    writer.write_boolean_value("isConfirmed", @is_confirmed)
                    writer.write_string_value("reportedByTeamId", @reported_by_team_id)
                end
            end
        end
    end
end
