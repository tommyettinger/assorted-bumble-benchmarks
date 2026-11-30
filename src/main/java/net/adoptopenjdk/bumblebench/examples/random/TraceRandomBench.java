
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

import com.github.tommyettinger.random.TraceRandom;
import net.adoptopenjdk.bumblebench.core.MicroBench;

/**
 * Windows 11, 12th Gen i7-12800H at 2.40 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * TraceRandomBench score: 1085878528.000000 (1.086G 2080.6%)
 *              uncertainty:  22.6%
 * <br>
 * HotSpot Java 17 (Adoptium):
 * <br>
 * TraceRandomBench score: 2496134656.000000 (2.496G 2163.8%)
 *              uncertainty:   0.3%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * TraceRandomBench score: 2462381824.000000 (2.462G 2162.4%)
 *              uncertainty:   0.6
 * <br>
 * GraalVM Java 24:
 * <br>
 * TraceRandomBench score: 2510592512.000000 (2.511G 2164.4%)
 *              uncertainty:   0.4%
 * <br>
 * HotSpot Java 27 (Zulu):
 * <br>
 * TraceRandomBench score: 2807661312.000000 (2.808G 2175.6%)
 *              uncertainty:   0.3%
 * <br>
 * CachyOS, AMD RYZEN AI MAX+ 395 (32) at 5.19 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * TraceRandomBench score: 1392293888.000000 (1.392G 2105.4%)
 *              uncertainty:   0.1%
 * <br>
 * HotSpot Java 17 (BellSoft):
 * <br>
 * TraceRandomBench score: 2503772160.000000 (2.504G 2164.1%)
 *              uncertainty:   0.1%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * TraceRandomBench score: 2603185152.000000 (2.603G 2168.0%)
 *              uncertainty:   0.1%
 * <br>
 * HotSpot Java 25 (BellSoft):
 * <br>
 * TraceRandomBench score: 3366343936.000000 (3.366G 2193.7%)
 *              uncertainty:   0.1%
 * <br>
 * GraalVM Java 25 (CE):
 * <br>
 * TraceRandomBench score: 3809496064.000000 (3.809G 2206.1%)
 *              uncertainty:   0.2%
 * <br>
 * HotSpot Java 27 (BellSoft):
 * <br>
 * TraceRandomBench score: 3354346752.000000 (3.354G 2193.4%)
 *              uncertainty:   0.1%
 */
public final class TraceRandomBench extends MicroBench {

	private long sum = 0L;
	protected long doBatch(long numIterations) throws InterruptedException {
		TraceRandom rng = new TraceRandom(0x12345678);
		for (long i = 0; i < numIterations; i++)
			sum += rng.nextLong();
		return numIterations;
	}
}
/* *
 * Windows 11, 12th Gen i7-12800H at 2.40 GHz:
 * <br>
 * HotSpot Java 8 (BellSoft):
 * <br>
 * MaceRandomBench score: 1061079616.000000 (1.061G 2078.3%)
 *             uncertainty:  14.4%
 * <br>
 * HotSpot Java 17 (Adoptium):
 * <br>
 * MaceRandomBench score: 2492611328.000000 (2.493G 2163.7%)
 *             uncertainty:   0.1%
 * <br>
 * HotSpot Java 21 (BellSoft):
 * <br>
 * MaceRandomBench score: 2466171136.000000 (2.466G 2162.6%)
 *             uncertainty:   0.3%
 * <br>
 * GraalVM Java 24:
 * <br>
 * MaceRandomBench score: 2759608064.000000 (2.760G 2173.8%)
 *             uncertainty:   0.3%
 */
