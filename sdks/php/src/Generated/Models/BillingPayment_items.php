<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class BillingPayment_items implements Parsable 
{
    /**
     * @var string|null $amount Line amount in the smallest unit of the currency, as a string.
    */
    private ?string $amount = null;
    
    /**
     * @var string|null $name What was bought, for example "Premium" or "Premium (Annual)". Left out when the product is not in the catalog.
    */
    private ?string $name = null;
    
    /**
     * @var int|null $quantity The quantity property
    */
    private ?int $quantity = null;
    
    /**
     * @var string|null $sku Key of a one-time item, or the payment provider's product id for a plan. Use name to tell plans apart.
    */
    private ?string $sku = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return BillingPayment_items
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): BillingPayment_items {
        return new BillingPayment_items();
    }

    /**
     * Gets the amount property value. Line amount in the smallest unit of the currency, as a string.
     * @return string|null
    */
    public function getAmount(): ?string {
        return $this->amount;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'amount' => fn(ParseNode $n) => $o->setAmount($n->getStringValue()),
            'name' => fn(ParseNode $n) => $o->setName($n->getStringValue()),
            'quantity' => fn(ParseNode $n) => $o->setQuantity($n->getIntegerValue()),
            'sku' => fn(ParseNode $n) => $o->setSku($n->getStringValue()),
        ];
    }

    /**
     * Gets the name property value. What was bought, for example "Premium" or "Premium (Annual)". Left out when the product is not in the catalog.
     * @return string|null
    */
    public function getName(): ?string {
        return $this->name;
    }

    /**
     * Gets the quantity property value. The quantity property
     * @return int|null
    */
    public function getQuantity(): ?int {
        return $this->quantity;
    }

    /**
     * Gets the sku property value. Key of a one-time item, or the payment provider's product id for a plan. Use name to tell plans apart.
     * @return string|null
    */
    public function getSku(): ?string {
        return $this->sku;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('amount', $this->getAmount());
        $writer->writeStringValue('name', $this->getName());
        $writer->writeIntegerValue('quantity', $this->getQuantity());
        $writer->writeStringValue('sku', $this->getSku());
    }

    /**
     * Sets the amount property value. Line amount in the smallest unit of the currency, as a string.
     * @param string|null $value Value to set for the amount property.
    */
    public function setAmount(?string $value): void {
        $this->amount = $value;
    }

    /**
     * Sets the name property value. What was bought, for example "Premium" or "Premium (Annual)". Left out when the product is not in the catalog.
     * @param string|null $value Value to set for the name property.
    */
    public function setName(?string $value): void {
        $this->name = $value;
    }

    /**
     * Sets the quantity property value. The quantity property
     * @param int|null $value Value to set for the quantity property.
    */
    public function setQuantity(?int $value): void {
        $this->quantity = $value;
    }

    /**
     * Sets the sku property value. Key of a one-time item, or the payment provider's product id for a plan. Use name to tell plans apart.
     * @param string|null $value Value to set for the sku property.
    */
    public function setSku(?string $value): void {
        $this->sku = $value;
    }

}
