
package com.sufra.pricing;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DeliveryFeeCalculatorTest {

    private final DeliveryFeeCalculator calculator =
            new DeliveryFeeCalculator();

    @ParameterizedTest
    @CsvSource({
            "30000, 9, 0",
            "29999, 9, 4000",
            "30001, 9, 0"
    })
    void shouldCalculateDeliveryFee(
            long cartValue,
            int distance,
            long expectedFee
    ) {
        assertEquals(
                expectedFee,
                calculator.feeFor(cartValue, distance)
        );
    }
}
