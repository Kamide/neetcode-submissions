func hasDuplicate(nums []int) bool {
	visited := make(map[int]struct{}, len(nums))

	for _, num := range nums {
		if _, duplicate := visited[num]; duplicate {
			return true
		}

		visited[num] = struct{}{}
	}

	return false
}
