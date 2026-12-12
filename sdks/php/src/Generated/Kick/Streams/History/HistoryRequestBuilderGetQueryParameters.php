<?php

namespace TeamBattles\Sdk\Generated\Kick\Streams\History;

/**
 * Returns the streams the Battles Replay Indexer recorded for a Kick channel, with the playlist URL of every recording it found. Provide exactly one of the slug or id query parameters. Public: no API key. A channel that is not indexed yet is added by the lookup and answers with an empty list and the warning_index_just_added warning. Unlike Twitch answers, a recording is located by recording_url (host and path_timestamp are null), title is a string that can be empty rather than null, and the warning_index_outage and warning_history_starts_at_index_start warnings never appear. Answers carry codes and values, never sentences. Successful answers are cached for five minutes.
*/
class HistoryRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $id Kick user id of the broadcaster. Provide exactly one of slug or id.
    */
    public ?string $id = null;
    
    /**
     * @var string|null $slug Channel slug, the name in the channel's kick.com URL; any case. Provide exactly one of slug or id.
    */
    public ?string $slug = null;
    
    /**
     * Instantiates a new HistoryRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $id Kick user id of the broadcaster. Provide exactly one of slug or id.
     * @param string|null $slug Channel slug, the name in the channel's kick.com URL; any case. Provide exactly one of slug or id.
    */
    public function __construct(?string $id = null, ?string $slug = null) {
        $this->id = $id;
        $this->slug = $slug;
    }

}
