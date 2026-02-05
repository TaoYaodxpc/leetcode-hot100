package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/28
 * @Version v1.0
 * @description
 */
public class P274 {

    public int hIndex(int[] citations) {
        int len = citations.length;
        int[] cnt = new int[len + 1];
        for (int i = 0; i < len; i++) {
            for (int j = 0; j <= citations[i] && j <= len; j++) {
                cnt[j]++;
            }
        }
        for (int i = len; i >= 0; i--) {
            if (cnt[i] >= i) {
                return i;
            }
        }
        return 0;
    }

    public int hIndexBetter(int[] citations) {
        int len = citations.length;
        for (int i = len; i >= 0; i--) {
            int cnt = 0;
            for (int j = 0; j < len; j++) {
                if (citations[j] >= i) {
                    cnt++;
                }
                if (cnt >= i) {
                    return i;
                }
            }
        }
        return 0;
    }

    public int hIndexBest(int[] citations) {
        int len = citations.length;
        int[] cnt = new int[len + 1];
        for (int i = 0; i < len; i++) {
            if (citations[i] >= len) {
                cnt[len]++;
            } else {
                cnt[citations[i]]++;
            }
        }
        for (int i = len; i > 0; i--) {
            if (cnt[i] >= i) {
                return i;
            }
            cnt[i - 1] += cnt[i];
        }
        return 0;
    }

    public int hIndexBestAgain(int[] citations) {
        int len = citations.length;
        int lCnt = 0;
        for (int i = 0; i < len;) {
            if (citations[i] >= len) {
                lCnt++;
                citations[i] = 0;
                i++;
            } else if (citations[i] > 0){
                int index = citations[i];
                if (citations[index] <= 0) {
                    citations[index]--;
                    citations[i] = 0;
                    i++;
                    continue;
                }
                swap(citations, index, i);
                citations[index] = -1;
            } else {
                i++;
            }
        }
        if (lCnt >= len) {
            return len;
        }
        citations[len - 1] -= lCnt;
        for (int i = len - 1; i > 0; i--) {
            if (-citations[i] >= i) {
                return i;
            }
            citations[i - 1] += citations[i];
        }
        return 0;
    }

    private void swap(int[] nums, int l, int r) {
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }

    public static void main(String[] args) {
        P274 p274 = new P274();
        int[] citations = {3,0,6,1,5};
        p274.hIndexBestAgain(citations);
    }
}
