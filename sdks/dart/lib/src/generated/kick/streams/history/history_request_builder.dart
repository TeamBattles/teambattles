// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';
import '../../../models/error.dart';
import '../../../models/kick_stream_history.dart';
import './history_request_builder_get_query_parameters.dart';

/// auto generated
/// Builds and executes requests for operations under \kick\streams\history
class HistoryRequestBuilder extends BaseRequestBuilder<HistoryRequestBuilder> {
    /// Clones the requestbuilder.
    @override
    HistoryRequestBuilder clone() {
        return HistoryRequestBuilder(pathParameters, requestAdapter);
    }
    /// Instantiates a new [HistoryRequestBuilder] and sets the default values.
    ///  [pathParameters] Path parameters for the request
    ///  [requestAdapter] The request adapter to use to execute the requests.
    HistoryRequestBuilder(Map<String, dynamic> pathParameters, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/kick/streams/history{?id*,slug*}", pathParameters) ;
    /// Instantiates a new [HistoryRequestBuilder] and sets the default values.
    ///  [rawUrl] The raw URL to use for the request builder.
    ///  [requestAdapter] The request adapter to use to execute the requests.
    HistoryRequestBuilder.withUrl(String rawUrl, RequestAdapter requestAdapter) : super(requestAdapter, "{+baseurl}/kick/streams/history{?id*,slug*}", {RequestInformation.rawUrlKey : rawUrl}) ;
    /// Returns the streams the Battles Replay Indexer recorded for a Kick channel, with the playlist URL of every recording it found. Provide exactly one of the slug or id query parameters. Public: no API key. A channel that is not indexed yet is added by the lookup and answers with an empty list and the warning_index_just_added warning. Unlike Twitch answers, a recording is located by recording_url (host and path_timestamp are null), title is a string that can be empty rather than null, and the warning_index_outage and warning_history_starts_at_index_start warnings never appear. Answers carry codes and values, never sentences. Successful answers are cached for five minutes.
    ///  [requestConfiguration] Configuration for the request such as headers, query parameters, and middleware options.
    Future<KickStreamHistory?> getAsync([void Function(RequestConfiguration<HistoryRequestBuilderGetQueryParameters>)? requestConfiguration]) async {
        var requestInfo = toGetRequestInformation(requestConfiguration);
        final errorMapping = <String, ParsableFactory<Parsable>>{
            '400' :  Error.createFromDiscriminatorValue,
            '404' :  Error.createFromDiscriminatorValue,
            '429' :  Error.createFromDiscriminatorValue,
            '503' :  Error.createFromDiscriminatorValue,
        };
        return await requestAdapter.send<KickStreamHistory>(requestInfo, KickStreamHistory.createFromDiscriminatorValue, errorMapping);
    }
    /// Returns the streams the Battles Replay Indexer recorded for a Kick channel, with the playlist URL of every recording it found. Provide exactly one of the slug or id query parameters. Public: no API key. A channel that is not indexed yet is added by the lookup and answers with an empty list and the warning_index_just_added warning. Unlike Twitch answers, a recording is located by recording_url (host and path_timestamp are null), title is a string that can be empty rather than null, and the warning_index_outage and warning_history_starts_at_index_start warnings never appear. Answers carry codes and values, never sentences. Successful answers are cached for five minutes.
    ///  [requestConfiguration] Configuration for the request such as headers, query parameters, and middleware options.
    RequestInformation toGetRequestInformation([void Function(RequestConfiguration<HistoryRequestBuilderGetQueryParameters>)? requestConfiguration]) {
        var requestInfo = RequestInformation(httpMethod : HttpMethod.get, urlTemplate : urlTemplate, pathParameters :  pathParameters);
        requestInfo.configure<HistoryRequestBuilderGetQueryParameters>(requestConfiguration, () => HistoryRequestBuilderGetQueryParameters());
        requestInfo.headers.put('Accept', 'application/json');
        return requestInfo;
    }
}
