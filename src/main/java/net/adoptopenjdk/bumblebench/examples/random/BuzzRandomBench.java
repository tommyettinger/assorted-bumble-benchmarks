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
 * BuzzRandomBench score: 1768777600.000000 (1.769G 2129.4%)
 *             uncertainty:   0.3%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * BuzzRandomBench score: 2495543808.000000 (2.496G 2163.8%)
 *             uncertainty:   0.1%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * BuzzRandomBench score: 2487217664.000000 (2.487G 2163.4%)
 *             uncertainty:   0.4%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * BuzzRandomBench score: 2492505856.000000 (2.493G 2163.7%)
 *             uncertainty:   0.1%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * BuzzRandomBench score: 2563699712.000000 (2.564G 2166.5%)
 *             uncertainty:   0.1%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * BuzzRandomBench score: 2500817664.000000 (2.501G 2164.0%)
 *             uncertainty:   0.0%
 */
public final class BuzzRandomBench extends MicroBench {
	private long sum = 0;
	protected long doBatch(long numIterations) throws InterruptedException {
		BuzzRandom rng = new BuzzRandom(0x12345678);
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextLong();
		return numIterations;
	}
}
