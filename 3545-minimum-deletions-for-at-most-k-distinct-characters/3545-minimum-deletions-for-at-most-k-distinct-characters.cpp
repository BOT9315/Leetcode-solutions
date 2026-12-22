class Solution {
public:
    int minDeletion(string s, int k) {
        int freq[26] = {0};

        for (char c : s) {
            freq[c - 'a']++;
        }

        vector<int> frequencies;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                frequencies.push_back(freq[i]);
            }
        }

        sort(frequencies.begin(), frequencies.end());

        int deletions = 0;
        int distinct = frequencies.size();

        // Remove characters with the smallest frequencies
        for (int i = 0; distinct > k; i++) {
            deletions += frequencies[i];
            distinct--;
        }

        return deletions;
    }
};