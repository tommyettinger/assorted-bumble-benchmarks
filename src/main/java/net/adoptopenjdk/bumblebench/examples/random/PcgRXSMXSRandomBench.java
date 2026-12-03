package net.adoptopenjdk.bumblebench.examples.random;

import com.github.tommyettinger.random.PcgRXSMXSRandom;
import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * PcgRXSMXSRandomBench score: 1187963520.000000 (1.188G 2089.6%)
 *                  uncertainty:   0.0%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * PcgRXSMXSRandomBench score: 1266187776.000000 (1.266G 2095.9%)
 *                  uncertainty:   0.1%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * PcgRXSMXSRandomBench score: 1266247808.000000 (1.266G 2095.9%)
 *                  uncertainty:   0.1%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * PcgRXSMXSRandomBench score: 1723211264.000000 (1.723G 2126.7%)
 *                  uncertainty:   0.0%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * PcgRXSMXSRandomBench score: 1144145408.000000 (1.144G 2085.8%)
 *                  uncertainty:   0.0%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * PcgRXSMXSRandomBench score: 1763969152.000000 (1.764G 2129.1%)
 *                  uncertainty:   0.1%
 */
public class PcgRXSMXSRandomBench  extends MicroBench {

    private long sum = 0L;
    protected long doBatch(long numIterations) throws InterruptedException {
        PcgRXSMXSRandom rng = new PcgRXSMXSRandom(0x12345678);
        for (long i = 0; i < numIterations; i++)
            sum += rng.nextLong();
        return numIterations;
    }
}
