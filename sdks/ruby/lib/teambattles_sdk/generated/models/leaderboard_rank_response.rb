require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # Leaderboard rank lookup response.
            class LeaderboardRankResponse
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # The gameSlug property
                @game_slug
                ## 
                # Resolved entity ID.
                @id
                ## 
                # The rank property
                @rank
                ## 
                # Supported leaderboard sort field.
                @sort_by
                ## 
                # The timestamp property
                @timestamp
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a leaderboard_rank_response
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return LeaderboardRankResponse.new
                end
                ## 
                ## Gets the gameSlug property value. The gameSlug property
                ## @return a string
                ## 
                def game_slug
                    return @game_slug
                end
                ## 
                ## Sets the gameSlug property value. The gameSlug property
                ## @param value Value to set for the gameSlug property.
                ## @return a void
                ## 
                def game_slug=(value)
                    @game_slug = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "gameSlug" => lambda {|n| @game_slug = n.get_string_value() },
                        "id" => lambda {|n| @id = n.get_string_value() },
                        "rank" => lambda {|n| @rank = n.get_number_value() },
                        "sortBy" => lambda {|n| @sort_by = n.get_enum_value(TeamBattlesSdk::Generated::Models::LeaderboardSortBy) },
                        "timestamp" => lambda {|n| @timestamp = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the id property value. Resolved entity ID.
                ## @return a string
                ## 
                def id
                    return @id
                end
                ## 
                ## Sets the id property value. Resolved entity ID.
                ## @param value Value to set for the id property.
                ## @return a void
                ## 
                def id=(value)
                    @id = value
                end
                ## 
                ## Gets the rank property value. The rank property
                ## @return a integer
                ## 
                def rank
                    return @rank
                end
                ## 
                ## Sets the rank property value. The rank property
                ## @param value Value to set for the rank property.
                ## @return a void
                ## 
                def rank=(value)
                    @rank = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_string_value("gameSlug", @game_slug)
                    writer.write_string_value("id", @id)
                    writer.write_number_value("rank", @rank)
                    writer.write_enum_value("sortBy", @sort_by)
                    writer.write_string_value("timestamp", @timestamp)
                end
                ## 
                ## Gets the sortBy property value. Supported leaderboard sort field.
                ## @return a leaderboard_sort_by
                ## 
                def sort_by
                    return @sort_by
                end
                ## 
                ## Sets the sortBy property value. Supported leaderboard sort field.
                ## @param value Value to set for the sortBy property.
                ## @return a void
                ## 
                def sort_by=(value)
                    @sort_by = value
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
