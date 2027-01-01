package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The maps to play: COMPETITIVE for those of the game mode, FLEX for all released ones. A game without map selection takes only FLEX. A type that the game does not have answers 400 error_invalid_map_selection_type.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TournamentDefaultMatchConfigMapSelectionType implements ValuedEnum {
    COMPETITIVE("COMPETITIVE"),
    FLEX("FLEX");
    public final String value;
    TournamentDefaultMatchConfigMapSelectionType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TournamentDefaultMatchConfigMapSelectionType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "COMPETITIVE": return COMPETITIVE;
            case "FLEX": return FLEX;
            default: return null;
        }
    }
}
