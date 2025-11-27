using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Linq;
using System.Threading.Tasks;

public class Paralel_Lab1
{
    public static void Main(string[] args)
    {
        const int arraySize = 500000;
        const int numThread = 8;

        int[] array = new int[arraySize];
        for (int i = 0; i < arraySize; i++)
        {
            array[i] = 1;
        }

        Console.WriteLine($"Обрахунок суми {arraySize} елементів " +
            $"на {numThread} потоках: ");
        Stopwatch stopwatch = Stopwatch.StartNew();

        List<Task<long>> tasks = new List<Task<long>>();
        int chunkSize = arraySize / numThread;

        for (int i = 0; i < numThread; i++)
        {
            int start = i * chunkSize;
            int end = (i == numThread - 1) ? arraySize : (i + 1) * chunkSize;

            tasks.Add(Task.Run(() =>
            {
                long partialSum = 0;
                for (int j = start; j < end; j++)
                {
                    partialSum += array[j];
                }
                return partialSum;
            }));
        }

        Task.WaitAll(tasks.ToArray());
        
        long totalSum = tasks.Sum(task => task.Result);
        stopwatch.Stop();

        Console.WriteLine($"Загальна сума: {totalSum}");
        Console.WriteLine($"Час виконання: {stopwatch.ElapsedMilliseconds} мс");
    }
}