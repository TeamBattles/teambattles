require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # One match's single map score within a multi-match batch submission.
            class GameMultiMatchScoreItem
                include MicrosoftKiotaAbstractions::AdditionalDataHolder, MicrosoftKiotaAbstractions::Parsable
                ## 
                # Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
                @additional_data
                ## 
                # Score for the creator team (integer, 0-1000).
                @creator_team_score
                ## 
                # Identifier of the map that was played.
                @map_id
                ## 
                # Zero-based index of the map within the series.
                @map_index
                ## 
                # ID of the match this map score belongs to.
                @match_id
                ## 
                # Score for the opponent (accepted) team (integer, 0-1000).
                @opponent_team_score
                ## 
                # Optional per-player stats keyed by user ID.
                @player_stats
                ## 
                # Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
                @reached_objectives
                ## 
                # Optional storage IDs for screenshots uploaded via POST /uploads/image-url. Preferred over screenshotUrls: each is validated (size, content-type, ownership) and resolved to a URL server-side. Send an ID within an hour after the upload.
                @screenshot_storage_ids
                ## 
                # Optional external screenshot URLs supporting the reported score. Each must be a public https URL. Prefer screenshotStorageIds (validated blobs) where possible.
                @screenshot_urls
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
                ## Instantiates a new GameMultiMatchScoreItem and sets the default values.
                ## @return a void
                ## 
                def initialize()
                    @additional_data = Hash.new
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a game_multi_match_score_item
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return GameMultiMatchScoreItem.new
                end
                ## 
                ## Gets the creatorTeamScore property value. Score for the creator team (integer, 0-1000).
                ## @return a integer
                ## 
                def creator_team_score
                    return @creator_team_score
                end
                ## 
                ## Sets the creatorTeamScore property value. Score for the creator team (integer, 0-1000).
                ## @param value Value to set for the creatorTeamScore property.
                ## @return a void
                ## 
                def creator_team_score=(value)
                    @creator_team_score = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "creatorTeamScore" => lambda {|n| @creator_team_score = n.get_number_value() },
                        "mapId" => lambda {|n| @map_id = n.get_string_value() },
                        "mapIndex" => lambda {|n| @map_index = n.get_number_value() },
                        "matchId" => lambda {|n| @match_id = n.get_string_value() },
                        "opponentTeamScore" => lambda {|n| @opponent_team_score = n.get_number_value() },
                        "playerStats" => lambda {|n| @player_stats = n.get_object_value(lambda {|pn| TeamBattlesSdk::Generated::Models::GameMultiMatchScoreItemPlayerStats.create_from_discriminator_value(pn) }) },
                        "reachedObjectives" => lambda {|n| @reached_objectives = n.get_object_value(lambda {|pn| TeamBattlesSdk::Generated::Models::ReachedObjectivesInput.create_from_discriminator_value(pn) }) },
                        "screenshotStorageIds" => lambda {|n| @screenshot_storage_ids = n.get_collection_of_primitive_values(String) },
                        "screenshotUrls" => lambda {|n| @screenshot_urls = n.get_collection_of_primitive_values(String) },
                    }
                end
                ## 
                ## Gets the mapId property value. Identifier of the map that was played.
                ## @return a string
                ## 
                def map_id
                    return @map_id
                end
                ## 
                ## Sets the mapId property value. Identifier of the map that was played.
                ## @param value Value to set for the mapId property.
                ## @return a void
                ## 
                def map_id=(value)
                    @map_id = value
                end
                ## 
                ## Gets the mapIndex property value. Zero-based index of the map within the series.
                ## @return a integer
                ## 
                def map_index
                    return @map_index
                end
                ## 
                ## Sets the mapIndex property value. Zero-based index of the map within the series.
                ## @param value Value to set for the mapIndex property.
                ## @return a void
                ## 
                def map_index=(value)
                    @map_index = value
                end
                ## 
                ## Gets the matchId property value. ID of the match this map score belongs to.
                ## @return a string
                ## 
                def match_id
                    return @match_id
                end
                ## 
                ## Sets the matchId property value. ID of the match this map score belongs to.
                ## @param value Value to set for the matchId property.
                ## @return a void
                ## 
                def match_id=(value)
                    @match_id = value
                end
                ## 
                ## Gets the opponentTeamScore property value. Score for the opponent (accepted) team (integer, 0-1000).
                ## @return a integer
                ## 
                def opponent_team_score
                    return @opponent_team_score
                end
                ## 
                ## Sets the opponentTeamScore property value. Score for the opponent (accepted) team (integer, 0-1000).
                ## @param value Value to set for the opponentTeamScore property.
                ## @return a void
                ## 
                def opponent_team_score=(value)
                    @opponent_team_score = value
                end
                ## 
                ## Gets the playerStats property value. Optional per-player stats keyed by user ID.
                ## @return a game_multi_match_score_item_player_stats
                ## 
                def player_stats
                    return @player_stats
                end
                ## 
                ## Sets the playerStats property value. Optional per-player stats keyed by user ID.
                ## @param value Value to set for the playerStats property.
                ## @return a void
                ## 
                def player_stats=(value)
                    @player_stats = value
                end
                ## 
                ## Gets the reachedObjectives property value. Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
                ## @return a reached_objectives_input
                ## 
                def reached_objectives
                    return @reached_objectives
                end
                ## 
                ## Sets the reachedObjectives property value. Optional. The match objectives each team reached. They count as confirmed, and only the score that decides the match takes them: send them with the last map.
                ## @param value Value to set for the reachedObjectives property.
                ## @return a void
                ## 
                def reached_objectives=(value)
                    @reached_objectives = value
                end
                ## 
                ## Gets the screenshotStorageIds property value. Optional storage IDs for screenshots uploaded via POST /uploads/image-url. Preferred over screenshotUrls: each is validated (size, content-type, ownership) and resolved to a URL server-side. Send an ID within an hour after the upload.
                ## @return a string
                ## 
                def screenshot_storage_ids
                    return @screenshot_storage_ids
                end
                ## 
                ## Sets the screenshotStorageIds property value. Optional storage IDs for screenshots uploaded via POST /uploads/image-url. Preferred over screenshotUrls: each is validated (size, content-type, ownership) and resolved to a URL server-side. Send an ID within an hour after the upload.
                ## @param value Value to set for the screenshotStorageIds property.
                ## @return a void
                ## 
                def screenshot_storage_ids=(value)
                    @screenshot_storage_ids = value
                end
                ## 
                ## Gets the screenshotUrls property value. Optional external screenshot URLs supporting the reported score. Each must be a public https URL. Prefer screenshotStorageIds (validated blobs) where possible.
                ## @return a string
                ## 
                def screenshot_urls
                    return @screenshot_urls
                end
                ## 
                ## Sets the screenshotUrls property value. Optional external screenshot URLs supporting the reported score. Each must be a public https URL. Prefer screenshotStorageIds (validated blobs) where possible.
                ## @param value Value to set for the screenshotUrls property.
                ## @return a void
                ## 
                def screenshot_urls=(value)
                    @screenshot_urls = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_number_value("creatorTeamScore", @creator_team_score)
                    writer.write_string_value("mapId", @map_id)
                    writer.write_number_value("mapIndex", @map_index)
                    writer.write_string_value("matchId", @match_id)
                    writer.write_number_value("opponentTeamScore", @opponent_team_score)
                    writer.write_object_value("playerStats", @player_stats)
                    writer.write_object_value("reachedObjectives", @reached_objectives)
                    writer.write_collection_of_primitive_values("screenshotStorageIds", @screenshot_storage_ids)
                    writer.write_collection_of_primitive_values("screenshotUrls", @screenshot_urls)
                    writer.write_additional_data(@additional_data)
                end
            end
        end
    end
end
