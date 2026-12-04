package heapsort;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class HeapSortTest {

    private HeapSort.BinaryHeap<Integer> heapOf(Integer[] a) {
        return new HeapSort.BinaryHeap<>(a, Comparator.naturalOrder());
    }

    @Test
    void indices() {
        assertEquals(0, HeapSort.BinaryHeap.parent(1));
        assertEquals(0, HeapSort.BinaryHeap.parent(2));
        assertEquals(1, HeapSort.BinaryHeap.parent(4));
        assertEquals(3, HeapSort.BinaryHeap.left(1));
        assertEquals(4, HeapSort.BinaryHeap.right(1));
    }

    @Test
    void swap() {
        Integer[] a = {1, 2, 3, 4, 5};
        heapOf(a).swap(0, 1);
        assertArrayEquals(new Integer[]{2, 1, 3, 4, 5}, a);
    }

    @Test
    void hasChildren() {
        var h = heapOf(new Integer[]{1, 2, 3, 4});
        h.heapSize = 4;
        assertTrue(h.hasLeft(1));
        assertFalse(h.hasRight(1));
        assertFalse(h.hasLeft(2));
        assertFalse(h.hasParent(0));
        assertTrue(h.hasParent(3));
    }

    @Test
    void largestChild() {
        var h = heapOf(new Integer[]{1, 5, 9, 2, 3});
        h.heapSize = 5;
        assertEquals(2, h.largestChild(0));
        assertEquals(3, h.largestChild(1));
    }

    @Test
    void siftDown() {
        Integer[] a = {1, 14, 10, 8, 7, 9, 3, 2, 4};
        var h = heapOf(a);
        h.heapSize = a.length;
        h.siftDown(0);
        assertArrayEquals(new Integer[]{14, 8, 10, 4, 7, 9, 3, 2, 1}, a);
    }

    @Test
    void heapifyExample() {
        Integer[] a = {8, 9, 12, 3, 7};
        var h = heapOf(a);
        h.heapify();
        assertEquals(5, h.heapSize);
        assertArrayEquals(new Integer[]{12, 9, 8, 3, 7}, a);
    }

    @Test
    void moveRootToSuffix() {
        Integer[] a = {12, 9, 8, 3, 7};
        var h = heapOf(a);
        h.heapSize = 5;
        h.moveRootToSuffix();
        assertEquals(4, h.heapSize);
        assertEquals(12, a[4]);
        assertEquals(9, a[0]);
    }

    @Test
    void sortExample() {
        Integer[] a = {8, 9, 12, 3, 7};
        HeapSort.sort(a);
        assertArrayEquals(new Integer[]{3, 7, 8, 9, 12}, a);
    }

    @Test
    void sortEmptyAndSingle() {
        Integer[] empty = {};
        HeapSort.sort(empty);
        assertEquals(0, empty.length);

        Integer[] one = {4};
        HeapSort.sort(one);
        assertArrayEquals(new Integer[]{4}, one);
    }

    @Test
    void sortWithDuplicatesAndSorted() {
        Integer[] a = {3, 1, 3, 1, 2, 2};
        HeapSort.sort(a);
        assertArrayEquals(new Integer[]{1, 1, 2, 2, 3, 3}, a);

        Integer[] sorted = {1, 2, 3, 4, 5};
        HeapSort.sort(sorted);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, sorted);
    }

    @Test
    void sortWithComparator() {
        Integer[] a = {5, 2, 8, 1};
        HeapSort.sort(a, Comparator.reverseOrder());
        assertArrayEquals(new Integer[]{8, 5, 2, 1}, a);
    }

    @Test
    void sortRandomAgainstArrays() {
        Random r = new Random(42);
        for (int n = 0; n < 200; n++) {
            Integer[] a = new Integer[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(50);
            Integer[] expected = a.clone();
            Arrays.sort(expected);
            HeapSort.sort(a);
            assertArrayEquals(expected, a);
        }
    }
}