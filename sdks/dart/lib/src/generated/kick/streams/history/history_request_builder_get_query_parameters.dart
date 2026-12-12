// ignore_for_file: type=lint
import 'package:microsoft_kiota_abstractions/microsoft_kiota_abstractions.dart';

/// auto generated
/// Returns the streams the Battles Replay Indexer recorded for a Kick channel, with the playlist URL of every recording it found. Provide exactly one of the slug or id query parameters. Public: no API key. A channel that is not indexed yet is added by the lookup and answers with an empty list and the warning_index_just_added warning. Unlike Twitch answers, a recording is located by recording_url (host and path_timestamp are null), title is a string that can be empty rather than null, and the warning_index_outage and warning_history_starts_at_index_start warnings never appear. Answers carry codes and values, never sentences. Successful answers are cached for five minutes.
class HistoryRequestBuilderGetQueryParameters implements AbstractQueryParameters {
    ///  Kick user id of the broadcaster. Provide exactly one of slug or id.
    String? id;
    ///  Channel slug, the name in the channel's kick.com URL; any case. Provide exactly one of slug or id.
    String? slug;
    /// Extracts the query parameters into a map for the URI template parsing.
    @override
    Map<String, dynamic> toMap() {
        return {
            'id' : id,
            'slug' : slug,
        };
    }
}
