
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
 * ThrashRandomBench score: 1872270592.000000 (1.872G 2135.0%)
 *               uncertainty:   1.0%
 * <br>
 * HotSpot Java 17 (Adoptium):
 * <br>
 * ThrashRandomBench score: 2005555968.000000 (2.006G 2141.9%)
 *               uncertainty:   0.3%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * ThrashRandomBench score: 1998752640.000000 (1.999G 2141.6%)
 *               uncertainty:   0.3%
 * <br>
 * GraalVM Java 24:
 * <br>
 * ThrashRandomBench score: 1951312000.000000 (1.951G 2139.2%)
 *               uncertainty:   0.3%
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * ThrashRandomBench score: 2080080128.000000 (2.080G 2145.6%)
 *               uncertainty:   0.2%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * ThrashRandomBench score: 2493629184.000000 (2.494G 2163.7%)
 *               uncertainty:   0.1%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * ThrashRandomBench score: 2535732480.000000 (2.536G 2165.4%)
 *               uncertainty:   0.0%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * ThrashRandomBench score: 2510366464.000000 (2.510G 2164.4%)
 *               uncertainty:   0.1%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * ThrashRandomBench score: 2513047808.000000 (2.513G 2164.5%)
 *               uncertainty:   0.1%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * ThrashRandomBench score: 2435722240.000000 (2.436G 2161.4%)
 *               uncertainty:   0.3%
 */
public final class ThrashRandomBench extends MicroBench {

	protected long doBatch(long numIterations) throws InterruptedException {
		ThrashRandom rng = new ThrashRandom(0x12345678);
		long sum = 0L;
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
