int sumOfUnique(int* nums, int size) {
    int freq[101] = {0}, sum = 0;
    for (int i = 0; i < size; i++) freq[nums[i]]++;
    for (int i = 1; i <= 100; i++) if (freq[i] == 1) sum += i;
    return sum;
}
