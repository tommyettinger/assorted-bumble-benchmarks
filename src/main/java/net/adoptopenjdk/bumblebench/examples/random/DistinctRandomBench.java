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

import com.github.tommyettinger.random.DistinctRandom;
import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * Windows 11, 12th Gen i7-12800H at 2.40 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * DistinctRandomBench score: 1476139008.000000 (1.476G 2111.3%)
 *                 uncertainty:   0.2%
 * <br>
 * HotSpot Java 17 (Adoptium):
 * <br>
 * DistinctRandomBench score: 1769454976.000000 (1.769G 2129.4%)
 *                 uncertainty:   0.1%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * DistinctRandomBench score: 1791336704.000000 (1.791G 2130.6%)
 *                 uncertainty:   0.9%
 * <br>
 * GraalVM Java 24:
 * <br>
 * DistinctRandomBench score: 1597137664.000000 (1.597G 2119.1%)
 *                 uncertainty:   0.1%
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * DistinctRandomBench score: 1478849664.000000 (1.479G 2111.5%)
 *                 uncertainty:   0.1%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * DistinctRandomBench score: 1832497792.000000 (1.832G 2132.9%)
 *                 uncertainty:   0.5%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * DistinctRandomBench score: 1825178624.000000 (1.825G 2132.5%)
 *                 uncertainty:   0.2%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * DistinctRandomBench score: 1649010432.000000 (1.649G 2122.3%)
 *                 uncertainty:   0.1%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * DistinctRandomBench score: 1838391552.000000 (1.838G 2133.2%)
 *                 uncertainty:   0.1%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * DistinctRandomBench score: 1759124992.000000 (1.759G 2128.8%)
 *                 uncertainty:   0.1%
 */
public final class DistinctRandomBench extends MicroBench {

	private long sum = 0L;
	protected long doBatch(long numIterations) throws InterruptedException {
		DistinctRandom rng = new DistinctRandom(0x12345678);
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextLong();
		return numIterations;
	}
}
/* OLD
 * Windows 10, 10th gen i7 mobile hexacore at 2.6 GHz:
 * <br>
 * HotSpot Java 8:
 * <br>
 * DistinctRandomBench score: 1017463424.000000 (1.017G 2074.1%)
 *                 uncertainty:   0.6%
 * <br>
 * OpenJ9 Java 15:
 * <br>
 * DistinctRandomBench score: 4043275520.000000 (4.043G 2212.0%)
 *                 uncertainty:   1.7%
 * <br>
 * HotSpot Java 16:
 * <br>
 * DistinctRandomBench score: 1076447232.000000 (1.076G 2079.7%)
 *                 uncertainty:   0.7%
 * <br>
 * GraalVM CE Java 16:
 * <br>
 * DistinctRandomBench score: 1126188544.000000 (1.126G 2084.2%)
 *                 uncertainty:   2.1%
 * <br>
 * HotSpot Java 17 (Adoptium):
 * <br>
 * DistinctRandomBench score: 1087576320.000000 (1.088G 2080.7%)
 *                 uncertainty:   1.0%
 */
