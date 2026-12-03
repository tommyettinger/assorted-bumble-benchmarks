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

import com.github.tommyettinger.random.L64X256MixRandom;
import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * L64X256MixRandomBench score: 788056448.000000 (788.1M 2048.5%)
 *                   uncertainty:   0.0%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * L64X256MixRandomBench score: 910353152.000000 (910.4M 2062.9%)
 *                   uncertainty:   0.0%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * L64X256MixRandomBench score: 878590976.000000 (878.6M 2059.4%)
 *                   uncertainty:   0.2%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * L64X256MixRandomBench score: 842193856.000000 (842.2M 2055.2%)
 *                   uncertainty:   0.0%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * L64X256MixRandomBench score: 979432256.000000 (979.4M 2070.2%)
 *                   uncertainty:   0.1%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * L64X256MixRandomBench score: 962460992.000000 (962.5M 2068.5%)
 *                   uncertainty:   0.1%
 */
public final class L64X256MixRandomBench extends MicroBench {
	protected long doBatch(long numIterations) throws InterruptedException {
		L64X256MixRandom rng = new L64X256MixRandom(0x12345678);
		long sum = 0L;
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextLong();
		return numIterations;
	}
}