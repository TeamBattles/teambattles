package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * PENDING: the player has not answered the new invite yet.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OrgInviteStatus implements ValuedEnum {
    PENDING("PENDING");
    public final String value;
    OrgInviteStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OrgInviteStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "PENDING": return PENDING;
            default: return null;
        }
    }
}
