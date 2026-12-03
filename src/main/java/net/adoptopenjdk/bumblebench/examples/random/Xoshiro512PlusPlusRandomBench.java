package net.adoptopenjdk.bumblebench.examples.random;

import com.github.tommyettinger.random.Xoshiro512PlusPlusRandom;
import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * Xoshiro512PlusPlusRandomBench score: 744330816.000000 (744.3M 2042.8%)
 *                           uncertainty:   0.0%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * Xoshiro512PlusPlusRandomBench score: 1129320320.000000 (1.129G 2084.5%)
 *                           uncertainty:   0.0%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * Xoshiro512PlusPlusRandomBench score: 1165260544.000000 (1.165G 2087.6%)
 *                           uncertainty:   0.0%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * Xoshiro512PlusPlusRandomBench score: 1415813120.000000 (1.416G 2107.1%)
 *                           uncertainty:   0.1%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * Xoshiro512PlusPlusRandomBench score: 1375891712.000000 (1.376G 2104.2%)
 *                           uncertainty:   0.1%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * Xoshiro512PlusPlusRandomBench score: 1426927616.000000 (1.427G 2107.9%)
 *                           uncertainty:   0.0%
 */
public class Xoshiro512PlusPlusRandomBench extends MicroBench {

    private long sum = 0L;
    protected long doBatch(long numIterations) throws InterruptedException {
        Xoshiro512PlusPlusRandom rng = new Xoshiro512PlusPlusRandom(0x12345678);
        for (long i = 0; i < numIterations; i++)
            sum += rng.nextLong();
        return numIterations;
    }
}
