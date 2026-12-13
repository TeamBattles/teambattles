package gg.teambattles.sdk.generated.kick.streams.signals;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import gg.teambattles.sdk.generated.models.Error;
import gg.teambattles.sdk.generated.models.KickStreamSignalsBody;
import gg.teambattles.sdk.generated.models.KickStreamSignalsResult;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /kick/streams/signals
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SignalsRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link SignalsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SignalsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/kick/streams/signals", pathParameters);
    }
    /**
     * Instantiates a new {@link SignalsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SignalsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/kick/streams/signals", rawUrl);
    }
    /**
     * Adds Kick channels to the Battles Replay Indexer, or renews them, so their streams are recorded from then on. Send 1 to 100 channels, each named by exactly one of id (the broadcaster&apos;s Kick user id) or slug (the name in its kick.com URL, any case, lower-cased and resolved to whoever holds it now), with the reason: favorite, follow or watch. Send it as JSON with Content-Type: application/json. Public: no API key, and no account or user id is sent or stored. Channels Kick does not have come back in rejected, each named by the id or slug as sent, with its code.
     * @param body Kick channels to keep recording, each with why it matters to a user.
     * @return a {@link KickStreamSignalsResult}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 429 status code
     * @throws Error When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public KickStreamSignalsResult post(@jakarta.annotation.Nonnull final KickStreamSignalsBody body) {
        return post(body, null);
    }
    /**
     * Adds Kick channels to the Battles Replay Indexer, or renews them, so their streams are recorded from then on. Send 1 to 100 channels, each named by exactly one of id (the broadcaster&apos;s Kick user id) or slug (the name in its kick.com URL, any case, lower-cased and resolved to whoever holds it now), with the reason: favorite, follow or watch. Send it as JSON with Content-Type: application/json. Public: no API key, and no account or user id is sent or stored. Channels Kick does not have come back in rejected, each named by the id or slug as sent, with its code.
     * @param body Kick channels to keep recording, each with why it matters to a user.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link KickStreamSignalsResult}
     * @throws Error When receiving a 400 status code
     * @throws Error When receiving a 429 status code
     * @throws Error When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public KickStreamSignalsResult post(@jakarta.annotation.Nonnull final KickStreamSignalsBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", Error::createFromDiscriminatorValue);
        errorMapping.put("429", Error::createFromDiscriminatorValue);
        errorMapping.put("503", Error::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, KickStreamSignalsResult::createFromDiscriminatorValue);
    }
    /**
     * Adds Kick channels to the Battles Replay Indexer, or renews them, so their streams are recorded from then on. Send 1 to 100 channels, each named by exactly one of id (the broadcaster&apos;s Kick user id) or slug (the name in its kick.com URL, any case, lower-cased and resolved to whoever holds it now), with the reason: favorite, follow or watch. Send it as JSON with Content-Type: application/json. Public: no API key, and no account or user id is sent or stored. Channels Kick does not have come back in rejected, each named by the id or slug as sent, with its code.
     * @param body Kick channels to keep recording, each with why it matters to a user.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final KickStreamSignalsBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Adds Kick channels to the Battles Replay Indexer, or renews them, so their streams are recorded from then on. Send 1 to 100 channels, each named by exactly one of id (the broadcaster&apos;s Kick user id) or slug (the name in its kick.com URL, any case, lower-cased and resolved to whoever holds it now), with the reason: favorite, follow or watch. Send it as JSON with Content-Type: application/json. Public: no API key, and no account or user id is sent or stored. Channels Kick does not have come back in rejected, each named by the id or slug as sent, with its code.
     * @param body Kick channels to keep recording, each with why it matters to a user.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final KickStreamSignalsBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link SignalsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SignalsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new SignalsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
