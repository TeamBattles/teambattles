require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            class KickStreamSignalsBodyChannels
                include MicrosoftKiotaAbstractions::AdditionalDataHolder, MicrosoftKiotaAbstractions::Parsable
                ## 
                # Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
                @additional_data
                ## 
                # Kick user id of the broadcaster. Send exactly one of id or slug.
                @id
                ## 
                # favorite: a user starred the channel. follow: a user follows it on Kick. watch: a user watched it live.
                @kind
                ## 
                # The name in the channel's kick.com URL, in any case: the route lower-cases it before testing the pattern, and the index resolves it to whoever holds it now. Send exactly one of id or slug.
                @slug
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
                ## Instantiates a new KickStreamSignalsBodyChannels and sets the default values.
                ## @return a void
                ## 
                def initialize()
                    @additional_data = Hash.new
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a kick_stream_signals_body_channels
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return KickStreamSignalsBodyChannels.new
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "id" => lambda {|n| @id = n.get_string_value() },
                        "kind" => lambda {|n| @kind = n.get_enum_value(TeamBattlesSdk::Generated::Models::KickStreamSignalsBodyChannelsKind) },
                        "slug" => lambda {|n| @slug = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the id property value. Kick user id of the broadcaster. Send exactly one of id or slug.
                ## @return a string
                ## 
                def id
                    return @id
                end
                ## 
                ## Sets the id property value. Kick user id of the broadcaster. Send exactly one of id or slug.
                ## @param value Value to set for the id property.
                ## @return a void
                ## 
                def id=(value)
                    @id = value
                end
                ## 
                ## Gets the kind property value. favorite: a user starred the channel. follow: a user follows it on Kick. watch: a user watched it live.
                ## @return a kick_stream_signals_body_channels_kind
                ## 
                def kind
                    return @kind
                end
                ## 
                ## Sets the kind property value. favorite: a user starred the channel. follow: a user follows it on Kick. watch: a user watched it live.
                ## @param value Value to set for the kind property.
                ## @return a void
                ## 
                def kind=(value)
                    @kind = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_string_value("id", @id)
                    writer.write_enum_value("kind", @kind)
                    writer.write_string_value("slug", @slug)
                    writer.write_additional_data(@additional_data)
                end
                ## 
                ## Gets the slug property value. The name in the channel's kick.com URL, in any case: the route lower-cases it before testing the pattern, and the index resolves it to whoever holds it now. Send exactly one of id or slug.
                ## @return a string
                ## 
                def slug
                    return @slug
                end
                ## 
                ## Sets the slug property value. The name in the channel's kick.com URL, in any case: the route lower-cases it before testing the pattern, and the index resolves it to whoever holds it now. Send exactly one of id or slug.
                ## @param value Value to set for the slug property.
                ## @return a void
                ## 
                def slug=(value)
                    @slug = value
                end
            end
        end
    end
end
