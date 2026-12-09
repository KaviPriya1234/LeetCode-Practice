int majorityElement(int* nums, int size) {
    int count = 0, candidate = 0;

    for (int i = 0; i < size; i++) {
        if (count == 0) {
            candidate = nums[i];
        }
        count += (nums[i] == candidate) ? 1 : -1;
    }

    return candidate;
}