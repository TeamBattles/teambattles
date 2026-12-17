package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The owner&apos;s API plan. api_free means no developer subscription.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BillingSummaryDeveloperPlan implements ValuedEnum {
    Api_free("api_free"),
    Api_pro("api_pro"),
    Api_business("api_business");
    public final String value;
    BillingSummaryDeveloperPlan(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BillingSummaryDeveloperPlan forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "api_free": return Api_free;
            case "api_pro": return Api_pro;
            case "api_business": return Api_business;
            default: return null;
        }
    }
}
