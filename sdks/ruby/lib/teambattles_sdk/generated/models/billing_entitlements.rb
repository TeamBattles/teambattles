require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # Feature keys the owner is entitled to.
            class BillingEntitlements
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # API features the owner's developer plan unlocks (for example webhooks, writes).
                @api_features
                ## 
                # Account features the owner's consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity's tier and are not listed.
                @features
                ## 
                ## Gets the apiFeatures property value. API features the owner's developer plan unlocks (for example webhooks, writes).
                ## @return a string
                ## 
                def api_features
                    return @api_features
                end
                ## 
                ## Sets the apiFeatures property value. API features the owner's developer plan unlocks (for example webhooks, writes).
                ## @param value Value to set for the apiFeatures property.
                ## @return a void
                ## 
                def api_features=(value)
                    @api_features = value
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a billing_entitlements
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return BillingEntitlements.new
                end
                ## 
                ## Gets the features property value. Account features the owner's consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity's tier and are not listed.
                ## @return a string
                ## 
                def features
                    return @features
                end
                ## 
                ## Sets the features property value. Account features the owner's consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity's tier and are not listed.
                ## @param value Value to set for the features property.
                ## @return a void
                ## 
                def features=(value)
                    @features = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "apiFeatures" => lambda {|n| @api_features = n.get_collection_of_primitive_values(String) },
                        "features" => lambda {|n| @features = n.get_collection_of_primitive_values(String) },
                    }
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_collection_of_primitive_values("apiFeatures", @api_features)
                    writer.write_collection_of_primitive_values("features", @features)
                end
            end
        end
    end
end
