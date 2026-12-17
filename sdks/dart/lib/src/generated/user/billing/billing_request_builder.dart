// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import '../../models/billing_summary.dart';
import '../../models/error.dart';
import './payments/payments_request_builder.dart';

/// auto generated
/// Builds and executes requests for operations under \user\billing
class BillingRequestBuilder extends BaseRequestBuilder<BillingRequestBuilder> {
    ///  The payments property
    PaymentsRequestBuilder get payments {
        return PaymentsRequestBuilder(pathParameters, requestAdapter);
    }
    /// Clones the requestbuilder.
    @override
    BillingRequestBuilder clone() {
        return BillingRequestBuilder(pathParameters, requestAdapter);
    }
    /// Instantiates a new [BillingRequestBuilder] and sets the default values.
    ///  [pathParameters] Path parameters for the request
    ///  [requestAdapter] The request adapter to use to execute the requests.
    BillingRequestBuilder(Map<String, dynamic> pathParameters, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/user/billing", pathParameters) ;
    /// Instantiates a new [BillingRequestBuilder] and sets the default values.
    ///  [rawUrl] The raw URL to use for the request builder.
    ///  [requestAdapter] The request adapter to use to execute the requests.
    BillingRequestBuilder.withUrl(String rawUrl, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/user/billing", {RequestInformation.rawUrlKey : rawUrl}) ;
    /// Returns the API key owner's consumer tier, developer API plan, active subscriptions and the feature keys they are entitled to. The user is always derived from the API key, so a key can only read its own billing. Requires billing:read on a personal key; developer-app keys are refused.
    ///  [requestConfiguration] Configuration for the request such as headers, query parameters, and middleware options.
    Future<BillingSummary?> getAsync([void Function(RequestConfiguration<DefaultQueryParameters>)? requestConfiguration]) async {
        var requestInfo = toGetRequestInformation(requestConfiguration);
        final errorMapping = <String, ParsableFactory<Parsable>>{
            '401' :  Error.createFromDiscriminatorValue,
            '403' :  Error.createFromDiscriminatorValue,
            '429' :  Error.createFromDiscriminatorValue,
            '500' :  Error.createFromDiscriminatorValue,
        };
        return await requestAdapter.send<BillingSummary>(requestInfo, BillingSummary.createFromDiscriminatorValue, errorMapping);
    }
    /// Returns the API key owner's consumer tier, developer API plan, active subscriptions and the feature keys they are entitled to. The user is always derived from the API key, so a key can only read its own billing. Requires billing:read on a personal key; developer-app keys are refused.
    ///  [requestConfiguration] Configuration for the request such as headers, query parameters, and middleware options.
    RequestInformation toGetRequestInformation([void Function(RequestConfiguration<DefaultQueryParameters>)? requestConfiguration]) {
        var requestInfo = RequestInformation(httpMethod : HttpMethod.get, urlTemplate : urlTemplate, pathParameters :  pathParameters);
        requestInfo.configure<DefaultQueryParameters>(requestConfiguration, () => DefaultQueryParameters());
        requestInfo.headers.put('Accept', 'application/json');
        return requestInfo;
    }
}
