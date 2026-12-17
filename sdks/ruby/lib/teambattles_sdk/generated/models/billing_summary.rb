require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # The API key owner's billing state.
            class BillingSummary
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # The owner's API plan. api_free means no developer subscription.
                @developer_plan
                ## 
                # Feature keys the owner is entitled to.
                @entitlements
                ## 
                # Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
                @subscriptions
                ## 
                # The owner's effective consumer tier, including any active referral trial. default means no paid tier.
                @tier
                ## 
                # ISO 8601 timestamp.
                @timestamp
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a billing_summary
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return BillingSummary.new
                end
                ## 
                ## Gets the developerPlan property value. The owner's API plan. api_free means no developer subscription.
                ## @return a billing_summary_developer_plan
                ## 
                def developer_plan
                    return @developer_plan
                end
                ## 
                ## Sets the developerPlan property value. The owner's API plan. api_free means no developer subscription.
                ## @param value Value to set for the developerPlan property.
                ## @return a void
                ## 
                def developer_plan=(value)
                    @developer_plan = value
                end
                ## 
                ## Gets the entitlements property value. Feature keys the owner is entitled to.
                ## @return a billing_entitlements
                ## 
                def entitlements
                    return @entitlements
                end
                ## 
                ## Sets the entitlements property value. Feature keys the owner is entitled to.
                ## @param value Value to set for the entitlements property.
                ## @return a void
                ## 
                def entitlements=(value)
                    @entitlements = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "developerPlan" => lambda {|n| @developer_plan = n.get_enum_value(TeamBattlesSdk::Generated::Models::BillingSummaryDeveloperPlan) },
                        "entitlements" => lambda {|n| @entitlements = n.get_object_value(lambda {|pn| TeamBattlesSdk::Generated::Models::BillingEntitlements.create_from_discriminator_value(pn) }) },
                        "subscriptions" => lambda {|n| @subscriptions = n.get_collection_of_object_values(lambda {|pn| TeamBattlesSdk::Generated::Models::BillingSubscription.create_from_discriminator_value(pn) }) },
                        "tier" => lambda {|n| @tier = n.get_enum_value(TeamBattlesSdk::Generated::Models::BillingSummaryTier) },
                        "timestamp" => lambda {|n| @timestamp = n.get_string_value() },
                    }
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_enum_value("developerPlan", @developer_plan)
                    writer.write_object_value("entitlements", @entitlements)
                    writer.write_collection_of_object_values("subscriptions", @subscriptions)
                    writer.write_enum_value("tier", @tier)
                    writer.write_string_value("timestamp", @timestamp)
                end
                ## 
                ## Gets the subscriptions property value. Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
                ## @return a billing_subscription
                ## 
                def subscriptions
                    return @subscriptions
                end
                ## 
                ## Sets the subscriptions property value. Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
                ## @param value Value to set for the subscriptions property.
                ## @return a void
                ## 
                def subscriptions=(value)
                    @subscriptions = value
                end
                ## 
                ## Gets the tier property value. The owner's effective consumer tier, including any active referral trial. default means no paid tier.
                ## @return a billing_summary_tier
                ## 
                def tier
                    return @tier
                end
                ## 
                ## Sets the tier property value. The owner's effective consumer tier, including any active referral trial. default means no paid tier.
                ## @param value Value to set for the tier property.
                ## @return a void
                ## 
                def tier=(value)
                    @tier = value
                end
                ## 
                ## Gets the timestamp property value. ISO 8601 timestamp.
                ## @return a string
                ## 
                def timestamp
                    return @timestamp
                end
                ## 
                ## Sets the timestamp property value. ISO 8601 timestamp.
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
