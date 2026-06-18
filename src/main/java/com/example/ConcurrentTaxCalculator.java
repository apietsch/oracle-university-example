package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

public class ConcurrentTaxCalculator {
    private static final BigDecimal DEFAULT_TAX_RATE = new BigDecimal("0.19");

    public Future<BigDecimal> calculateTax(BigDecimal amount) {
        ExecutorService executorService = Executors.newCachedThreadPool();

        Callable<BigDecimal> taxCalculation = new Callable<>() {
            @Override
            public BigDecimal call() {
                return amount.multiply(DEFAULT_TAX_RATE)
                        .setScale(2, RoundingMode.HALF_UP);
            }
        };

        Future<BigDecimal> result = executorService.submit(taxCalculation);
        executorService.shutdown();
        return result;
    }

    public ExecutorServiceInfo executorServiceInfo() {
        ExecutorService executorService = Executors.newCachedThreadPool();
        try {
            ThreadPoolExecutor executor = (ThreadPoolExecutor) executorService;

            return new ExecutorServiceInfo(
                    Runtime.getRuntime().availableProcessors(),
                    executor.getCorePoolSize(),
                    executor.getMaximumPoolSize(),
                    executor.getPoolSize(),
                    executor.getActiveCount(),
                    executor.getQueue().remainingCapacity()
            );
        } finally {
            executorService.shutdown();
        }
    }

    public record ExecutorServiceInfo(
            int availableProcessors,
            int corePoolSize,
            int maximumPoolSize,
            int currentPoolSize,
            int activeThreadCount,
            int queueRemainingCapacity
    ) {
    }
}
