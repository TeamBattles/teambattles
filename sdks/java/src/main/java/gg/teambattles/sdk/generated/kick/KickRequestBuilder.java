package gg.teambattles.sdk.generated.kick;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import gg.teambattles.sdk.generated.kick.streams.StreamsRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /kick
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class KickRequestBuilder extends BaseRequestBuilder {
    /**
     * The streams property
     * @return a {@link StreamsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public StreamsRequestBuilder streams() {
        return new StreamsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link KickRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public KickRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/kick", pathParameters);
    }
    /**
     * Instantiates a new {@link KickRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public KickRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/kick", rawUrl);
    }
}
