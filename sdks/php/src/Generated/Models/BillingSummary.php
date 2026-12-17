<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * The API key owner's billing state.
*/
class BillingSummary implements Parsable 
{
    /**
     * @var BillingSummary_developerPlan|null $developerPlan The owner's API plan. api_free means no developer subscription.
    */
    private ?BillingSummary_developerPlan $developerPlan = null;
    
    /**
     * @var BillingEntitlements|null $entitlements Feature keys the owner is entitled to.
    */
    private ?BillingEntitlements $entitlements = null;
    
    /**
     * @var array<BillingSubscription>|null $subscriptions Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
    */
    private ?array $subscriptions = null;
    
    /**
     * @var BillingSummary_tier|null $tier The owner's effective consumer tier, including any active referral trial. default means no paid tier.
    */
    private ?BillingSummary_tier $tier = null;
    
    /**
     * @var string|null $timestamp ISO 8601 timestamp.
    */
    private ?string $timestamp = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return BillingSummary
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): BillingSummary {
        return new BillingSummary();
    }

    /**
     * Gets the developerPlan property value. The owner's API plan. api_free means no developer subscription.
     * @return BillingSummary_developerPlan|null
    */
    public function getDeveloperPlan(): ?BillingSummary_developerPlan {
        return $this->developerPlan;
    }

    /**
     * Gets the entitlements property value. Feature keys the owner is entitled to.
     * @return BillingEntitlements|null
    */
    public function getEntitlements(): ?BillingEntitlements {
        return $this->entitlements;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'developerPlan' => fn(ParseNode $n) => $o->setDeveloperPlan($n->getEnumValue(BillingSummary_developerPlan::class)),
            'entitlements' => fn(ParseNode $n) => $o->setEntitlements($n->getObjectValue([BillingEntitlements::class, 'createFromDiscriminatorValue'])),
            'subscriptions' => fn(ParseNode $n) => $o->setSubscriptions($n->getCollectionOfObjectValues([BillingSubscription::class, 'createFromDiscriminatorValue'])),
            'tier' => fn(ParseNode $n) => $o->setTier($n->getEnumValue(BillingSummary_tier::class)),
            'timestamp' => fn(ParseNode $n) => $o->setTimestamp($n->getStringValue()),
        ];
    }

    /**
     * Gets the subscriptions property value. Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
     * @return array<BillingSubscription>|null
    */
    public function getSubscriptions(): ?array {
        return $this->subscriptions;
    }

    /**
     * Gets the tier property value. The owner's effective consumer tier, including any active referral trial. default means no paid tier.
     * @return BillingSummary_tier|null
    */
    public function getTier(): ?BillingSummary_tier {
        return $this->tier;
    }

    /**
     * Gets the timestamp property value. ISO 8601 timestamp.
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
        $writer->writeEnumValue('developerPlan', $this->getDeveloperPlan());
        $writer->writeObjectValue('entitlements', $this->getEntitlements());
        $writer->writeCollectionOfObjectValues('subscriptions', $this->getSubscriptions());
        $writer->writeEnumValue('tier', $this->getTier());
        $writer->writeStringValue('timestamp', $this->getTimestamp());
    }

    /**
     * Sets the developerPlan property value. The owner's API plan. api_free means no developer subscription.
     * @param BillingSummary_developerPlan|null $value Value to set for the developerPlan property.
    */
    public function setDeveloperPlan(?BillingSummary_developerPlan $value): void {
        $this->developerPlan = $value;
    }

    /**
     * Sets the entitlements property value. Feature keys the owner is entitled to.
     * @param BillingEntitlements|null $value Value to set for the entitlements property.
    */
    public function setEntitlements(?BillingEntitlements $value): void {
        $this->entitlements = $value;
    }

    /**
     * Sets the subscriptions property value. Active, trialing and non-renewing subscriptions. Expired subscriptions are omitted.
     * @param array<BillingSubscription>|null $value Value to set for the subscriptions property.
    */
    public function setSubscriptions(?array $value): void {
        $this->subscriptions = $value;
    }

    /**
     * Sets the tier property value. The owner's effective consumer tier, including any active referral trial. default means no paid tier.
     * @param BillingSummary_tier|null $value Value to set for the tier property.
    */
    public function setTier(?BillingSummary_tier $value): void {
        $this->tier = $value;
    }

    /**
     * Sets the timestamp property value. ISO 8601 timestamp.
     * @param string|null $value Value to set for the timestamp property.
    */
    public function setTimestamp(?string $value): void {
        $this->timestamp = $value;
    }

}
