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

import com.github.tommyettinger.random.L64X128MixRandom;
import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * Windows 10, 10th gen i7 mobile hexacore at 2.6 GHz:
 * <br>
 * HotSpot Java 8:
 * <br>
 * L64X128MixRandomBench score: 479769280.000000 (479.8M 1998.9%)
 *                   uncertainty:   1.0%
 * <br>
 * OpenJ9 Java 15:
 * <br>
 * L64X128MixRandomBench score: 840015872.000000 (840.0M 2054.9%)
 *                   uncertainty:   1.5%
 * <br>
 * HotSpot Java 16:
 * <br>
 * L64X128MixRandomBench score: 413480256.000000 (413.5M 1984.0%)
 *                   uncertainty:   3.1%
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * L64X128MixRandomBench score: 909108288.000000 (909.1M 2062.8%)
 *                   uncertainty:   2.0%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * L64X128MixRandomBench score: 1013941952.000000 (1.014G 2073.7%)
 *                   uncertainty:   0.3%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * L64X128MixRandomBench score: 954894080.000000 (954.9M 2067.7%)
 *                   uncertainty:   0.1%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * L64X128MixRandomBench score: 968738432.000000 (968.7M 2069.2%)
 *                   uncertainty:   0.1%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * L64X128MixRandomBench score: 997571904.000000 (997.6M 2072.1%)
 *                   uncertainty:   0.2%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * L64X128MixRandomBench score: 1047676608.000000 (1.048G 2077.0%)
 *                   uncertainty:   0.0%
 */
public final class L64X128MixRandomBench extends MicroBench {
	protected long doBatch(long numIterations) throws InterruptedException {
		L64X128MixRandom rng = new L64X128MixRandom(0x12345678);
		long sum = 0L;
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextLong();
		return numIterations;
	}
}