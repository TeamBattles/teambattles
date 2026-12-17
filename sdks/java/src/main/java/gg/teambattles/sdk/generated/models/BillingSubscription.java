package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * One of the API key owner&apos;s active subscriptions.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BillingSubscription implements Parsable {
    /**
     * Organization this subscription&apos;s tier is assigned to, if any.
     */
    private BillingAssignedOrg assignedOrg;
    /**
     * Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
     */
    private BillingSubscriptionCategory category;
    /**
     * End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
     */
    private String currentPeriodEnd;
    /**
     * When the subscription ends (ISO 8601). Null while it renews automatically.
     */
    private String endsAt;
    /**
     * Subscription ID at the payment provider.
     */
    private String id;
    /**
     * Billing interval: month or year. Null when the plan has none (for example Enterprise).
     */
    private String interval;
    /**
     * ISO 8601 timestamp.
     */
    private String startedAt;
    /**
     * active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
     */
    private BillingSubscriptionStatus status;
    /**
     * Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
     */
    private String tier;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BillingSubscription}
     */
    @jakarta.annotation.Nonnull
    public static BillingSubscription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BillingSubscription();
    }
    /**
     * Gets the assignedOrg property value. Organization this subscription&apos;s tier is assigned to, if any.
     * @return a {@link BillingAssignedOrg}
     */
    @jakarta.annotation.Nullable
    public BillingAssignedOrg getAssignedOrg() {
        return this.assignedOrg;
    }
    /**
     * Gets the category property value. Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
     * @return a {@link BillingSubscriptionCategory}
     */
    @jakarta.annotation.Nullable
    public BillingSubscriptionCategory getCategory() {
        return this.category;
    }
    /**
     * Gets the currentPeriodEnd property value. End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrentPeriodEnd() {
        return this.currentPeriodEnd;
    }
    /**
     * Gets the endsAt property value. When the subscription ends (ISO 8601). Null while it renews automatically.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEndsAt() {
        return this.endsAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("assignedOrg", (n) -> { this.setAssignedOrg(n.getObjectValue(BillingAssignedOrg::createFromDiscriminatorValue)); });
        deserializerMap.put("category", (n) -> { this.setCategory(n.getEnumValue(BillingSubscriptionCategory::forValue)); });
        deserializerMap.put("currentPeriodEnd", (n) -> { this.setCurrentPeriodEnd(n.getStringValue()); });
        deserializerMap.put("endsAt", (n) -> { this.setEndsAt(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getStringValue()); });
        deserializerMap.put("startedAt", (n) -> { this.setStartedAt(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(BillingSubscriptionStatus::forValue)); });
        deserializerMap.put("tier", (n) -> { this.setTier(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Subscription ID at the payment provider.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the interval property value. Billing interval: month or year. Null when the plan has none (for example Enterprise).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInterval() {
        return this.interval;
    }
    /**
     * Gets the startedAt property value. ISO 8601 timestamp.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStartedAt() {
        return this.startedAt;
    }
    /**
     * Gets the status property value. active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
     * @return a {@link BillingSubscriptionStatus}
     */
    @jakarta.annotation.Nullable
    public BillingSubscriptionStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the tier property value. Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTier() {
        return this.tier;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("assignedOrg", this.getAssignedOrg());
        writer.writeEnumValue("category", this.getCategory());
        writer.writeStringValue("currentPeriodEnd", this.getCurrentPeriodEnd());
        writer.writeStringValue("endsAt", this.getEndsAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("interval", this.getInterval());
        writer.writeStringValue("startedAt", this.getStartedAt());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("tier", this.getTier());
    }
    /**
     * Sets the assignedOrg property value. Organization this subscription&apos;s tier is assigned to, if any.
     * @param value Value to set for the assignedOrg property.
     */
    public void setAssignedOrg(@jakarta.annotation.Nullable final BillingAssignedOrg value) {
        this.assignedOrg = value;
    }
    /**
     * Sets the category property value. Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
     * @param value Value to set for the category property.
     */
    public void setCategory(@jakarta.annotation.Nullable final BillingSubscriptionCategory value) {
        this.category = value;
    }
    /**
     * Sets the currentPeriodEnd property value. End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
     * @param value Value to set for the currentPeriodEnd property.
     */
    public void setCurrentPeriodEnd(@jakarta.annotation.Nullable final String value) {
        this.currentPeriodEnd = value;
    }
    /**
     * Sets the endsAt property value. When the subscription ends (ISO 8601). Null while it renews automatically.
     * @param value Value to set for the endsAt property.
     */
    public void setEndsAt(@jakarta.annotation.Nullable final String value) {
        this.endsAt = value;
    }
    /**
     * Sets the id property value. Subscription ID at the payment provider.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the interval property value. Billing interval: month or year. Null when the plan has none (for example Enterprise).
     * @param value Value to set for the interval property.
     */
    public void setInterval(@jakarta.annotation.Nullable final String value) {
        this.interval = value;
    }
    /**
     * Sets the startedAt property value. ISO 8601 timestamp.
     * @param value Value to set for the startedAt property.
     */
    public void setStartedAt(@jakarta.annotation.Nullable final String value) {
        this.startedAt = value;
    }
    /**
     * Sets the status property value. active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final BillingSubscriptionStatus value) {
        this.status = value;
    }
    /**
     * Sets the tier property value. Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
     * @param value Value to set for the tier property.
     */
    public void setTier(@jakarta.annotation.Nullable final String value) {
        this.tier = value;
    }
}
