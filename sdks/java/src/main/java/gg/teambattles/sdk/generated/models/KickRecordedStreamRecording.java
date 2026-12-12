package gg.teambattles.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * available: found on Kick&apos;s video CDN. unverified: not checked yet, or not found. removed: Kick deleted it (only sent when the index keeps removed recordings).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum KickRecordedStreamRecording implements ValuedEnum {
    Available("available"),
    Unverified("unverified"),
    Removed("removed");
    public final String value;
    KickRecordedStreamRecording(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static KickRecordedStreamRecording forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "available": return Available;
            case "unverified": return Unverified;
            case "removed": return Removed;
            default: return null;
        }
    }
}
