package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Feature keys the owner is entitled to.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BillingEntitlements implements Parsable {
    /**
     * API features the owner&apos;s developer plan unlocks (for example webhooks, writes).
     */
    private java.util.List<String> apiFeatures;
    /**
     * Account features the owner&apos;s consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity&apos;s tier and are not listed.
     */
    private java.util.List<String> features;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BillingEntitlements}
     */
    @jakarta.annotation.Nonnull
    public static BillingEntitlements createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BillingEntitlements();
    }
    /**
     * Gets the apiFeatures property value. API features the owner&apos;s developer plan unlocks (for example webhooks, writes).
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getApiFeatures() {
        return this.apiFeatures;
    }
    /**
     * Gets the features property value. Account features the owner&apos;s consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity&apos;s tier and are not listed.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getFeatures() {
        return this.features;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("apiFeatures", (n) -> { this.setApiFeatures(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("features", (n) -> { this.setFeatures(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("apiFeatures", this.getApiFeatures());
        writer.writeCollectionOfPrimitiveValues("features", this.getFeatures());
    }
    /**
     * Sets the apiFeatures property value. API features the owner&apos;s developer plan unlocks (for example webhooks, writes).
     * @param value Value to set for the apiFeatures property.
     */
    public void setApiFeatures(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.apiFeatures = value;
    }
    /**
     * Sets the features property value. Account features the owner&apos;s consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity&apos;s tier and are not listed.
     * @param value Value to set for the features property.
     */
    public void setFeatures(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.features = value;
    }
}
