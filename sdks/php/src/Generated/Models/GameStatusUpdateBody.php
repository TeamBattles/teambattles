<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * Request body for updating a match's lifecycle status.
*/
class GameStatusUpdateBody implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $status Target status. Allowed transitions: ACCEPTED -> CANCELLED, READY -> IN_PROGRESS|CANCELLED, IN_PROGRESS -> COMPLETED|CANCELLED. COMPLETED is not accepted directly (matches complete automatically once scores are confirmed).
    */
    private ?string $status = null;
    
    /**
     * Instantiates a new GameStatusUpdateBody and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return GameStatusUpdateBody
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): GameStatusUpdateBody {
        return new GameStatusUpdateBody();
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
            'status' => fn(ParseNode $n) => $o->setStatus($n->getStringValue()),
        ];
    }

    /**
     * Gets the status property value. Target status. Allowed transitions: ACCEPTED -> CANCELLED, READY -> IN_PROGRESS|CANCELLED, IN_PROGRESS -> COMPLETED|CANCELLED. COMPLETED is not accepted directly (matches complete automatically once scores are confirmed).
     * @return string|null
    */
    public function getStatus(): ?string {
        return $this->status;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('status', $this->getStatus());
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
     * Sets the status property value. Target status. Allowed transitions: ACCEPTED -> CANCELLED, READY -> IN_PROGRESS|CANCELLED, IN_PROGRESS -> COMPLETED|CANCELLED. COMPLETED is not accepted directly (matches complete automatically once scores are confirmed).
     * @param string|null $value Value to set for the status property.
    */
    public function setStatus(?string $value): void {
        $this->status = $value;
    }

}
