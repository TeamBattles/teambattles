package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TournamentClearableField implements ValuedEnum {
    Description("description"),
    Rules("rules"),
    RegistrationStartsAt("registrationStartsAt"),
    RegistrationEndsAt("registrationEndsAt"),
    StartsAt("startsAt"),
    EndsAt("endsAt"),
    PrizePool("prizePool"),
    PrizeCurrency("prizeCurrency"),
    PrizeDescription("prizeDescription"),
    BannerStorageId("bannerStorageId"),
    LogoStorageId("logoStorageId");
    public final String value;
    TournamentClearableField(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TournamentClearableField forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "description": return Description;
            case "rules": return Rules;
            case "registrationStartsAt": return RegistrationStartsAt;
            case "registrationEndsAt": return RegistrationEndsAt;
            case "startsAt": return StartsAt;
            case "endsAt": return EndsAt;
            case "prizePool": return PrizePool;
            case "prizeCurrency": return PrizeCurrency;
            case "prizeDescription": return PrizeDescription;
            case "bannerStorageId": return BannerStorageId;
            case "logoStorageId": return LogoStorageId;
            default: return null;
        }
    }
}
