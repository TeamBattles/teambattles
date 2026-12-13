<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class KickStreamSignalsResult_rejected implements Parsable 
{
    /**
     * @var string|null $code Why: error_kick_channel_not_found or error_stream_index_add_limit.
    */
    private ?string $code = null;
    
    /**
     * @var string|null $id Kick user id as sent; exactly one of id and slug is present.
    */
    private ?string $id = null;
    
    /**
     * @var string|null $slug Channel slug as sent, in lower case; exactly one of id and slug is present.
    */
    private ?string $slug = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return KickStreamSignalsResult_rejected
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): KickStreamSignalsResult_rejected {
        return new KickStreamSignalsResult_rejected();
    }

    /**
     * Gets the code property value. Why: error_kick_channel_not_found or error_stream_index_add_limit.
     * @return string|null
    */
    public function getCode(): ?string {
        return $this->code;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'code' => fn(ParseNode $n) => $o->setCode($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'slug' => fn(ParseNode $n) => $o->setSlug($n->getStringValue()),
        ];
    }

    /**
     * Gets the id property value. Kick user id as sent; exactly one of id and slug is present.
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the slug property value. Channel slug as sent, in lower case; exactly one of id and slug is present.
     * @return string|null
    */
    public function getSlug(): ?string {
        return $this->slug;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('code', $this->getCode());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeStringValue('slug', $this->getSlug());
    }

    /**
     * Sets the code property value. Why: error_kick_channel_not_found or error_stream_index_add_limit.
     * @param string|null $value Value to set for the code property.
    */
    public function setCode(?string $value): void {
        $this->code = $value;
    }

    /**
     * Sets the id property value. Kick user id as sent; exactly one of id and slug is present.
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the slug property value. Channel slug as sent, in lower case; exactly one of id and slug is present.
     * @param string|null $value Value to set for the slug property.
    */
    public function setSlug(?string $value): void {
        $this->slug = $value;
    }

}
