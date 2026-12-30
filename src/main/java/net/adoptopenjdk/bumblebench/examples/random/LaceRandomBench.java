
/*******************************************************************************
* Licensed under the Apache License, Version 2.0 (the "License");
* you may not use this file except in compliance with the License.
* You may obtain a copy of the License at
*
*      http://www.apache.org/licenses/LICENSE-2.0
*
* Unless required by applicable law or agreed to in writing, software
* distributed under the License is distributed on an "AS IS" BASIS,
* WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
* See the License for the specific language governing permissions and
* limitations under the License.
*******************************************************************************/

package net.adoptopenjdk.bumblebench.examples.random;

import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * Windows 10, 10th gen i7 mobile hexacore at 2.6 GHz:
 * <br>
 * HotSpot Java 8:
 * <br>
 * LaceRandomBench score: 741275648.000000 (741.3M 2042.4%)
 *             uncertainty:   0.7%
 * <br>
 * OpenJ9 Java 15:
 * <br>
 * LaceRandomBench score: 1204668544.000000 (1.205G 2090.9%)
 *             uncertainty:   1.0%
 * <br>
 * HotSpot Java 16 (AdoptOpenJDK):
 * <br>
 * LaceRandomBench score: 1764408832.000000 (1.764G 2129.1%)
 *             uncertainty:   1.4%
 * <br>
 * HotSpot Java 17 (Adoptium):
 * <br>
 * LaceRandomBench score: 1535541376.000000 (1.536G 2115.2%)
 *             uncertainty:   3.4%
 * <br>
 * GraalVM Java 17:
 * <br>
 * LaceRandomBench score: 1891062528.000000 (1.891G 2136.0%)
 *             uncertainty:   0.3%
 * <br>
 * OpenJ9 Java 17 (Semeru):
 * <br>
 * LaceRandomBench score: 655184640.000000 (655.2M 2030.0%)
 *             uncertainty:   0.1%
 * <br>
 * HotSpot Java 18 (Adoptium):
 * <br>
 * LaceRandomBench score: 1530879488.000000 (1.531G 2114.9%)
 *             uncertainty:   0.5%
 * <br>
 * HotSpot Java 19 (BellSoft):
 * <br>
 * LaceRandomBench score: 1838544640.000000 (1.839G 2133.2%)
 *             uncertainty:   1.0%
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * LaceRandomBench score: 1273184128.000000 (1.273G 2096.5%)
 *             uncertainty:   0.0%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * LaceRandomBench score: 2986622208.000000 (2.987G 2181.7%)
 *             uncertainty:   4.3%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * LaceRandomBench score: 3111543808.000000 (3.112G 2185.8%)
 *             uncertainty:   0.0%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * LaceRandomBench score: 2905212416.000000 (2.905G 2179.0%)
 *             uncertainty:   0.0%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * LaceRandomBench score: 3990657024.000000 (3.991G 2210.7%)
 *             uncertainty:   0.2%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * LaceRandomBench score: 2991332608.000000 (2.991G 2181.9%)
 *             uncertainty:   0.0%
 */
public final class LaceRandomBench extends MicroBench {
	private long sum = 0L;
	protected long doBatch(long numIterations) throws InterruptedException {
		LaceRandom rng = new LaceRandom(0x12345678);
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextLong();
		return numIterations;
	}
}
