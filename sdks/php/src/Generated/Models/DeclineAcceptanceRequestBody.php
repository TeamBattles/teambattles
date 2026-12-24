<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * Declines a pending match acceptance as the API key owner.
*/
class DeclineAcceptanceRequestBody implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $responseMessage Optional message sent to the declined team (up to 1000 characters).
    */
    private ?string $responseMessage = null;
    
    /**
     * Instantiates a new DeclineAcceptanceRequestBody and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DeclineAcceptanceRequestBody
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DeclineAcceptanceRequestBody {
        return new DeclineAcceptanceRequestBody();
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
            'responseMessage' => fn(ParseNode $n) => $o->setResponseMessage($n->getStringValue()),
        ];
    }

    /**
     * Gets the responseMessage property value. Optional message sent to the declined team (up to 1000 characters).
     * @return string|null
    */
    public function getResponseMessage(): ?string {
        return $this->responseMessage;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('responseMessage', $this->getResponseMessage());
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
     * Sets the responseMessage property value. Optional message sent to the declined team (up to 1000 characters).
     * @param string|null $value Value to set for the responseMessage property.
    */
    public function setResponseMessage(?string $value): void {
        $this->responseMessage = $value;
    }

}
