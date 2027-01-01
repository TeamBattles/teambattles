require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # One payment made by the API key owner.
            class BillingPayment
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # Total amount in the smallest unit of the currency, as a string: "1999" is 19.99 USD.
                @amount
                ## 
                # ISO 8601 timestamp.
                @created_at
                ## 
                # ISO 4217 currency code.
                @currency
                ## 
                # Payment ID.
                @id
                ## 
                # True when the owner bought this for another user. The recipient is not disclosed.
                @is_gift
                ## 
                # The items property
                @items
                ## 
                # The paymentMethod property
                @payment_method
                ## 
                # The status property
                @status
                ## 
                ## Gets the amount property value. Total amount in the smallest unit of the currency, as a string: "1999" is 19.99 USD.
                ## @return a string
                ## 
                def amount
                    return @amount
                end
                ## 
                ## Sets the amount property value. Total amount in the smallest unit of the currency, as a string: "1999" is 19.99 USD.
                ## @param value Value to set for the amount property.
                ## @return a void
                ## 
                def amount=(value)
                    @amount = value
                end
                ## 
                ## Gets the createdAt property value. ISO 8601 timestamp.
                ## @return a string
                ## 
                def created_at
                    return @created_at
                end
                ## 
                ## Sets the createdAt property value. ISO 8601 timestamp.
                ## @param value Value to set for the createdAt property.
                ## @return a void
                ## 
                def created_at=(value)
                    @created_at = value
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a billing_payment
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return BillingPayment.new
                end
                ## 
                ## Gets the currency property value. ISO 4217 currency code.
                ## @return a string
                ## 
                def currency
                    return @currency
                end
                ## 
                ## Sets the currency property value. ISO 4217 currency code.
                ## @param value Value to set for the currency property.
                ## @return a void
                ## 
                def currency=(value)
                    @currency = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "amount" => lambda {|n| @amount = n.get_string_value() },
                        "createdAt" => lambda {|n| @created_at = n.get_string_value() },
                        "currency" => lambda {|n| @currency = n.get_string_value() },
                        "id" => lambda {|n| @id = n.get_string_value() },
                        "isGift" => lambda {|n| @is_gift = n.get_boolean_value() },
                        "items" => lambda {|n| @items = n.get_collection_of_object_values(lambda {|pn| TeamBattlesSdk::Generated::Models::BillingPaymentItems.create_from_discriminator_value(pn) }) },
                        "paymentMethod" => lambda {|n| @payment_method = n.get_string_value() },
                        "status" => lambda {|n| @status = n.get_enum_value(TeamBattlesSdk::Generated::Models::BillingPaymentStatus) },
                    }
                end
                ## 
                ## Gets the id property value. Payment ID.
                ## @return a string
                ## 
                def id
                    return @id
                end
                ## 
                ## Sets the id property value. Payment ID.
                ## @param value Value to set for the id property.
                ## @return a void
                ## 
                def id=(value)
                    @id = value
                end
                ## 
                ## Gets the isGift property value. True when the owner bought this for another user. The recipient is not disclosed.
                ## @return a boolean
                ## 
                def is_gift
                    return @is_gift
                end
                ## 
                ## Sets the isGift property value. True when the owner bought this for another user. The recipient is not disclosed.
                ## @param value Value to set for the isGift property.
                ## @return a void
                ## 
                def is_gift=(value)
                    @is_gift = value
                end
                ## 
                ## Gets the items property value. The items property
                ## @return a billing_payment_items
                ## 
                def items
                    return @items
                end
                ## 
                ## Sets the items property value. The items property
                ## @param value Value to set for the items property.
                ## @return a void
                ## 
                def items=(value)
                    @items = value
                end
                ## 
                ## Gets the paymentMethod property value. The paymentMethod property
                ## @return a string
                ## 
                def payment_method
                    return @payment_method
                end
                ## 
                ## Sets the paymentMethod property value. The paymentMethod property
                ## @param value Value to set for the paymentMethod property.
                ## @return a void
                ## 
                def payment_method=(value)
                    @payment_method = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_string_value("amount", @amount)
                    writer.write_string_value("createdAt", @created_at)
                    writer.write_string_value("currency", @currency)
                    writer.write_string_value("id", @id)
                    writer.write_boolean_value("isGift", @is_gift)
                    writer.write_collection_of_object_values("items", @items)
                    writer.write_string_value("paymentMethod", @payment_method)
                    writer.write_enum_value("status", @status)
                end
                ## 
                ## Gets the status property value. The status property
                ## @return a billing_payment_status
                ## 
                def status
                    return @status
                end
                ## 
                ## Sets the status property value. The status property
                ## @param value Value to set for the status property.
                ## @return a void
                ## 
                def status=(value)
                    @status = value
                end
            end
        end
    end
end
