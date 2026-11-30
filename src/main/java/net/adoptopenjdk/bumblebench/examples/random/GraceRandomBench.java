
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

import com.github.tommyettinger.random.GraceRandom;
import com.github.tommyettinger.random.TraceRandom;
import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * GraceRandomBench score: 1404675712.000000 (1.405G 2106.3%)
 *              uncertainty:   0.3%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * GraceRandomBench score: 2511328256.000000 (2.511G 2164.4%)
 *              uncertainty:   0.1%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * GraceRandomBench score: 2510029568.000000 (2.510G 2164.4%)
 *              uncertainty:   0.1%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * GraceRandomBench score: 3361818112.000000 (3.362G 2193.6%)
 *              uncertainty:   0.1%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * GraceRandomBench score: 3811387136.000000 (3.811G 2206.1%)
 *              uncertainty:   0.0%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * GraceRandomBench score: 3352019200.000000 (3.352G 2193.3%)
 *              uncertainty:   0.2%
 */
public final class GraceRandomBench extends MicroBench {

	private long sum = 0L;
	protected long doBatch(long numIterations) throws InterruptedException {
		GraceRandom rng = new GraceRandom(0x12345678);
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextLong();
		return numIterations;
	}
}
