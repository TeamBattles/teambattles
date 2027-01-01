<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * The tournament organizer activity feed.
*/
class TournamentActivityFeedResponse implements Parsable 
{
    /**
     * @var array<TournamentActivityEntry>|null $activities Activity entries of this page, newest first.
    */
    private ?array $activities = null;
    
    /**
     * @var int|null $count Number of entries on this page.
    */
    private ?int $count = null;
    
    /**
     * @var bool|null $hasMore Whether there are older entries.
    */
    private ?bool $hasMore = null;
    
    /**
     * @var string|null $nextCursor Send it back as `cursor` for the next page. Null on the last one.
    */
    private ?string $nextCursor = null;
    
    /**
     * @var string|null $timestamp Response generation time (ISO 8601).
    */
    private ?string $timestamp = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return TournamentActivityFeedResponse
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): TournamentActivityFeedResponse {
        return new TournamentActivityFeedResponse();
    }

    /**
     * Gets the activities property value. Activity entries of this page, newest first.
     * @return array<TournamentActivityEntry>|null
    */
    public function getActivities(): ?array {
        return $this->activities;
    }

    /**
     * Gets the count property value. Number of entries on this page.
     * @return int|null
    */
    public function getCount(): ?int {
        return $this->count;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'activities' => fn(ParseNode $n) => $o->setActivities($n->getCollectionOfObjectValues([TournamentActivityEntry::class, 'createFromDiscriminatorValue'])),
            'count' => fn(ParseNode $n) => $o->setCount($n->getIntegerValue()),
            'hasMore' => fn(ParseNode $n) => $o->setHasMore($n->getBooleanValue()),
            'nextCursor' => fn(ParseNode $n) => $o->setNextCursor($n->getStringValue()),
            'timestamp' => fn(ParseNode $n) => $o->setTimestamp($n->getStringValue()),
        ];
    }

    /**
     * Gets the hasMore property value. Whether there are older entries.
     * @return bool|null
    */
    public function getHasMore(): ?bool {
        return $this->hasMore;
    }

    /**
     * Gets the nextCursor property value. Send it back as `cursor` for the next page. Null on the last one.
     * @return string|null
    */
    public function getNextCursor(): ?string {
        return $this->nextCursor;
    }

    /**
     * Gets the timestamp property value. Response generation time (ISO 8601).
     * @return string|null
    */
    public function getTimestamp(): ?string {
        return $this->timestamp;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfObjectValues('activities', $this->getActivities());
        $writer->writeIntegerValue('count', $this->getCount());
        $writer->writeBooleanValue('hasMore', $this->getHasMore());
        $writer->writeStringValue('nextCursor', $this->getNextCursor());
        $writer->writeStringValue('timestamp', $this->getTimestamp());
    }

    /**
     * Sets the activities property value. Activity entries of this page, newest first.
     * @param array<TournamentActivityEntry>|null $value Value to set for the activities property.
    */
    public function setActivities(?array $value): void {
        $this->activities = $value;
    }

    /**
     * Sets the count property value. Number of entries on this page.
     * @param int|null $value Value to set for the count property.
    */
    public function setCount(?int $value): void {
        $this->count = $value;
    }

    /**
     * Sets the hasMore property value. Whether there are older entries.
     * @param bool|null $value Value to set for the hasMore property.
    */
    public function setHasMore(?bool $value): void {
        $this->hasMore = $value;
    }

    /**
     * Sets the nextCursor property value. Send it back as `cursor` for the next page. Null on the last one.
     * @param string|null $value Value to set for the nextCursor property.
    */
    public function setNextCursor(?string $value): void {
        $this->nextCursor = $value;
    }

    /**
     * Sets the timestamp property value. Response generation time (ISO 8601).
     * @param string|null $value Value to set for the timestamp property.
    */
    public function setTimestamp(?string $value): void {
        $this->timestamp = $value;
    }

}
