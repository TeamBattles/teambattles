require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # Game-scoped playlist definition.
            class ApiGamePlaylist
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # The allowedGameModeIds property
                @allowed_game_mode_ids
                ## 
                # The descriptionKey property
                @description_key
                ## 
                # Playlist ID/slug, unique within its game.
                @id
                ## 
                # The image property
                @image
                ## 
                # The nameKey property
                @name_key
                ## 
                # ID to send when you create a team or create or update a tournament. Null if the game has no such playlist to send.
                @playlist_id
                ## 
                ## Gets the allowedGameModeIds property value. The allowedGameModeIds property
                ## @return a string
                ## 
                def allowed_game_mode_ids
                    return @allowed_game_mode_ids
                end
                ## 
                ## Sets the allowedGameModeIds property value. The allowedGameModeIds property
                ## @param value Value to set for the allowedGameModeIds property.
                ## @return a void
                ## 
                def allowed_game_mode_ids=(value)
                    @allowed_game_mode_ids = value
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a api_game_playlist
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return ApiGamePlaylist.new
                end
                ## 
                ## Gets the descriptionKey property value. The descriptionKey property
                ## @return a string
                ## 
                def description_key
                    return @description_key
                end
                ## 
                ## Sets the descriptionKey property value. The descriptionKey property
                ## @param value Value to set for the descriptionKey property.
                ## @return a void
                ## 
                def description_key=(value)
                    @description_key = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "allowedGameModeIds" => lambda {|n| @allowed_game_mode_ids = n.get_collection_of_primitive_values(String) },
                        "descriptionKey" => lambda {|n| @description_key = n.get_string_value() },
                        "id" => lambda {|n| @id = n.get_string_value() },
                        "image" => lambda {|n| @image = n.get_string_value() },
                        "nameKey" => lambda {|n| @name_key = n.get_string_value() },
                        "playlistId" => lambda {|n| @playlist_id = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the id property value. Playlist ID/slug, unique within its game.
                ## @return a string
                ## 
                def id
                    return @id
                end
                ## 
                ## Sets the id property value. Playlist ID/slug, unique within its game.
                ## @param value Value to set for the id property.
                ## @return a void
                ## 
                def id=(value)
                    @id = value
                end
                ## 
                ## Gets the image property value. The image property
                ## @return a string
                ## 
                def image
                    return @image
                end
                ## 
                ## Sets the image property value. The image property
                ## @param value Value to set for the image property.
                ## @return a void
                ## 
                def image=(value)
                    @image = value
                end
                ## 
                ## Gets the nameKey property value. The nameKey property
                ## @return a string
                ## 
                def name_key
                    return @name_key
                end
                ## 
                ## Sets the nameKey property value. The nameKey property
                ## @param value Value to set for the nameKey property.
                ## @return a void
                ## 
                def name_key=(value)
                    @name_key = value
                end
                ## 
                ## Gets the playlistId property value. ID to send when you create a team or create or update a tournament. Null if the game has no such playlist to send.
                ## @return a string
                ## 
                def playlist_id
                    return @playlist_id
                end
                ## 
                ## Sets the playlistId property value. ID to send when you create a team or create or update a tournament. Null if the game has no such playlist to send.
                ## @param value Value to set for the playlistId property.
                ## @return a void
                ## 
                def playlist_id=(value)
                    @playlist_id = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_collection_of_primitive_values("allowedGameModeIds", @allowed_game_mode_ids)
                    writer.write_string_value("descriptionKey", @description_key)
                    writer.write_string_value("id", @id)
                    writer.write_string_value("image", @image)
                    writer.write_string_value("nameKey", @name_key)
                    writer.write_string_value("playlistId", @playlist_id)
                end
            end
        end
    end
end
