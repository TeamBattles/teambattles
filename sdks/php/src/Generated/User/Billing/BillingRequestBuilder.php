<?php

namespace TeamBattles\Sdk\Generated\User\Billing;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use TeamBattles\Sdk\Generated\Models\BillingSummary;
use TeamBattles\Sdk\Generated\Models\Error;
use TeamBattles\Sdk\Generated\User\Billing\Payments\PaymentsRequestBuilder;

/**
 * Builds and executes requests for operations under /user/billing
*/
class BillingRequestBuilder extends BaseRequestBuilder 
{
    /**
     * The payments property
    */
    public function payments(): PaymentsRequestBuilder {
        return new PaymentsRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * Instantiates a new BillingRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/user/billing');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Returns the API key owner's consumer tier, developer API plan, active subscriptions and the feature keys they are entitled to. The user is always derived from the API key, so a key can only read its own billing. Requires billing:read on a personal key; developer-app keys are refused.
     * @param BillingRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<BillingSummary|null>
     * @throws Exception
    */
    public function get(?BillingRequestBuilderGetRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toGetRequestInformation($requestConfiguration);
        $errorMappings = [
                '401' => [Error::class, 'createFromDiscriminatorValue'],
                '403' => [Error::class, 'createFromDiscriminatorValue'],
                '429' => [Error::class, 'createFromDiscriminatorValue'],
                '500' => [Error::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [BillingSummary::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Returns the API key owner's consumer tier, developer API plan, active subscriptions and the feature keys they are entitled to. The user is always derived from the API key, so a key can only read its own billing. Requires billing:read on a personal key; developer-app keys are refused.
     * @param BillingRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toGetRequestInformation(?BillingRequestBuilderGetRequestConfiguration $requestConfiguration = null): RequestInformation {
        $requestInfo = new RequestInformation();
        $requestInfo->urlTemplate = $this->urlTemplate;
        $requestInfo->pathParameters = $this->pathParameters;
        $requestInfo->httpMethod = HttpMethod::GET;
        if ($requestConfiguration !== null) {
            $requestInfo->addHeaders($requestConfiguration->headers);
            $requestInfo->addRequestOptions(...$requestConfiguration->options);
        }
        $requestInfo->tryAddHeader('Accept', "application/json");
        return $requestInfo;
    }

    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param string $rawUrl The raw URL to use for the request builder.
     * @return BillingRequestBuilder
    */
    public function withUrl(string $rawUrl): BillingRequestBuilder {
        return new BillingRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
