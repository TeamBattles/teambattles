require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            class BillingPaymentItems
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # Line amount in the smallest unit of the currency, as a string.
                @amount
                ## 
                # What was bought, for example "Premium" or "Premium (Annual)". Left out when the product is not in the catalog.
                @name
                ## 
                # The quantity property
                @quantity
                ## 
                # Key of a one-time item, or the payment provider's product id for a plan. Use name to tell plans apart.
                @sku
                ## 
                ## Gets the amount property value. Line amount in the smallest unit of the currency, as a string.
                ## @return a string
                ## 
                def amount
                    return @amount
                end
                ## 
                ## Sets the amount property value. Line amount in the smallest unit of the currency, as a string.
                ## @param value Value to set for the amount property.
                ## @return a void
                ## 
                def amount=(value)
                    @amount = value
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a billing_payment_items
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return BillingPaymentItems.new
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "amount" => lambda {|n| @amount = n.get_string_value() },
                        "name" => lambda {|n| @name = n.get_string_value() },
                        "quantity" => lambda {|n| @quantity = n.get_number_value() },
                        "sku" => lambda {|n| @sku = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the name property value. What was bought, for example "Premium" or "Premium (Annual)". Left out when the product is not in the catalog.
                ## @return a string
                ## 
                def name
                    return @name
                end
                ## 
                ## Sets the name property value. What was bought, for example "Premium" or "Premium (Annual)". Left out when the product is not in the catalog.
                ## @param value Value to set for the name property.
                ## @return a void
                ## 
                def name=(value)
                    @name = value
                end
                ## 
                ## Gets the quantity property value. The quantity property
                ## @return a integer
                ## 
                def quantity
                    return @quantity
                end
                ## 
                ## Sets the quantity property value. The quantity property
                ## @param value Value to set for the quantity property.
                ## @return a void
                ## 
                def quantity=(value)
                    @quantity = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_string_value("amount", @amount)
                    writer.write_string_value("name", @name)
                    writer.write_number_value("quantity", @quantity)
                    writer.write_string_value("sku", @sku)
                end
                ## 
                ## Gets the sku property value. Key of a one-time item, or the payment provider's product id for a plan. Use name to tell plans apart.
                ## @return a string
                ## 
                def sku
                    return @sku
                end
                ## 
                ## Sets the sku property value. Key of a one-time item, or the payment provider's product id for a plan. Use name to tell plans apart.
                ## @param value Value to set for the sku property.
                ## @return a void
                ## 
                def sku=(value)
                    @sku = value
                end
            end
        end
    end
end
