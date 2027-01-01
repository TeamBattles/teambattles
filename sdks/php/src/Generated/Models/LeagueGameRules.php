<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class LeagueGameRules implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var RosterChangeWindow|null $rosterChangeWindowBefore The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
    */
    private ?RosterChangeWindow $rosterChangeWindowBefore = null;
    
    /**
     * @var string|null $rosterChangeWindowFrom When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
    */
    private ?string $rosterChangeWindowFrom = null;
    
    /**
     * Instantiates a new LeagueGameRules and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LeagueGameRules
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LeagueGameRules {
        return new LeagueGameRules();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'rosterChangeWindowBefore' => fn(ParseNode $n) => $o->setRosterChangeWindowBefore($n->getObjectValue([RosterChangeWindow::class, 'createFromDiscriminatorValue'])),
            'rosterChangeWindowFrom' => fn(ParseNode $n) => $o->setRosterChangeWindowFrom($n->getStringValue()),
        ];
    }

    /**
     * Gets the rosterChangeWindowBefore property value. The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
     * @return RosterChangeWindow|null
    */
    public function getRosterChangeWindowBefore(): ?RosterChangeWindow {
        return $this->rosterChangeWindowBefore;
    }

    /**
     * Gets the rosterChangeWindowFrom property value. When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
     * @return string|null
    */
    public function getRosterChangeWindowFrom(): ?string {
        return $this->rosterChangeWindowFrom;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('rosterChangeWindowBefore', $this->getRosterChangeWindowBefore());
        $writer->writeStringValue('rosterChangeWindowFrom', $this->getRosterChangeWindowFrom());
        $writer->writeAdditionalData($this->getAdditionalData());
    }

    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param array<string,mixed> $value Value to set for the AdditionalData property.
    */
    public function setAdditionalData(?array $value): void {
        $this->additionalData = $value;
    }

    /**
     * Sets the rosterChangeWindowBefore property value. The roster change window that still holds until `rosterChangeWindowFrom`, or null if the saved one counts already. No days mean every day, no hours the whole day, and no time zone UTC.
     * @param RosterChangeWindow|null $value Value to set for the rosterChangeWindowBefore property.
    */
    public function setRosterChangeWindowBefore(?RosterChangeWindow $value): void {
        $this->rosterChangeWindowBefore = $value;
    }

    /**
     * Sets the rosterChangeWindowFrom property value. When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
     * @param string|null $value Value to set for the rosterChangeWindowFrom property.
    */
    public function setRosterChangeWindowFrom(?string $value): void {
        $this->rosterChangeWindowFrom = $value;
    }

}
