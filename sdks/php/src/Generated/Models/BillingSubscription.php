<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * One of the API key owner's active subscriptions.
*/
class BillingSubscription implements Parsable 
{
    /**
     * @var BillingAssignedOrg|null $assignedOrg Organization this subscription's tier is assigned to, if any.
    */
    private ?BillingAssignedOrg $assignedOrg = null;
    
    /**
     * @var BillingSubscription_category|null $category Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
    */
    private ?BillingSubscription_category $category = null;
    
    /**
     * @var string|null $currentPeriodEnd End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
    */
    private ?string $currentPeriodEnd = null;
    
    /**
     * @var string|null $endsAt When the subscription ends (ISO 8601). Null while it renews automatically.
    */
    private ?string $endsAt = null;
    
    /**
     * @var string|null $id Subscription ID at the payment provider.
    */
    private ?string $id = null;
    
    /**
     * @var string|null $interval Billing interval: month or year. Null when the plan has none (for example Enterprise).
    */
    private ?string $interval = null;
    
    /**
     * @var string|null $startedAt ISO 8601 timestamp.
    */
    private ?string $startedAt = null;
    
    /**
     * @var BillingSubscription_status|null $status active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
    */
    private ?BillingSubscription_status $status = null;
    
    /**
     * @var string|null $tier Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
    */
    private ?string $tier = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return BillingSubscription
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): BillingSubscription {
        return new BillingSubscription();
    }

    /**
     * Gets the assignedOrg property value. Organization this subscription's tier is assigned to, if any.
     * @return BillingAssignedOrg|null
    */
    public function getAssignedOrg(): ?BillingAssignedOrg {
        return $this->assignedOrg;
    }

    /**
     * Gets the category property value. Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
     * @return BillingSubscription_category|null
    */
    public function getCategory(): ?BillingSubscription_category {
        return $this->category;
    }

    /**
     * Gets the currentPeriodEnd property value. End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
     * @return string|null
    */
    public function getCurrentPeriodEnd(): ?string {
        return $this->currentPeriodEnd;
    }

    /**
     * Gets the endsAt property value. When the subscription ends (ISO 8601). Null while it renews automatically.
     * @return string|null
    */
    public function getEndsAt(): ?string {
        return $this->endsAt;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'assignedOrg' => fn(ParseNode $n) => $o->setAssignedOrg($n->getObjectValue([BillingAssignedOrg::class, 'createFromDiscriminatorValue'])),
            'category' => fn(ParseNode $n) => $o->setCategory($n->getEnumValue(BillingSubscription_category::class)),
            'currentPeriodEnd' => fn(ParseNode $n) => $o->setCurrentPeriodEnd($n->getStringValue()),
            'endsAt' => fn(ParseNode $n) => $o->setEndsAt($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'interval' => fn(ParseNode $n) => $o->setInterval($n->getStringValue()),
            'startedAt' => fn(ParseNode $n) => $o->setStartedAt($n->getStringValue()),
            'status' => fn(ParseNode $n) => $o->setStatus($n->getEnumValue(BillingSubscription_status::class)),
            'tier' => fn(ParseNode $n) => $o->setTier($n->getStringValue()),
        ];
    }

    /**
     * Gets the id property value. Subscription ID at the payment provider.
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the interval property value. Billing interval: month or year. Null when the plan has none (for example Enterprise).
     * @return string|null
    */
    public function getInterval(): ?string {
        return $this->interval;
    }

    /**
     * Gets the startedAt property value. ISO 8601 timestamp.
     * @return string|null
    */
    public function getStartedAt(): ?string {
        return $this->startedAt;
    }

    /**
     * Gets the status property value. active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
     * @return BillingSubscription_status|null
    */
    public function getStatus(): ?BillingSubscription_status {
        return $this->status;
    }

    /**
     * Gets the tier property value. Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
     * @return string|null
    */
    public function getTier(): ?string {
        return $this->tier;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('assignedOrg', $this->getAssignedOrg());
        $writer->writeEnumValue('category', $this->getCategory());
        $writer->writeStringValue('currentPeriodEnd', $this->getCurrentPeriodEnd());
        $writer->writeStringValue('endsAt', $this->getEndsAt());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeStringValue('interval', $this->getInterval());
        $writer->writeStringValue('startedAt', $this->getStartedAt());
        $writer->writeEnumValue('status', $this->getStatus());
        $writer->writeStringValue('tier', $this->getTier());
    }

    /**
     * Sets the assignedOrg property value. Organization this subscription's tier is assigned to, if any.
     * @param BillingAssignedOrg|null $value Value to set for the assignedOrg property.
    */
    public function setAssignedOrg(?BillingAssignedOrg $value): void {
        $this->assignedOrg = $value;
    }

    /**
     * Sets the category property value. Billing axis: consumer (account tier) or developer (API plan for developer-app keys, webhooks and writes).
     * @param BillingSubscription_category|null $value Value to set for the category property.
    */
    public function setCategory(?BillingSubscription_category $value): void {
        $this->category = $value;
    }

    /**
     * Sets the currentPeriodEnd property value. End of the current billing period (ISO 8601): the next renewal, or the end date when non_renewing.
     * @param string|null $value Value to set for the currentPeriodEnd property.
    */
    public function setCurrentPeriodEnd(?string $value): void {
        $this->currentPeriodEnd = $value;
    }

    /**
     * Sets the endsAt property value. When the subscription ends (ISO 8601). Null while it renews automatically.
     * @param string|null $value Value to set for the endsAt property.
    */
    public function setEndsAt(?string $value): void {
        $this->endsAt = $value;
    }

    /**
     * Sets the id property value. Subscription ID at the payment provider.
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the interval property value. Billing interval: month or year. Null when the plan has none (for example Enterprise).
     * @param string|null $value Value to set for the interval property.
    */
    public function setInterval(?string $value): void {
        $this->interval = $value;
    }

    /**
     * Sets the startedAt property value. ISO 8601 timestamp.
     * @param string|null $value Value to set for the startedAt property.
    */
    public function setStartedAt(?string $value): void {
        $this->startedAt = $value;
    }

    /**
     * Sets the status property value. active renews automatically, trialing is in a free trial, and non_renewing is cancelled but still active until endsAt.
     * @param BillingSubscription_status|null $value Value to set for the status property.
    */
    public function setStatus(?BillingSubscription_status $value): void {
        $this->status = $value;
    }

    /**
     * Sets the tier property value. Plan tier: basic, standard or premium for consumer subscriptions; pro, studio or enterprise for developer subscriptions. Null when the product is not in the catalog.
     * @param string|null $value Value to set for the tier property.
    */
    public function setTier(?string $value): void {
        $this->tier = $value;
    }

}
