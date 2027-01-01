<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * One payment made by the API key owner.
*/
class BillingPayment implements Parsable 
{
    /**
     * @var string|null $amount Total amount in the smallest unit of the currency, as a string: "1999" is 19.99 USD.
    */
    private ?string $amount = null;
    
    /**
     * @var string|null $createdAt ISO 8601 timestamp.
    */
    private ?string $createdAt = null;
    
    /**
     * @var string|null $currency ISO 4217 currency code.
    */
    private ?string $currency = null;
    
    /**
     * @var string|null $id Payment ID.
    */
    private ?string $id = null;
    
    /**
     * @var bool|null $isGift True when the owner bought this for another user. The recipient is not disclosed.
    */
    private ?bool $isGift = null;
    
    /**
     * @var array<BillingPayment_items>|null $items The items property
    */
    private ?array $items = null;
    
    /**
     * @var string|null $paymentMethod The paymentMethod property
    */
    private ?string $paymentMethod = null;
    
    /**
     * @var BillingPayment_status|null $status The status property
    */
    private ?BillingPayment_status $status = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return BillingPayment
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): BillingPayment {
        return new BillingPayment();
    }

    /**
     * Gets the amount property value. Total amount in the smallest unit of the currency, as a string: "1999" is 19.99 USD.
     * @return string|null
    */
    public function getAmount(): ?string {
        return $this->amount;
    }

    /**
     * Gets the createdAt property value. ISO 8601 timestamp.
     * @return string|null
    */
    public function getCreatedAt(): ?string {
        return $this->createdAt;
    }

    /**
     * Gets the currency property value. ISO 4217 currency code.
     * @return string|null
    */
    public function getCurrency(): ?string {
        return $this->currency;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'amount' => fn(ParseNode $n) => $o->setAmount($n->getStringValue()),
            'createdAt' => fn(ParseNode $n) => $o->setCreatedAt($n->getStringValue()),
            'currency' => fn(ParseNode $n) => $o->setCurrency($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'isGift' => fn(ParseNode $n) => $o->setIsGift($n->getBooleanValue()),
            'items' => fn(ParseNode $n) => $o->setItems($n->getCollectionOfObjectValues([BillingPayment_items::class, 'createFromDiscriminatorValue'])),
            'paymentMethod' => fn(ParseNode $n) => $o->setPaymentMethod($n->getStringValue()),
            'status' => fn(ParseNode $n) => $o->setStatus($n->getEnumValue(BillingPayment_status::class)),
        ];
    }

    /**
     * Gets the id property value. Payment ID.
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the isGift property value. True when the owner bought this for another user. The recipient is not disclosed.
     * @return bool|null
    */
    public function getIsGift(): ?bool {
        return $this->isGift;
    }

    /**
     * Gets the items property value. The items property
     * @return array<BillingPayment_items>|null
    */
    public function getItems(): ?array {
        return $this->items;
    }

    /**
     * Gets the paymentMethod property value. The paymentMethod property
     * @return string|null
    */
    public function getPaymentMethod(): ?string {
        return $this->paymentMethod;
    }

    /**
     * Gets the status property value. The status property
     * @return BillingPayment_status|null
    */
    public function getStatus(): ?BillingPayment_status {
        return $this->status;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('amount', $this->getAmount());
        $writer->writeStringValue('createdAt', $this->getCreatedAt());
        $writer->writeStringValue('currency', $this->getCurrency());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeBooleanValue('isGift', $this->getIsGift());
        $writer->writeCollectionOfObjectValues('items', $this->getItems());
        $writer->writeStringValue('paymentMethod', $this->getPaymentMethod());
        $writer->writeEnumValue('status', $this->getStatus());
    }

    /**
     * Sets the amount property value. Total amount in the smallest unit of the currency, as a string: "1999" is 19.99 USD.
     * @param string|null $value Value to set for the amount property.
    */
    public function setAmount(?string $value): void {
        $this->amount = $value;
    }

    /**
     * Sets the createdAt property value. ISO 8601 timestamp.
     * @param string|null $value Value to set for the createdAt property.
    */
    public function setCreatedAt(?string $value): void {
        $this->createdAt = $value;
    }

    /**
     * Sets the currency property value. ISO 4217 currency code.
     * @param string|null $value Value to set for the currency property.
    */
    public function setCurrency(?string $value): void {
        $this->currency = $value;
    }

    /**
     * Sets the id property value. Payment ID.
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the isGift property value. True when the owner bought this for another user. The recipient is not disclosed.
     * @param bool|null $value Value to set for the isGift property.
    */
    public function setIsGift(?bool $value): void {
        $this->isGift = $value;
    }

    /**
     * Sets the items property value. The items property
     * @param array<BillingPayment_items>|null $value Value to set for the items property.
    */
    public function setItems(?array $value): void {
        $this->items = $value;
    }

    /**
     * Sets the paymentMethod property value. The paymentMethod property
     * @param string|null $value Value to set for the paymentMethod property.
    */
    public function setPaymentMethod(?string $value): void {
        $this->paymentMethod = $value;
    }

    /**
     * Sets the status property value. The status property
     * @param BillingPayment_status|null $value Value to set for the status property.
    */
    public function setStatus(?BillingPayment_status $value): void {
        $this->status = $value;
    }

}
