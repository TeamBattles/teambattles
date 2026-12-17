<?php

namespace TeamBattles\Sdk\Generated\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

/**
 * Feature keys the owner is entitled to.
*/
class BillingEntitlements implements Parsable 
{
    /**
     * @var array<string>|null $apiFeatures API features the owner's developer plan unlocks (for example webhooks, writes).
    */
    private ?array $apiFeatures = null;
    
    /**
     * @var array<string>|null $features Account features the owner's consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity's tier and are not listed.
    */
    private ?array $features = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return BillingEntitlements
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): BillingEntitlements {
        return new BillingEntitlements();
    }

    /**
     * Gets the apiFeatures property value. API features the owner's developer plan unlocks (for example webhooks, writes).
     * @return array<string>|null
    */
    public function getApiFeatures(): ?array {
        return $this->apiFeatures;
    }

    /**
     * Gets the features property value. Account features the owner's consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity's tier and are not listed.
     * @return array<string>|null
    */
    public function getFeatures(): ?array {
        return $this->features;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'apiFeatures' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setApiFeatures($val);
            },
            'features' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setFeatures($val);
            },
        ];
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfPrimitiveValues('apiFeatures', $this->getApiFeatures());
        $writer->writeCollectionOfPrimitiveValues('features', $this->getFeatures());
    }

    /**
     * Sets the apiFeatures property value. API features the owner's developer plan unlocks (for example webhooks, writes).
     * @param array<string>|null $value Value to set for the apiFeatures property.
    */
    public function setApiFeatures(?array $value): void {
        $this->apiFeatures = $value;
    }

    /**
     * Sets the features property value. Account features the owner's consumer tier unlocks for them personally (for example gifExport). Organization and league features follow that entity's tier and are not listed.
     * @param array<string>|null $value Value to set for the features property.
    */
    public function setFeatures(?array $value): void {
        $this->features = $value;
    }

}
