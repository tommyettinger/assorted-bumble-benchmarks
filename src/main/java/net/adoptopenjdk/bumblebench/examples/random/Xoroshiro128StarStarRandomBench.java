package net.adoptopenjdk.bumblebench.examples.random;

import com.github.tommyettinger.random.Xoroshiro128StarStarRandom;
import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * Xoroshiro128StarStarRandomBench score: 1347908224.000000 (1.348G 2102.2%)
 *                             uncertainty:   0.0%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * Xoroshiro128StarStarRandomBench score: 1512038528.000000 (1.512G 2113.7%)
 *                             uncertainty:   2.6%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * Xoroshiro128StarStarRandomBench score: 1568944256.000000 (1.569G 2117.4%)
 *                             uncertainty:   0.9%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * Xoroshiro128StarStarRandomBench score: 1644089472.000000 (1.644G 2122.0%)
 *                             uncertainty:   0.1%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * Xoroshiro128StarStarRandomBench score: 1228555392.000000 (1.229G 2092.9%)
 *                             uncertainty:   0.1%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * Xoroshiro128StarStarRandomBench score: 1630569984.000000 (1.631G 2121.2%)
 *                             uncertainty:   0.1%
 */
public class Xoroshiro128StarStarRandomBench extends MicroBench {

    private long sum = 0L;
    protected long doBatch(long numIterations) throws InterruptedException {
        Xoroshiro128StarStarRandom rng = new Xoroshiro128StarStarRandom(0x12345678);
        for (long i = 0; i < numIterations; i++)
            sum += rng.nextLong();
        return numIterations;
    }
}
