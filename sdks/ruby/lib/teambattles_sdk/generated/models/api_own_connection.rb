require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # API-safe connection for the API key owner, including private fields.
            class ApiOwnConnection
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # ISO 8601 timestamp.
                @connected_at
                ## 
                # Gaming platform (e.g. pc / console), when set.
                @gaming_platform
                ## 
                # Connection ID.
                @id
                ## 
                # The isPrimary property
                @is_primary
                ## 
                # True when the connection was typed in by hand. Use isVerified to tell whether the account is proven: an older connection that was typed in first and linked later can have both.
                @is_self_reported
                ## 
                # True when the user proved that this account is theirs: by signing in to it at the platform, or through the bot for Telegram. False for an account that was typed in by hand, even when the user signs in to TeamBattles with that platform, and for a YouTube connection without a channel handle.
                @is_verified
                ## 
                # Connected platform.
                @platform
                ## 
                # Connection region, when set.
                @region
                ## 
                # Whether the owner has chosen to show this connection on their profile.
                @show_on_profile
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
                ## @return a api_own_connection
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return ApiOwnConnection.new
                end
                ## 
                ## Gets the gamingPlatform property value. Gaming platform (e.g. pc / console), when set.
                ## @return a string
                ## 
                def gaming_platform
                    return @gaming_platform
                end
                ## 
                ## Sets the gamingPlatform property value. Gaming platform (e.g. pc / console), when set.
                ## @param value Value to set for the gamingPlatform property.
                ## @return a void
                ## 
                def gaming_platform=(value)
                    @gaming_platform = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "connectedAt" => lambda {|n| @connected_at = n.get_string_value() },
                        "gamingPlatform" => lambda {|n| @gaming_platform = n.get_string_value() },
                        "id" => lambda {|n| @id = n.get_string_value() },
                        "isPrimary" => lambda {|n| @is_primary = n.get_boolean_value() },
                        "isSelfReported" => lambda {|n| @is_self_reported = n.get_boolean_value() },
                        "isVerified" => lambda {|n| @is_verified = n.get_boolean_value() },
                        "platform" => lambda {|n| @platform = n.get_string_value() },
                        "region" => lambda {|n| @region = n.get_string_value() },
                        "showOnProfile" => lambda {|n| @show_on_profile = n.get_boolean_value() },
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
                ## Gets the isSelfReported property value. True when the connection was typed in by hand. Use isVerified to tell whether the account is proven: an older connection that was typed in first and linked later can have both.
                ## @return a boolean
                ## 
                def is_self_reported
                    return @is_self_reported
                end
                ## 
                ## Sets the isSelfReported property value. True when the connection was typed in by hand. Use isVerified to tell whether the account is proven: an older connection that was typed in first and linked later can have both.
                ## @param value Value to set for the isSelfReported property.
                ## @return a void
                ## 
                def is_self_reported=(value)
                    @is_self_reported = value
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
                ## Gets the region property value. Connection region, when set.
                ## @return a string
                ## 
                def region
                    return @region
                end
                ## 
                ## Sets the region property value. Connection region, when set.
                ## @param value Value to set for the region property.
                ## @return a void
                ## 
                def region=(value)
                    @region = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_string_value("connectedAt", @connected_at)
                    writer.write_string_value("gamingPlatform", @gaming_platform)
                    writer.write_string_value("id", @id)
                    writer.write_boolean_value("isPrimary", @is_primary)
                    writer.write_boolean_value("isSelfReported", @is_self_reported)
                    writer.write_boolean_value("isVerified", @is_verified)
                    writer.write_string_value("platform", @platform)
                    writer.write_string_value("region", @region)
                    writer.write_boolean_value("showOnProfile", @show_on_profile)
                    writer.write_string_value("url", @url)
                    writer.write_string_value("username", @username)
                end
                ## 
                ## Gets the showOnProfile property value. Whether the owner has chosen to show this connection on their profile.
                ## @return a boolean
                ## 
                def show_on_profile
                    return @show_on_profile
                end
                ## 
                ## Sets the showOnProfile property value. Whether the owner has chosen to show this connection on their profile.
                ## @param value Value to set for the showOnProfile property.
                ## @return a void
                ## 
                def show_on_profile=(value)
                    @show_on_profile = value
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
