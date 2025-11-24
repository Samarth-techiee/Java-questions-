public static int binarySearch(int[] arr, int key) {
    int left = 0, right = arr.length - 1;

    while (left <= right) {
        int mid = (left + right) / 2;

        if (arr[mid] == key) return mid;
        else if (key < arr[mid]) right = mid - 1;
        else left = mid + 1;
    }
    return -1;
}