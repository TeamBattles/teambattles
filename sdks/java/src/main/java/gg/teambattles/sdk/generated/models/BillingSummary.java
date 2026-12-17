package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * The API key owner&apos;s billing state.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BillingSummary implements Parsable {
    /**
     * The owner&apos;s API plan. api_free means no developer subscription.
     */
    private BillingSummaryDeveloperPlan developerPlan;
    /**
     * Feature keys the owner is entitled to.
     */
    private BillingEntitlements entitlements;
    /**
     * Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
     */
    private java.util.List<BillingSubscription> subscriptions;
    /**
     * The owner&apos;s effective consumer tier, including any active referral trial. default means no paid tier.
     */
    private BillingSummaryTier tier;
    /**
     * ISO 8601 timestamp.
     */
    private String timestamp;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BillingSummary}
     */
    @jakarta.annotation.Nonnull
    public static BillingSummary createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BillingSummary();
    }
    /**
     * Gets the developerPlan property value. The owner&apos;s API plan. api_free means no developer subscription.
     * @return a {@link BillingSummaryDeveloperPlan}
     */
    @jakarta.annotation.Nullable
    public BillingSummaryDeveloperPlan getDeveloperPlan() {
        return this.developerPlan;
    }
    /**
     * Gets the entitlements property value. Feature keys the owner is entitled to.
     * @return a {@link BillingEntitlements}
     */
    @jakarta.annotation.Nullable
    public BillingEntitlements getEntitlements() {
        return this.entitlements;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("developerPlan", (n) -> { this.setDeveloperPlan(n.getEnumValue(BillingSummaryDeveloperPlan::forValue)); });
        deserializerMap.put("entitlements", (n) -> { this.setEntitlements(n.getObjectValue(BillingEntitlements::createFromDiscriminatorValue)); });
        deserializerMap.put("subscriptions", (n) -> { this.setSubscriptions(n.getCollectionOfObjectValues(BillingSubscription::createFromDiscriminatorValue)); });
        deserializerMap.put("tier", (n) -> { this.setTier(n.getEnumValue(BillingSummaryTier::forValue)); });
        deserializerMap.put("timestamp", (n) -> { this.setTimestamp(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the subscriptions property value. Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
     * @return a {@link java.util.List<BillingSubscription>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<BillingSubscription> getSubscriptions() {
        return this.subscriptions;
    }
    /**
     * Gets the tier property value. The owner&apos;s effective consumer tier, including any active referral trial. default means no paid tier.
     * @return a {@link BillingSummaryTier}
     */
    @jakarta.annotation.Nullable
    public BillingSummaryTier getTier() {
        return this.tier;
    }
    /**
     * Gets the timestamp property value. ISO 8601 timestamp.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimestamp() {
        return this.timestamp;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("developerPlan", this.getDeveloperPlan());
        writer.writeObjectValue("entitlements", this.getEntitlements());
        writer.writeCollectionOfObjectValues("subscriptions", this.getSubscriptions());
        writer.writeEnumValue("tier", this.getTier());
        writer.writeStringValue("timestamp", this.getTimestamp());
    }
    /**
     * Sets the developerPlan property value. The owner&apos;s API plan. api_free means no developer subscription.
     * @param value Value to set for the developerPlan property.
     */
    public void setDeveloperPlan(@jakarta.annotation.Nullable final BillingSummaryDeveloperPlan value) {
        this.developerPlan = value;
    }
    /**
     * Sets the entitlements property value. Feature keys the owner is entitled to.
     * @param value Value to set for the entitlements property.
     */
    public void setEntitlements(@jakarta.annotation.Nullable final BillingEntitlements value) {
        this.entitlements = value;
    }
    /**
     * Sets the subscriptions property value. Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
     * @param value Value to set for the subscriptions property.
     */
    public void setSubscriptions(@jakarta.annotation.Nullable final java.util.List<BillingSubscription> value) {
        this.subscriptions = value;
    }
    /**
     * Sets the tier property value. The owner&apos;s effective consumer tier, including any active referral trial. default means no paid tier.
     * @param value Value to set for the tier property.
     */
    public void setTier(@jakarta.annotation.Nullable final BillingSummaryTier value) {
        this.tier = value;
    }
    /**
     * Sets the timestamp property value. ISO 8601 timestamp.
     * @param value Value to set for the timestamp property.
     */
    public void setTimestamp(@jakarta.annotation.Nullable final String value) {
        this.timestamp = value;
    }
}
