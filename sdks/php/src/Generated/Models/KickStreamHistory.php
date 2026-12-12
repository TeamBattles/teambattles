<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * A Kick channel's recorded stream history from the Battles Replay Indexer.
*/
class KickStreamHistory implements Parsable 
{
    /**
     * @var string|null $broadcaster_id Kick user id of the broadcaster, the key the index uses.
    */
    private ?string $broadcaster_id = null;
    
    /**
     * @var string|null $broadcaster_login Channel slug, lower case, as the index last saw it.
    */
    private ?string $broadcaster_login = null;
    
    /**
     * @var string|null $indexed_since When the index started recording this channel (ISO 8601).
    */
    private ?string $indexed_since = null;
    
    /**
     * @var string|null $platform Always kick.
    */
    private ?string $platform = null;
    
    /**
     * @var array<KickRecordedStream>|null $streams Recorded streams, newest first.
    */
    private ?array $streams = null;
    
    /**
     * @var string|null $timestamp Response generation time (ISO 8601).
    */
    private ?string $timestamp = null;
    
    /**
     * @var array<StreamIndexWarning>|null $warnings Coverage warnings, each a code with its values. warning_index_outage and warning_history_starts_at_index_start never appear on Kick.
    */
    private ?array $warnings = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return KickStreamHistory
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): KickStreamHistory {
        return new KickStreamHistory();
    }

    /**
     * Gets the broadcaster_id property value. Kick user id of the broadcaster, the key the index uses.
     * @return string|null
    */
    public function getBroadcasterId(): ?string {
        return $this->broadcaster_id;
    }

    /**
     * Gets the broadcaster_login property value. Channel slug, lower case, as the index last saw it.
     * @return string|null
    */
    public function getBroadcasterLogin(): ?string {
        return $this->broadcaster_login;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'broadcaster_id' => fn(ParseNode $n) => $o->setBroadcasterId($n->getStringValue()),
            'broadcaster_login' => fn(ParseNode $n) => $o->setBroadcasterLogin($n->getStringValue()),
            'indexed_since' => fn(ParseNode $n) => $o->setIndexedSince($n->getStringValue()),
            'platform' => fn(ParseNode $n) => $o->setPlatform($n->getStringValue()),
            'streams' => fn(ParseNode $n) => $o->setStreams($n->getCollectionOfObjectValues([KickRecordedStream::class, 'createFromDiscriminatorValue'])),
            'timestamp' => fn(ParseNode $n) => $o->setTimestamp($n->getStringValue()),
            'warnings' => fn(ParseNode $n) => $o->setWarnings($n->getCollectionOfObjectValues([StreamIndexWarning::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the indexed_since property value. When the index started recording this channel (ISO 8601).
     * @return string|null
    */
    public function getIndexedSince(): ?string {
        return $this->indexed_since;
    }

    /**
     * Gets the platform property value. Always kick.
     * @return string|null
    */
    public function getPlatform(): ?string {
        return $this->platform;
    }

    /**
     * Gets the streams property value. Recorded streams, newest first.
     * @return array<KickRecordedStream>|null
    */
    public function getStreams(): ?array {
        return $this->streams;
    }

    /**
     * Gets the timestamp property value. Response generation time (ISO 8601).
     * @return string|null
    */
    public function getTimestamp(): ?string {
        return $this->timestamp;
    }

    /**
     * Gets the warnings property value. Coverage warnings, each a code with its values. warning_index_outage and warning_history_starts_at_index_start never appear on Kick.
     * @return array<StreamIndexWarning>|null
    */
    public function getWarnings(): ?array {
        return $this->warnings;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('broadcaster_id', $this->getBroadcasterId());
        $writer->writeStringValue('broadcaster_login', $this->getBroadcasterLogin());
        $writer->writeStringValue('indexed_since', $this->getIndexedSince());
        $writer->writeStringValue('platform', $this->getPlatform());
        $writer->writeCollectionOfObjectValues('streams', $this->getStreams());
        $writer->writeStringValue('timestamp', $this->getTimestamp());
        $writer->writeCollectionOfObjectValues('warnings', $this->getWarnings());
    }

    /**
     * Sets the broadcaster_id property value. Kick user id of the broadcaster, the key the index uses.
     * @param string|null $value Value to set for the broadcaster_id property.
    */
    public function setBroadcasterId(?string $value): void {
        $this->broadcaster_id = $value;
    }

    /**
     * Sets the broadcaster_login property value. Channel slug, lower case, as the index last saw it.
     * @param string|null $value Value to set for the broadcaster_login property.
    */
    public function setBroadcasterLogin(?string $value): void {
        $this->broadcaster_login = $value;
    }

    /**
     * Sets the indexed_since property value. When the index started recording this channel (ISO 8601).
     * @param string|null $value Value to set for the indexed_since property.
    */
    public function setIndexedSince(?string $value): void {
        $this->indexed_since = $value;
    }

    /**
     * Sets the platform property value. Always kick.
     * @param string|null $value Value to set for the platform property.
    */
    public function setPlatform(?string $value): void {
        $this->platform = $value;
    }

    /**
     * Sets the streams property value. Recorded streams, newest first.
     * @param array<KickRecordedStream>|null $value Value to set for the streams property.
    */
    public function setStreams(?array $value): void {
        $this->streams = $value;
    }

    /**
     * Sets the timestamp property value. Response generation time (ISO 8601).
     * @param string|null $value Value to set for the timestamp property.
    */
    public function setTimestamp(?string $value): void {
        $this->timestamp = $value;
    }

    /**
     * Sets the warnings property value. Coverage warnings, each a code with its values. warning_index_outage and warning_history_starts_at_index_start never appear on Kick.
     * @param array<StreamIndexWarning>|null $value Value to set for the warnings property.
    */
    public function setWarnings(?array $value): void {
        $this->warnings = $value;
    }

}
