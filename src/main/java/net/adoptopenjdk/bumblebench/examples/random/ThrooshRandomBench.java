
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
 * Windows 11, 12th Gen i7-12800H at 2.40 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * ThrooshRandomBench score: 1413559424.000000 (1.414G 2106.9%)
 *                uncertainty:   0.4%
 * <br>
 * HotSpot Java 17 (Adoptium):
 * <br>
 * ThrooshRandomBench score: 1843327616.000000 (1.843G 2133.5%)
 *                uncertainty:   0.4%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * ThrooshRandomBench score: 1831296640.000000 (1.831G 2132.8%)
 *                uncertainty:   0.4%
 * <br>
 * GraalVM Java 24:
 * <br>
 * ThrooshRandomBench score: 1797725184.000000 (1.798G 2131.0%)
 *                uncertainty:   0.6%
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * ThrooshRandomBench score: 1613261056.000000 (1.613G 2120.2%)
 *                uncertainty:   0.1%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * ThrooshRandomBench score: 2461766400.000000 (2.462G 2162.4%)
 *                uncertainty:   0.0%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * ThrooshRandomBench score: 2419123712.000000 (2.419G 2160.7%)
 *                uncertainty:   0.0%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * ThrooshRandomBench score: 2470624000.000000 (2.471G 2162.8%)
 *                uncertainty:   0.9%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * ThrooshRandomBench score: 2555279104.000000 (2.555G 2166.1%)
 *                uncertainty:   0.0%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * ThrooshRandomBench score: 2454594560.000000 (2.455G 2162.1%)
 *                uncertainty:   0.0%
 */
public final class ThrooshRandomBench extends MicroBench {
	private long sum = 0L;
	protected long doBatch(long numIterations) throws InterruptedException {
		ThrooshRandom rng = new ThrooshRandom(0x12345678);
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextLong();
		return numIterations;
	}
}

// TEMPLATE
/* *
 * Windows 11, 12th Gen i7-12800H at 2.40 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 *
 * <br>
 * HotSpot Java 17 (Adoptium):
 * <br>
 *
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 *
 * <br>
 * GraalVM Java 24:
 * <br>
 *
 */
