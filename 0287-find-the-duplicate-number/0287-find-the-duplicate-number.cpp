#include <map>

class Solution {
public:
    int findDuplicate(vector<int>& nums) {
        map<int,int>mp;

        for(auto x :nums){
            mp[x]++;
        }

        for(auto &[first,second]:mp){
            if(second>=2)
            return first;
        }

        return 0;
        
    }
};