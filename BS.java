public class BinarySearch {

    // ---------- Minimum in a rotated sorted array (distinct elements) ----------
    public int findMin(int[] nums) {

        int start = 0;
        int end = nums.length - 1;
        int n = nums.length;

        while (start <= end) {
            if (nums[start] <= nums[end]) {
                return nums[start];
            }

            int mid = start + (end - start) / 2;

            int prev = (mid + n - 1) % n;
            int next = (mid + 1) % n;

            if (nums[mid] <= nums[next] && nums[mid] <= nums[prev]) {
                return nums[mid];
            } else if (nums[start] <= nums[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return 0;
    }

    // ---------- Search in a row-wise and column-wise sorted matrix ----------
    public static void bsInSortedKaMatrix(int[][] arr, int target) {
        if (arr == null || arr.length == 0 || arr[0].length == 0) {
            System.out.println("Not Found");
            return;
        }

        int row = 0;
        int col = arr[0].length - 1;

        while (row < arr.length && col >= 0) {
            if (arr[row][col] == target) {
                System.out.println("Found at: " + row + ", " + col);
                return;
            } else if (arr[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }
        System.out.println("Not Found");
    }

    // ---------- Peak element (returns the index) ----------
    public int findPeakElement(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int start = 0;
        int end = nums.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] < nums[mid + 1]) {
                start = mid + 1;   // a peak lies on the rising side
            } else {
                end = mid;         // mid itself or something to its left is a peak
            }
        }
        return start;
    }

    // ---------- Peak element (explicit edge handling, returns the index) ----------
    public static int peakElement(int[] arr) {

        if (arr == null || arr.length == 0) {
            return -1;
        }

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            // First element
            if (mid == 0) {
                if (arr.length == 1 || arr[0] > arr[1]) {
                    return 0;
                } else {
                    start = mid + 1;
                }
            }
            // Last element
            else if (mid == arr.length - 1) {
                if (arr[mid] > arr[mid - 1]) {
                    return mid;
                } else {
                    end = mid - 1;
                }
            }
            // Middle element
            else {
                if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
                    return mid;
                } else if (arr[mid - 1] > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }

        return -1;
    }

    // ---------- Element with minimum absolute difference from key ----------
    public static int minDifferenceInASortedArray(int[] arr, int key) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (key == arr[mid]) {
                return arr[mid];
            } else if (key < arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        // key is smaller than everything / larger than everything
        if (end < 0) {
            return arr[start];
        }
        if (start >= arr.length) {
            return arr[end];
        }

        int leftDiff = Math.abs(key - arr[end]);
        int rightDiff = Math.abs(arr[start] - key);

        return leftDiff <= rightDiff ? arr[end] : arr[start];
    }

    // ---------- First 1 in a sorted binary array ----------
    public static int firstOneInABinarySortedArray(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int key = 1;
        int start = 0;
        int end = Math.min(1, arr.length - 1);

        while (end < arr.length - 1 && key > arr[end]) {
            start = end;
            end = Math.min(end * 2, arr.length - 1);
        }
        return firstOccurrence(arr, start, end, key);
    }

    // ---------- Search in a (very long / "infinite") sorted array ----------
    public static int infiniteSortedArray(int[] arr, int key) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int start = 0;
        int end = Math.min(1, arr.length - 1);

        while (end < arr.length - 1 && key > arr[end]) {
            start = end;
            end = Math.min(end * 2, arr.length - 1);
        }
        return binarySearchHelper(arr, start, end, key);
    }

    // ---------- Floor: greatest element <= target (returns the value, -1 if none) ----------
    public static int findFloor(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        int ans = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                ans = arr[mid];
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return ans;
    }

    // ---------- Nearly sorted array (each element at most 1 away from its place) ----------
    public static int nearlySortedArray(int[] arr, int target) {

        if (arr == null || arr.length == 0) {
            return -1;
        }

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (mid - 1 >= start && arr[mid - 1] == target) {
                return mid - 1;
            }

            if (mid + 1 <= end && arr[mid + 1] == target) {
                return mid + 1;
            }

            if (target < arr[mid]) {
                end = mid - 2;
            } else {
                start = mid + 2;
            }
        }

        return -1;
    }

    public static int binarySearchHelper(int[] arr, int start, int end, int target) {

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (target == arr[mid]) {
                return mid;
            } else if (target < arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return -1;
    }

    // ---------- Find element in a rotated sorted array ----------
    public static int findElementInTheRotatedSortedArray(int[] arr, int target) {

        if (arr == null || arr.length == 0) {
            return -1;
        }

        int end = arr.length - 1;

        int minIndex = countRotations(arr);

        int left = binarySearchHelper(arr, 0, minIndex - 1, target);

        int right = binarySearchHelper(arr, minIndex, end, target);

        if (left == -1) {
            return right;
        }

        return left;
    }

    // ---------- Count rotations (index of the minimum) ----------
    public static int countRotations(int[] arr) {

        int start = 0;
        int end = arr.length - 1;
        int n = arr.length;

        while (start <= end) {

            if (arr[start] <= arr[end]) {
                return start;
            }

            int mid = start + (end - start) / 2;

            int prev = (mid + n - 1) % n;
            int next = (mid + 1) % n;

            if (arr[mid] <= arr[next] && arr[mid] <= arr[prev]) {
                return mid;
            } else if (arr[start] <= arr[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return 0;
    }

    // ---------- Plain binary search (LeetCode style) ----------
    public int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target == nums[mid]) {
                return mid;
            } else if (target < nums[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    // ---------- Count of an element ----------
    public static int countOfTheElement(int[] arr, int key) {
        int first = firstOccurrence(arr, key);
        if (first == -1) {
            return 0;
        }
        return lastOccurrence(arr, key) - first + 1;
    }

    // ---------- Last occurrence ----------
    public static int lastOccurrence(int[] arr, int key) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        return lastOccurrence(arr, 0, arr.length - 1, key);
    }

    public static int lastOccurrence(int[] arr, int start, int end, int key) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int result = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (key == arr[mid]) {
                result = mid;
                start = mid + 1;
            } else if (key < arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return result;
    }

    // ---------- First occurrence ----------
    public static int firstOccurrence(int[] arr, int key) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        return firstOccurrence(arr, 0, arr.length - 1, key);
    }

    public static int firstOccurrence(int[] arr, int start, int end, int key) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int result = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (key == arr[mid]) {
                result = mid;
                end = mid - 1;
            } else if (key < arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return result;
    }

    // ---------- Order-agnostic binary search ----------
    public static int orderAgnosticSearch(int[] arr, int ele) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int start = 0;
        int end = arr.length - 1;

        if (arr[end] > arr[start]) {
            return binarySearch(arr, ele);
        } else {
            return descendingBinarySearch(arr, ele);
        }
    }

    public static int descendingBinarySearch(int[] arr, int ele) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (ele == arr[mid]) {
                return mid;
            } else if (ele < arr[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int ele) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (ele == arr[mid]) {
                return mid;
            } else if (ele < arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        BinarySearch b = new BinarySearch();

        System.out.println("findMin (expect 0): " + b.findMin(new int[]{4, 5, 6, 7, 0, 1, 2}));
        bsInSortedKaMatrix(new int[][]{{1, 4, 7, 11}, {2, 5, 8, 12}, {3, 6, 9, 16}}, 9); // Found at: 2, 2
        System.out.println("findPeakElement (expect index 5): "
                + b.findPeakElement(new int[]{1, 2, 1, 3, 5, 6, 4}));
        System.out.println("peakElement (expect index 2): " + peakElement(new int[]{1, 2, 3, 1}));
        System.out.println("minDifference (expect 10): "
                + minDifferenceInASortedArray(new int[]{1, 3, 8, 10, 15}, 12));
        System.out.println("firstOne (expect 3): "
                + firstOneInABinarySortedArray(new int[]{0, 0, 0, 1, 1, 1, 1}));
        System.out.println("infinite (expect index 4): "
                + infiniteSortedArray(new int[]{2, 4, 6, 8, 10, 12, 14, 16}, 10));
        System.out.println("floor (expect 2): " + findFloor(new int[]{1, 2, 8, 10, 12, 19}, 5));
        System.out.println("nearlySorted (expect index 2): "
                + nearlySortedArray(new int[]{10, 3, 40, 20, 50, 80, 70}, 40));
        System.out.println("rotated search (expect index 4): "
                + findElementInTheRotatedSortedArray(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
        System.out.println("countRotations (expect 4): "
                + countRotations(new int[]{4, 5, 6, 7, 0, 1, 2}));
        System.out.println("search (expect index 4): "
                + b.search(new int[]{-1, 0, 3, 5, 9, 12}, 9));
        System.out.println("count (expect 3): " + countOfTheElement(new int[]{1, 2, 2, 2, 3}, 2));
        System.out.println("orderAgnostic (expect index 3): "
                + orderAgnosticSearch(new int[]{9, 7, 5, 3, 1}, 3));
    }
}
