package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BillingSubscriptionCategory implements ValuedEnum {
    Consumer("consumer"),
    Developer("developer");
    public final String value;
    BillingSubscriptionCategory(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BillingSubscriptionCategory forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "consumer": return Consumer;
            case "developer": return Developer;
            default: return null;
        }
    }
}
