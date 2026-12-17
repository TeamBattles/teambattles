package gg.teambattles.sdk.generated.user.billing;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import gg.teambattles.sdk.generated.models.BillingSummary;
import gg.teambattles.sdk.generated.models.Error;
import gg.teambattles.sdk.generated.user.billing.payments.PaymentsRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /user/billing
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BillingRequestBuilder extends BaseRequestBuilder {
    /**
     * The payments property
     * @return a {@link PaymentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentsRequestBuilder payments() {
        return new PaymentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link BillingRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BillingRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/user/billing", pathParameters);
    }
    /**
     * Instantiates a new {@link BillingRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BillingRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/user/billing", rawUrl);
    }
    /**
     * Returns the API key owner&apos;s consumer tier, developer API plan, active subscriptions and the feature keys they are entitled to. The user is always derived from the API key, so a key can only read its own billing. Requires billing:read on a personal key; developer-app keys are refused.
     * @return a {@link BillingSummary}
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 429 status code
     * @throws Error When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public BillingSummary get() {
        return get(null);
    }
    /**
     * Returns the API key owner&apos;s consumer tier, developer API plan, active subscriptions and the feature keys they are entitled to. The user is always derived from the API key, so a key can only read its own billing. Requires billing:read on a personal key; developer-app keys are refused.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link BillingSummary}
     * @throws Error When receiving a 401 status code
     * @throws Error When receiving a 403 status code
     * @throws Error When receiving a 429 status code
     * @throws Error When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public BillingSummary get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("401", Error::createFromDiscriminatorValue);
        errorMapping.put("403", Error::createFromDiscriminatorValue);
        errorMapping.put("429", Error::createFromDiscriminatorValue);
        errorMapping.put("500", Error::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, BillingSummary::createFromDiscriminatorValue);
    }
    /**
     * Returns the API key owner&apos;s consumer tier, developer API plan, active subscriptions and the feature keys they are entitled to. The user is always derived from the API key, so a key can only read its own billing. Requires billing:read on a personal key; developer-app keys are refused.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Returns the API key owner&apos;s consumer tier, developer API plan, active subscriptions and the feature keys they are entitled to. The user is always derived from the API key, so a key can only read its own billing. Requires billing:read on a personal key; developer-app keys are refused.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link BillingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BillingRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new BillingRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
    }
}
