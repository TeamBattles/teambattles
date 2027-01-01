<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class ApplyRuleTemplateResponse implements Parsable 
{
    /**
     * @var string|null $rosterChangeWindowFrom When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
    */
    private ?string $rosterChangeWindowFrom = null;
    
    /**
     * @var string|null $rulesId The rulesId property
    */
    private ?string $rulesId = null;
    
    /**
     * @var bool|null $success The success property
    */
    private ?bool $success = null;
    
    /**
     * @var string|null $timestamp The timestamp property
    */
    private ?string $timestamp = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ApplyRuleTemplateResponse
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ApplyRuleTemplateResponse {
        return new ApplyRuleTemplateResponse();
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'rosterChangeWindowFrom' => fn(ParseNode $n) => $o->setRosterChangeWindowFrom($n->getStringValue()),
            'rulesId' => fn(ParseNode $n) => $o->setRulesId($n->getStringValue()),
            'success' => fn(ParseNode $n) => $o->setSuccess($n->getBooleanValue()),
            'timestamp' => fn(ParseNode $n) => $o->setTimestamp($n->getStringValue()),
        ];
    }

    /**
     * Gets the rosterChangeWindowFrom property value. When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
     * @return string|null
    */
    public function getRosterChangeWindowFrom(): ?string {
        return $this->rosterChangeWindowFrom;
    }

    /**
     * Gets the rulesId property value. The rulesId property
     * @return string|null
    */
    public function getRulesId(): ?string {
        return $this->rulesId;
    }

    /**
     * Gets the success property value. The success property
     * @return bool|null
    */
    public function getSuccess(): ?bool {
        return $this->success;
    }

    /**
     * Gets the timestamp property value. The timestamp property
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
        $writer->writeStringValue('rosterChangeWindowFrom', $this->getRosterChangeWindowFrom());
        $writer->writeStringValue('rulesId', $this->getRulesId());
        $writer->writeBooleanValue('success', $this->getSuccess());
        $writer->writeStringValue('timestamp', $this->getTimestamp());
    }

    /**
     * Sets the rosterChangeWindowFrom property value. When the saved roster change window starts to count (ISO 8601). Null if it counts already. Without the Premium plan of the league's owner, other days or hours count only after the ones before have come around once more.
     * @param string|null $value Value to set for the rosterChangeWindowFrom property.
    */
    public function setRosterChangeWindowFrom(?string $value): void {
        $this->rosterChangeWindowFrom = $value;
    }

    /**
     * Sets the rulesId property value. The rulesId property
     * @param string|null $value Value to set for the rulesId property.
    */
    public function setRulesId(?string $value): void {
        $this->rulesId = $value;
    }

    /**
     * Sets the success property value. The success property
     * @param bool|null $value Value to set for the success property.
    */
    public function setSuccess(?bool $value): void {
        $this->success = $value;
    }

    /**
     * Sets the timestamp property value. The timestamp property
     * @param string|null $value Value to set for the timestamp property.
    */
    public function setTimestamp(?string $value): void {
        $this->timestamp = $value;
    }

}
