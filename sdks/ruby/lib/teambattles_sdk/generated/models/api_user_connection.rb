require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # API-safe public account connection.
            class ApiUserConnection
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # ISO 8601 timestamp.
                @connected_at
                ## 
                # Connection ID.
                @id
                ## 
                # The isPrimary property
                @is_primary
                ## 
                # True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
                @is_verified
                ## 
                # Connected platform.
                @platform
                ## 
                # The url property
                @url
                ## 
                # The username property
                @username
                ## 
                ## Gets the connectedAt property value. ISO 8601 timestamp.
                ## @return a string
                ## 
                def connected_at
                    return @connected_at
                end
                ## 
                ## Sets the connectedAt property value. ISO 8601 timestamp.
                ## @param value Value to set for the connectedAt property.
                ## @return a void
                ## 
                def connected_at=(value)
                    @connected_at = value
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a api_user_connection
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return ApiUserConnection.new
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "connectedAt" => lambda {|n| @connected_at = n.get_string_value() },
                        "id" => lambda {|n| @id = n.get_string_value() },
                        "isPrimary" => lambda {|n| @is_primary = n.get_boolean_value() },
                        "isVerified" => lambda {|n| @is_verified = n.get_boolean_value() },
                        "platform" => lambda {|n| @platform = n.get_string_value() },
                        "url" => lambda {|n| @url = n.get_string_value() },
                        "username" => lambda {|n| @username = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the id property value. Connection ID.
                ## @return a string
                ## 
                def id
                    return @id
                end
                ## 
                ## Sets the id property value. Connection ID.
                ## @param value Value to set for the id property.
                ## @return a void
                ## 
                def id=(value)
                    @id = value
                end
                ## 
                ## Gets the isPrimary property value. The isPrimary property
                ## @return a boolean
                ## 
                def is_primary
                    return @is_primary
                end
                ## 
                ## Sets the isPrimary property value. The isPrimary property
                ## @param value Value to set for the isPrimary property.
                ## @return a void
                ## 
                def is_primary=(value)
                    @is_primary = value
                end
                ## 
                ## Gets the isVerified property value. True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
                ## @return a boolean
                ## 
                def is_verified
                    return @is_verified
                end
                ## 
                ## Sets the isVerified property value. True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
                ## @param value Value to set for the isVerified property.
                ## @return a void
                ## 
                def is_verified=(value)
                    @is_verified = value
                end
                ## 
                ## Gets the platform property value. Connected platform.
                ## @return a string
                ## 
                def platform
                    return @platform
                end
                ## 
                ## Sets the platform property value. Connected platform.
                ## @param value Value to set for the platform property.
                ## @return a void
                ## 
                def platform=(value)
                    @platform = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_string_value("connectedAt", @connected_at)
                    writer.write_string_value("id", @id)
                    writer.write_boolean_value("isPrimary", @is_primary)
                    writer.write_boolean_value("isVerified", @is_verified)
                    writer.write_string_value("platform", @platform)
                    writer.write_string_value("url", @url)
                    writer.write_string_value("username", @username)
                end
                ## 
                ## Gets the url property value. The url property
                ## @return a string
                ## 
                def url
                    return @url
                end
                ## 
                ## Sets the url property value. The url property
                ## @param value Value to set for the url property.
                ## @return a void
                ## 
                def url=(value)
                    @url = value
                end
                ## 
                ## Gets the username property value. The username property
                ## @return a string
                ## 
                def username
                    return @username
                end
                ## 
                ## Sets the username property value. The username property
                ## @param value Value to set for the username property.
                ## @return a void
                ## 
                def username=(value)
                    @username = value
                end
            end
        end
    end
end
