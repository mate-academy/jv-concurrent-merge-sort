package mate.academy;

import java.util.Arrays;
import java.util.concurrent.RecursiveAction;

public class MergeSortAction extends RecursiveAction {
    private static final int THRESHOLD = 2;
    private final int[] array;
    private final int start;
    private final int end;

    public MergeSortAction(int[] array) {
        this(array, 0, array.length);
    }

    private MergeSortAction(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected void compute() {
        if (end - start <= THRESHOLD) {
            Arrays.sort(array, start, end);
        } else {
            int middle = start + (end - start) / 2;
            MergeSortAction leftPart = new MergeSortAction(array, start, middle);
            MergeSortAction rightPart = new MergeSortAction(array, middle, end);
            invokeAll(leftPart, rightPart);

            merge(array, start, middle, end);
        }
    }

    private static void merge(int[] array, int start, int middle, int end) {
        int[] temp = new int[end - start];
        int l = start;
        int r = middle;
        int a = 0;
        while (l < middle && r < end) {
            if (array[l] <= array[r]) {
                temp[a++] = array[l++];
            } else {
                temp[a++] = array[r++];
            }
        }
        while (l < middle && a < end) {
            temp[a++] = array[l++];
        }
        while (r < end && a < end) {
            temp[a++] = array[r++];
        }

        System.arraycopy(temp, 0, array, start, temp.length);
    }
}
