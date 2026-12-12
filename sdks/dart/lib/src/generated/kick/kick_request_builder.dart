// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import './streams/streams_request_builder.dart';

/// auto generated
/// Builds and executes requests for operations under \kick
class KickRequestBuilder extends BaseRequestBuilder<KickRequestBuilder> {
    ///  The streams property
    StreamsRequestBuilder get streams {
        return StreamsRequestBuilder(pathParameters, requestAdapter);
    }
    /// Clones the requestbuilder.
    @override
    KickRequestBuilder clone() {
        return KickRequestBuilder(pathParameters, requestAdapter);
    }
    /// Instantiates a new [KickRequestBuilder] and sets the default values.
    ///  [pathParameters] Path parameters for the request
    ///  [requestAdapter] The request adapter to use to execute the requests.
    KickRequestBuilder(Map<String, dynamic> pathParameters, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/kick", pathParameters) ;
    /// Instantiates a new [KickRequestBuilder] and sets the default values.
    ///  [rawUrl] The raw URL to use for the request builder.
    ///  [requestAdapter] The request adapter to use to execute the requests.
    KickRequestBuilder.withUrl(String rawUrl, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/kick", {RequestInformation.rawUrlKey : rawUrl}) ;
}
