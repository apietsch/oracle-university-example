package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.ConcurrentTaxCalculator.ExecutorServiceInfo;
import java.math.BigDecimal;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;

public class ConcurrentTaxCalculatorTest {

    @Test
    public void runsCallableTaxCalculationThroughExecutorService() throws Exception {
        ConcurrentTaxCalculator calculator = new ConcurrentTaxCalculator();

        Future<BigDecimal> result = calculator.calculateTax(new BigDecimal("100.00"));

        assertEquals(new BigDecimal("19.00"), result.get(1, TimeUnit.SECONDS));
    }

    @Test
    public void reportsRuntimeAndExecutorServiceMetadata() {
        ConcurrentTaxCalculator calculator = new ConcurrentTaxCalculator();

        ExecutorServiceInfo info = calculator.executorServiceInfo();

        assertTrue(info.availableProcessors() > 0);
        assertEquals(0, info.corePoolSize());
        assertEquals(Integer.MAX_VALUE, info.maximumPoolSize());
        assertEquals(0, info.currentPoolSize());
        assertEquals(0, info.activeThreadCount());
        assertEquals(0, info.queueRemainingCapacity());
    }
}
