<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

/**
 * The participant row created (or reused) by an entry or application.
*/
class TournamentTeamEntryResponse implements Parsable 
{
    /**
     * @var string|null $participantId The team's participant ID. This is the handle the check-in and withdraw endpoints are keyed by, so store it - it is otherwise only rediscoverable through GET /tournaments/{identifier}/me.
    */
    private ?string $participantId = null;
    
    /**
     * @var array<string>|null $skippedUserIds Users of the roster who were left out because they are already on another roster in this tournament. Empty when everybody was entered.
    */
    private ?array $skippedUserIds = null;
    
    /**
     * @var string|null $timestamp Response generation time (ISO 8601).
    */
    private ?string $timestamp = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return TournamentTeamEntryResponse
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): TournamentTeamEntryResponse {
        return new TournamentTeamEntryResponse();
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'participantId' => fn(ParseNode $n) => $o->setParticipantId($n->getStringValue()),
            'skippedUserIds' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setSkippedUserIds($val);
            },
            'timestamp' => fn(ParseNode $n) => $o->setTimestamp($n->getStringValue()),
        ];
    }

    /**
     * Gets the participantId property value. The team's participant ID. This is the handle the check-in and withdraw endpoints are keyed by, so store it - it is otherwise only rediscoverable through GET /tournaments/{identifier}/me.
     * @return string|null
    */
    public function getParticipantId(): ?string {
        return $this->participantId;
    }

    /**
     * Gets the skippedUserIds property value. Users of the roster who were left out because they are already on another roster in this tournament. Empty when everybody was entered.
     * @return array<string>|null
    */
    public function getSkippedUserIds(): ?array {
        return $this->skippedUserIds;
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
        $writer->writeStringValue('participantId', $this->getParticipantId());
        $writer->writeCollectionOfPrimitiveValues('skippedUserIds', $this->getSkippedUserIds());
        $writer->writeStringValue('timestamp', $this->getTimestamp());
    }

    /**
     * Sets the participantId property value. The team's participant ID. This is the handle the check-in and withdraw endpoints are keyed by, so store it - it is otherwise only rediscoverable through GET /tournaments/{identifier}/me.
     * @param string|null $value Value to set for the participantId property.
    */
    public function setParticipantId(?string $value): void {
        $this->participantId = $value;
    }

    /**
     * Sets the skippedUserIds property value. Users of the roster who were left out because they are already on another roster in this tournament. Empty when everybody was entered.
     * @param array<string>|null $value Value to set for the skippedUserIds property.
    */
    public function setSkippedUserIds(?array $value): void {
        $this->skippedUserIds = $value;
    }

    /**
     * Sets the timestamp property value. Response generation time (ISO 8601).
     * @param string|null $value Value to set for the timestamp property.
    */
    public function setTimestamp(?string $value): void {
        $this->timestamp = $value;
    }

}
