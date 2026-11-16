/**
 * This class measures the performance of the algorithms used in Phase 3 of the DSA1 semester-long project.
 * 
 * @author Benjamin Huynh, Sidney Patterson, Brynn Gioia
 * @version 11/16/2026
 */
public class ResearchRepositoryPerformanceTest 
{
	public static void main(String[] args)
	{
		int reps = 5;
		int[] sizes = {2000, 4000, 8000, 16000, 32000, 64000, 128000, 256000};
		for (int i = 0; i < sizes.length; i++) 
		{
			long totalSteps = 0;
			double start = System.currentTimeMillis();
			for (int j = 0; j < reps; j++) 
			{
				// algorithm's object goes here
				for (int k = 0; k < sizes[i]; k++) 
				{
					// ?.add(k);
				}
				// ?.resetStepCounter();
				// ?.indexOf(-1);
				// totalSteps += ?.getStepCounter();
			}
			double stop = System.currentTimeMillis();
			System.out.println("" + sizes[i] + ", " + totalSteps/reps + ", " + (stop - start)/reps);
		}
	}
}
