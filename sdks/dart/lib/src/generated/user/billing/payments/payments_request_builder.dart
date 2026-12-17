// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import '../../../models/error.dart';
import './payments_get_response.dart';
import './payments_request_builder_get_query_parameters.dart';

/// auto generated
/// Builds and executes requests for operations under \user\billing\payments
class PaymentsRequestBuilder extends BaseRequestBuilder<PaymentsRequestBuilder> {
    /// Clones the requestbuilder.
    @override
    PaymentsRequestBuilder clone() {
        return PaymentsRequestBuilder(pathParameters, requestAdapter);
    }
    /// Instantiates a new [PaymentsRequestBuilder] and sets the default values.
    ///  [pathParameters] Path parameters for the request
    ///  [requestAdapter] The request adapter to use to execute the requests.
    PaymentsRequestBuilder(Map<String, dynamic> pathParameters, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/user/billing/payments{?cursor*,limit*}", pathParameters) ;
    /// Instantiates a new [PaymentsRequestBuilder] and sets the default values.
    ///  [rawUrl] The raw URL to use for the request builder.
    ///  [requestAdapter] The request adapter to use to execute the requests.
    PaymentsRequestBuilder.withUrl(String rawUrl, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/user/billing/payments{?cursor*,limit*}", {RequestInformation.rawUrlKey : rawUrl}) ;
    /// Returns the API key owner's payment history, newest first, with cursor pagination. Provider order and invoice ids are not exposed, and a gift purchase is flagged with isGift without naming the recipient. The user is always derived from the API key. Requires billing:read on a personal key; developer-app keys are refused.
    ///  [requestConfiguration] Configuration for the request such as headers, query parameters, and middleware options.
    Future<PaymentsGetResponse?> getAsync([void Function(RequestConfiguration<PaymentsRequestBuilderGetQueryParameters>)? requestConfiguration]) async {
        var requestInfo = toGetRequestInformation(requestConfiguration);
        final errorMapping = <String, ParsableFactory<Parsable>>{
            '400' :  Error.createFromDiscriminatorValue,
            '401' :  Error.createFromDiscriminatorValue,
            '403' :  Error.createFromDiscriminatorValue,
            '429' :  Error.createFromDiscriminatorValue,
            '500' :  Error.createFromDiscriminatorValue,
        };
        return await requestAdapter.send<PaymentsGetResponse>(requestInfo, PaymentsGetResponse.createFromDiscriminatorValue, errorMapping);
    }
    /// Returns the API key owner's payment history, newest first, with cursor pagination. Provider order and invoice ids are not exposed, and a gift purchase is flagged with isGift without naming the recipient. The user is always derived from the API key. Requires billing:read on a personal key; developer-app keys are refused.
    ///  [requestConfiguration] Configuration for the request such as headers, query parameters, and middleware options.
    RequestInformation toGetRequestInformation([void Function(RequestConfiguration<PaymentsRequestBuilderGetQueryParameters>)? requestConfiguration]) {
        var requestInfo = RequestInformation(httpMethod : HttpMethod.get, urlTemplate : urlTemplate, pathParameters :  pathParameters);
        requestInfo.configure<PaymentsRequestBuilderGetQueryParameters>(requestConfiguration, () => PaymentsRequestBuilderGetQueryParameters());
        requestInfo.headers.put('Accept', 'application/json');
        return requestInfo;
    }
}
