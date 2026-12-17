package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BillingSubscriptionStatus implements ValuedEnum {
    Active("active"),
    Trialing("trialing"),
    Non_renewing("non_renewing");
    public final String value;
    BillingSubscriptionStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BillingSubscriptionStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "active": return Active;
            case "trialing": return Trialing;
            case "non_renewing": return Non_renewing;
            default: return null;
        }
    }
}
