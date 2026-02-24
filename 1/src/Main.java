import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Locale;

public class Main {

    // справжнє значення π
    private static final double PI_TRUE = Math.PI;

    // масив значень N
    private static final long[] N_VALUES = {
            1_000_000L,
            10_000_000L,
            100_000_000L,
            1_000_000_000L,
            10_000_000_000L,
            100_000_000_000L
    };

    public static void main(String[] args) {
        String outputFile = "results/pi_monte_carlo_results.csv";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            // заголовок CSV
            writer.write("N,pi_estimated,absolute_error,execution_time_sec,time_per_point\n");

            for (long N : N_VALUES) {

                System.out.println("Running Monte Carlo for N = " + N);

                long insideCircle = 0;
                Random random = new Random();

                long startTime = System.nanoTime();

                for (long i = 0; i < N; i++) {
                    double x = random.nextDouble();
                    double y = random.nextDouble();

                    if (x * x + y * y <= 1.0) {
                        insideCircle++;
                    }
                }

                long endTime = System.nanoTime();

                double piEstimated = 4.0 * insideCircle / N;
                double absoluteError = Math.abs(piEstimated - PI_TRUE);
                double executionTimeSec = (endTime - startTime) / 1_000_000_000.0;
                double timePerPoint = executionTimeSec / N;

                // запис у CSV
                writer.write(String.format(Locale.US,
                        "%d,%.10f,%.10e,%.6f,%.10e\n",
                        N,
                        piEstimated,
                        absoluteError,
                        executionTimeSec,
                        timePerPoint
                ));

                writer.flush();

                System.out.println("π ≈ " + piEstimated);
                System.out.println("Error = " + absoluteError);
                System.out.println("Time = " + executionTimeSec + " sec");
                System.out.println();
            }

            System.out.println("Results saved to: " + outputFile);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}