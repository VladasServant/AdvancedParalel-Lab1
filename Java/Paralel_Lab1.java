package Java;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Paralel_Lab1 {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        final int arraySize = 500000;
        final int numberThreads = 6;

        int[] array = new int[arraySize];
        for (int i = 0; i < arraySize; i++) {
            array[i] = 1;
        }

        System.out.println("Обрахунок суми " + arraySize + " елементів на " + numberThreads + " потоках");
        long startTime = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(numberThreads);
        
        List<Future<Long>> futures = new ArrayList<>();
        int chunkSize = arraySize / numberThreads;

        for (int i = 0; i < numberThreads; i++) {
            final int start = i * chunkSize;
            final int end = (i == numberThreads - 1) ? arraySize : (i + 1) * chunkSize;

            Callable<Long> task = () -> {
                long partialSum = 0;
                for (int j = start; j < end; j++) {
                    partialSum += array[j];
                }
                return partialSum;
            };
            
            futures.add(executor.submit(task));
        }

        long totalSum = 0;
        for (Future<Long> future : futures) {
            totalSum += future.get();
        }

        executor.shutdown(); 
        long endTime = System.currentTimeMillis();

        System.out.println("Загальна сума: " + totalSum);
        System.out.println("Час виконання: " + (endTime - startTime) + " мс");
    }
}