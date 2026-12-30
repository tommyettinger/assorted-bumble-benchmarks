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

import com.github.tommyettinger.random.Xoshiro256MX3Random;
import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 *
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 *
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 *
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 *
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 *
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 *
 */
public final class Xoshiro256MX3RandomRangedBench extends MicroBench {
	private int sum = 0;
	protected long doBatch(long numIterations) throws InterruptedException {
		Xoshiro256MX3Random rng = new Xoshiro256MX3Random(0x12345678);
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextInt(256);
		return numIterations;
	}
}
