<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * Game rules and points config for a league.
*/
class LeagueRules implements Parsable 
{
    /**
     * @var LeagueGameRules|null $rules Game rules document for the league + game, or null if unset.
    */
    private ?LeagueGameRules $rules = null;
    
    /**
     * @var string|null $timestamp Response generation time (ISO 8601).
    */
    private ?string $timestamp = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LeagueRules
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LeagueRules {
        return new LeagueRules();
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'rules' => fn(ParseNode $n) => $o->setRules($n->getObjectValue([LeagueGameRules::class, 'createFromDiscriminatorValue'])),
            'timestamp' => fn(ParseNode $n) => $o->setTimestamp($n->getStringValue()),
        ];
    }

    /**
     * Gets the rules property value. Game rules document for the league + game, or null if unset.
     * @return LeagueGameRules|null
    */
    public function getRules(): ?LeagueGameRules {
        return $this->rules;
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
        $writer->writeObjectValue('rules', $this->getRules());
        $writer->writeStringValue('timestamp', $this->getTimestamp());
    }

    /**
     * Sets the rules property value. Game rules document for the league + game, or null if unset.
     * @param LeagueGameRules|null $value Value to set for the rules property.
    */
    public function setRules(?LeagueGameRules $value): void {
        $this->rules = $value;
    }

    /**
     * Sets the timestamp property value. Response generation time (ISO 8601).
     * @param string|null $value Value to set for the timestamp property.
    */
    public function setTimestamp(?string $value): void {
        $this->timestamp = $value;
    }

}
