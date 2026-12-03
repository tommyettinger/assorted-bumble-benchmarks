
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
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * ThripRandomBench score: 1632689280.000000 (1.633G 2121.3%)
 *              uncertainty:   0.1%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * ThripRandomBench score: 2488852224.000000 (2.489G 2163.5%)
 *              uncertainty:   0.0%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * ThripRandomBench score: 2434545664.000000 (2.435G 2161.3%)
 *              uncertainty:   0.2%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * ThripRandomBench score: 2508418048.000000 (2.508G 2164.3%)
 *              uncertainty:   0.0%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * ThripRandomBench score: 2524954880.000000 (2.525G 2164.9%)
 *              uncertainty:   0.0%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * ThripRandomBench score: 2500215552.000000 (2.500G 2164.0%)
 *              uncertainty:   0.2%
 */
public final class ThripRandomBench extends MicroBench {
	private long sum = 0L;
	protected long doBatch(long numIterations) throws InterruptedException {
		ThrashRandom rng = new ThrashRandom(0x12345678);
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
