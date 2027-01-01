package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * One payment made by the API key owner.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BillingPayment implements Parsable {
    /**
     * Total amount in the smallest unit of the currency, as a string: &quot;1999&quot; is 19.99 USD.
     */
    private String amount;
    /**
     * ISO 8601 timestamp.
     */
    private String createdAt;
    /**
     * ISO 4217 currency code.
     */
    private String currency;
    /**
     * Payment ID.
     */
    private String id;
    /**
     * True when the owner bought this for another user. The recipient is not disclosed.
     */
    private Boolean isGift;
    /**
     * The items property
     */
    private java.util.List<BillingPaymentItems> items;
    /**
     * The paymentMethod property
     */
    private String paymentMethod;
    /**
     * The status property
     */
    private BillingPaymentStatus status;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BillingPayment}
     */
    @jakarta.annotation.Nonnull
    public static BillingPayment createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BillingPayment();
    }
    /**
     * Gets the amount property value. Total amount in the smallest unit of the currency, as a string: &quot;1999&quot; is 19.99 USD.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAmount() {
        return this.amount;
    }
    /**
     * Gets the createdAt property value. ISO 8601 timestamp.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the currency property value. ISO 4217 currency code.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isGift", (n) -> { this.setIsGift(n.getBooleanValue()); });
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(BillingPaymentItems::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentMethod", (n) -> { this.setPaymentMethod(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(BillingPaymentStatus::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Payment ID.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the isGift property value. True when the owner bought this for another user. The recipient is not disclosed.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsGift() {
        return this.isGift;
    }
    /**
     * Gets the items property value. The items property
     * @return a {@link java.util.List<BillingPaymentItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<BillingPaymentItems> getItems() {
        return this.items;
    }
    /**
     * Gets the paymentMethod property value. The paymentMethod property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentMethod() {
        return this.paymentMethod;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link BillingPaymentStatus}
     */
    @jakarta.annotation.Nullable
    public BillingPaymentStatus getStatus() {
        return this.status;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("amount", this.getAmount());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isGift", this.getIsGift());
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeStringValue("paymentMethod", this.getPaymentMethod());
        writer.writeEnumValue("status", this.getStatus());
    }
    /**
     * Sets the amount property value. Total amount in the smallest unit of the currency, as a string: &quot;1999&quot; is 19.99 USD.
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final String value) {
        this.amount = value;
    }
    /**
     * Sets the createdAt property value. ISO 8601 timestamp.
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the currency property value. ISO 4217 currency code.
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the id property value. Payment ID.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isGift property value. True when the owner bought this for another user. The recipient is not disclosed.
     * @param value Value to set for the isGift property.
     */
    public void setIsGift(@jakarta.annotation.Nullable final Boolean value) {
        this.isGift = value;
    }
    /**
     * Sets the items property value. The items property
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<BillingPaymentItems> value) {
        this.items = value;
    }
    /**
     * Sets the paymentMethod property value. The paymentMethod property
     * @param value Value to set for the paymentMethod property.
     */
    public void setPaymentMethod(@jakarta.annotation.Nullable final String value) {
        this.paymentMethod = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final BillingPaymentStatus value) {
        this.status = value;
    }
}
