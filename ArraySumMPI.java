import mpi.*;

public class ArraySumMPI {
    public static void main(String args[]) throws Exception {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        int localSum = 0;

        int start = rank * (arr.length / size);

        int end;

        if (rank == size - 1) {
            end = arr.length;
        } else {
            end = start + (arr.length / size);
        }

        for (int i = start; i < end; i++) {
            localSum = localSum + arr[i];
        }

        System.out.println("Process " + rank +
                " Local Sum = " + localSum);

        int globalSum[] = new int[1];

        MPI.COMM_WORLD.Reduce(
                new int[] { localSum },
                0,
                globalSum,
                0,
                1,
                MPI.INT,
                MPI.SUM,
                0);

        if (rank == 0) {
            System.out.println("Global Sum = " + globalSum[0]);
        }

        MPI.Finalize();
    }
}

// Run
// 1) javac -cp ".;C:\Users\pc\Downloads\mpj-v0_44\mpj-v0_44\lib\*"
// ArraySumMPI.java

// 2) $env:MPJ_HOME="C:\Users\pc\Downloads\mpj-v0_44\mpj-v0_44"

// 3) C:\Users\pc\Downloads\mpj-v0_44\mpj-v0_44\bin\mpjrun.bat -np 4 ArraySumMPI