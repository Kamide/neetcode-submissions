class Solution {
  rob(theirs: number[]): number {
    switch (theirs.length) {
      case 0:
        return 0
      case 1:
        return theirs[0]
    }

    function robBetween(theirs: number[]): number {
      const houses = theirs.length

      switch (houses) {
        case 0:
          return 0
        case 1:
          return theirs[0]
      }

      const ours = new Uint32Array(houses)

      ours[0] = theirs[0]
      ours[1] = Math.max(theirs[0], theirs[1])

      for (let house = 2; house < houses; house++)
        ours[house] = Math.max(
          theirs[house] + ours[house - 2],
          ours[house - 1],
        )

      return ours[houses - 1]
    }

    return Math.max(
      robBetween(theirs.slice(0, -1)),
      robBetween(theirs.slice(1)),
    )
  }
}
