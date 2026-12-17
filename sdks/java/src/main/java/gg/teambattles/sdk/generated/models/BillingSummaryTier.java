package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The owner&apos;s effective consumer tier, including any active referral trial. default means no paid tier.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BillingSummaryTier implements ValuedEnum {
    Default("default"),
    Basic("basic"),
    Standard("standard"),
    Premium("premium");
    public final String value;
    BillingSummaryTier(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BillingSummaryTier forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "default": return Default;
            case "basic": return Basic;
            case "standard": return Standard;
            case "premium": return Premium;
            default: return null;
        }
    }
}
