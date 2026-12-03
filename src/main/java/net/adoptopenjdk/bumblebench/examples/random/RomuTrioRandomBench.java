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

import com.github.tommyettinger.random.RomuTrioRandom;
import net.adoptopenjdk.bumblebench.core.MicroBench;
import squidpony.squidmath.LightRNG;

import java.io.Serializable;
import java.util.Random;

/**
 * Windows 10, 10th gen i7 mobile hexacore at 2.6 GHz:
 * <br>
 * HotSpot Java 8:
 * <br>
 * RomuTrioRandomBench score: 936142016.000000 (936.1M 2065.7%)
 *                 uncertainty:   5.1%
 * <br>
 * OpenJ9 Java 15:
 * <br>
 * RomuTrioRandomBench score: 948451776.000000 (948.5M 2067.0%)
 *                 uncertainty:   1.7%
 * HotSpot Java 16:
 * <br>
 * RomuTrioRandomBench score: 1272620544.000000 (1.273G 2096.4%)
 *                 uncertainty:   1.2%
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * RomuTrioRandomBench score: 1234184192.000000 (1.234G 2093.4%)
 *                 uncertainty:   0.2%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * RomuTrioRandomBench score: 1934248192.000000 (1.934G 2138.3%)
 *                 uncertainty:   0.1%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * RomuTrioRandomBench score: 1913339008.000000 (1.913G 2137.2%)
 *                 uncertainty:   0.0%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * RomuTrioRandomBench score: 1899488384.000000 (1.899G 2136.5%)
 *                 uncertainty:   0.2%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * RomuTrioRandomBench score: 1943813248.000000 (1.944G 2138.8%)
 *                 uncertainty:   0.2%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * RomuTrioRandomBench score: 1869046400.000000 (1.869G 2134.9%)
 *                 uncertainty:   0.1%
 */
public final class RomuTrioRandomBench extends MicroBench {
	protected long doBatch(long numIterations) throws InterruptedException {
		RomuTrioRandom rng = new RomuTrioRandom(0x12345678);
		long sum = 0L;
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextLong();
		return numIterations;
	}
}