package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BillingPaymentItems implements Parsable {
    /**
     * Line amount in the smallest unit of the currency, as a string.
     */
    private String amount;
    /**
     * What was bought, for example &quot;Premium&quot; or &quot;Premium (Annual)&quot;. Left out when the product is not in the catalog.
     */
    private String name;
    /**
     * The quantity property
     */
    private Integer quantity;
    /**
     * Key of a one-time item, or the payment provider&apos;s product id for a plan. Use name to tell plans apart.
     */
    private String sku;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BillingPaymentItems}
     */
    @jakarta.annotation.Nonnull
    public static BillingPaymentItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BillingPaymentItems();
    }
    /**
     * Gets the amount property value. Line amount in the smallest unit of the currency, as a string.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAmount() {
        return this.amount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getIntegerValue()); });
        deserializerMap.put("sku", (n) -> { this.setSku(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. What was bought, for example &quot;Premium&quot; or &quot;Premium (Annual)&quot;. Left out when the product is not in the catalog.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the quantity property value. The quantity property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getQuantity() {
        return this.quantity;
    }
    /**
     * Gets the sku property value. Key of a one-time item, or the payment provider&apos;s product id for a plan. Use name to tell plans apart.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSku() {
        return this.sku;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("amount", this.getAmount());
        writer.writeStringValue("name", this.getName());
        writer.writeIntegerValue("quantity", this.getQuantity());
        writer.writeStringValue("sku", this.getSku());
    }
    /**
     * Sets the amount property value. Line amount in the smallest unit of the currency, as a string.
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final String value) {
        this.amount = value;
    }
    /**
     * Sets the name property value. What was bought, for example &quot;Premium&quot; or &quot;Premium (Annual)&quot;. Left out when the product is not in the catalog.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Integer value) {
        this.quantity = value;
    }
    /**
     * Sets the sku property value. Key of a one-time item, or the payment provider&apos;s product id for a plan. Use name to tell plans apart.
     * @param value Value to set for the sku property.
     */
    public void setSku(@jakarta.annotation.Nullable final String value) {
        this.sku = value;
    }
}
