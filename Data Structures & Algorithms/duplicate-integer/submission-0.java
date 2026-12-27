class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> li = new HashSet<>();
        for(int num:nums){
            if(li.contains(num)){
                return true;
            }
            li.add(num);
        }
        return false;
        }
    }
