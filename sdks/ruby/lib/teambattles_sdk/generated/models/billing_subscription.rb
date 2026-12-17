require 'microsoft_kiota_abstractions'
require_relative '../team_battles_sdk::_generated'
require_relative './models'

module TeamBattlesSdk
    module Generated
        module Models
            ## 
            # One of the API key owner's active subscriptions.
            class BillingSubscription
                include MicrosoftKiotaAbstractions::Parsable
                ## 
                # Organization this subscription's tier is assigned to, if any.
                @assigned_org
                ## 
                # Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
                @category
                ## 
                # End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
                @current_period_end
                ## 
                # When the subscription ends (ISO 8601). Null while it renews automatically.
                @ends_at
                ## 
                # Subscription ID at the payment provider.
                @id
                ## 
                # Billing interval: month or year. Null when the plan has none (for example Enterprise).
                @interval
                ## 
                # ISO 8601 timestamp.
                @started_at
                ## 
                # active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
                @status
                ## 
                # Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
                @tier
                ## 
                ## Gets the assignedOrg property value. Organization this subscription's tier is assigned to, if any.
                ## @return a billing_assigned_org
                ## 
                def assigned_org
                    return @assigned_org
                end
                ## 
                ## Sets the assignedOrg property value. Organization this subscription's tier is assigned to, if any.
                ## @param value Value to set for the assignedOrg property.
                ## @return a void
                ## 
                def assigned_org=(value)
                    @assigned_org = value
                end
                ## 
                ## Gets the category property value. Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
                ## @return a billing_subscription_category
                ## 
                def category
                    return @category
                end
                ## 
                ## Sets the category property value. Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
                ## @param value Value to set for the category property.
                ## @return a void
                ## 
                def category=(value)
                    @category = value
                end
                ## 
                ## Creates a new instance of the appropriate class based on discriminator value
                ## @param parse_node The parse node to use to read the discriminator value and create the object
                ## @return a billing_subscription
                ## 
                def self.create_from_discriminator_value(parse_node)
                    raise StandardError, 'parse_node cannot be null' if parse_node.nil?
                    return BillingSubscription.new
                end
                ## 
                ## Gets the currentPeriodEnd property value. End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
                ## @return a string
                ## 
                def current_period_end
                    return @current_period_end
                end
                ## 
                ## Sets the currentPeriodEnd property value. End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
                ## @param value Value to set for the currentPeriodEnd property.
                ## @return a void
                ## 
                def current_period_end=(value)
                    @current_period_end = value
                end
                ## 
                ## Gets the endsAt property value. When the subscription ends (ISO 8601). Null while it renews automatically.
                ## @return a string
                ## 
                def ends_at
                    return @ends_at
                end
                ## 
                ## Sets the endsAt property value. When the subscription ends (ISO 8601). Null while it renews automatically.
                ## @param value Value to set for the endsAt property.
                ## @return a void
                ## 
                def ends_at=(value)
                    @ends_at = value
                end
                ## 
                ## The deserialization information for the current model
                ## @return a i_dictionary
                ## 
                def get_field_deserializers()
                    return {
                        "assignedOrg" => lambda {|n| @assigned_org = n.get_object_value(lambda {|pn| TeamBattlesSdk::Generated::Models::BillingAssignedOrg.create_from_discriminator_value(pn) }) },
                        "category" => lambda {|n| @category = n.get_enum_value(TeamBattlesSdk::Generated::Models::BillingSubscriptionCategory) },
                        "currentPeriodEnd" => lambda {|n| @current_period_end = n.get_string_value() },
                        "endsAt" => lambda {|n| @ends_at = n.get_string_value() },
                        "id" => lambda {|n| @id = n.get_string_value() },
                        "interval" => lambda {|n| @interval = n.get_string_value() },
                        "startedAt" => lambda {|n| @started_at = n.get_string_value() },
                        "status" => lambda {|n| @status = n.get_enum_value(TeamBattlesSdk::Generated::Models::BillingSubscriptionStatus) },
                        "tier" => lambda {|n| @tier = n.get_string_value() },
                    }
                end
                ## 
                ## Gets the id property value. Subscription ID at the payment provider.
                ## @return a string
                ## 
                def id
                    return @id
                end
                ## 
                ## Sets the id property value. Subscription ID at the payment provider.
                ## @param value Value to set for the id property.
                ## @return a void
                ## 
                def id=(value)
                    @id = value
                end
                ## 
                ## Gets the interval property value. Billing interval: month or year. Null when the plan has none (for example Enterprise).
                ## @return a string
                ## 
                def interval
                    return @interval
                end
                ## 
                ## Sets the interval property value. Billing interval: month or year. Null when the plan has none (for example Enterprise).
                ## @param value Value to set for the interval property.
                ## @return a void
                ## 
                def interval=(value)
                    @interval = value
                end
                ## 
                ## Serializes information the current object
                ## @param writer Serialization writer to use to serialize this model
                ## @return a void
                ## 
                def serialize(writer)
                    raise StandardError, 'writer cannot be null' if writer.nil?
                    writer.write_object_value("assignedOrg", @assigned_org)
                    writer.write_enum_value("category", @category)
                    writer.write_string_value("currentPeriodEnd", @current_period_end)
                    writer.write_string_value("endsAt", @ends_at)
                    writer.write_string_value("id", @id)
                    writer.write_string_value("interval", @interval)
                    writer.write_string_value("startedAt", @started_at)
                    writer.write_enum_value("status", @status)
                    writer.write_string_value("tier", @tier)
                end
                ## 
                ## Gets the startedAt property value. ISO 8601 timestamp.
                ## @return a string
                ## 
                def started_at
                    return @started_at
                end
                ## 
                ## Sets the startedAt property value. ISO 8601 timestamp.
                ## @param value Value to set for the startedAt property.
                ## @return a void
                ## 
                def started_at=(value)
                    @started_at = value
                end
                ## 
                ## Gets the status property value. active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
                ## @return a billing_subscription_status
                ## 
                def status
                    return @status
                end
                ## 
                ## Sets the status property value. active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
                ## @param value Value to set for the status property.
                ## @return a void
                ## 
                def status=(value)
                    @status = value
                end
                ## 
                ## Gets the tier property value. Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
                ## @return a string
                ## 
                def tier
                    return @tier
                end
                ## 
                ## Sets the tier property value. Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
                ## @param value Value to set for the tier property.
                ## @return a void
                ## 
                def tier=(value)
                    @tier = value
                end
            end
        end
    end
end
