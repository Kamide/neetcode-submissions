let count = new Int32Array(128)

function minWindowOf(source: string, target: string): string {
  if (!source || !target || target.length > source.length)
    return ""

  count.fill(0)

  for (let index = 0; index < target.length; index++)
    count[target.charCodeAt(index)]++

  let minLeft = 0
  let minRight = Infinity

  for (let left = 0, right = 0, remaining = target.length; right < source.length; right++) {
    let candidate = source.charCodeAt(right)

    if (count[candidate] > 0)
      remaining--

    count[candidate]--

    while (remaining === 0) {
      if (right - left < minRight - minLeft) {
        minLeft = left
        minRight = right
      }

      let discarded = source.charCodeAt(left)

      count[discarded]++

      if (count[discarded] > 0)
        remaining++

      left++
    }
  }

  if (minRight === Infinity)
    return ""

  return source.slice(minLeft, minRight + 1)
}

class Solution {
  minWindow(s: string, t: string): string {
    return minWindowOf(s, t)
  }
}
