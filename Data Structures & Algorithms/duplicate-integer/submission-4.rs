use std::collections::HashSet;

impl Solution {
    pub fn has_duplicate(nums: Vec<i32>) -> bool {
        let mut visited = HashSet::new();

        for num in nums.iter() {
            if !visited.insert(num) {
                return true;
            }
        }

        false
    }
}
