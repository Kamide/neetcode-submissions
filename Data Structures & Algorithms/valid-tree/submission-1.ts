type NodeId = number & { __type__: "Node" };

function getOrInsertComputed<K, V>(map: Map<K, V>, key: K, callback: () => V): V {
  if (map.has(key)) {
    return map.get(key)!
  }
  const value = callback()
  map.set(key, value)
  return value
}

function createSet<V>(): Set<V> {
  return new Set()
}

class Solution {
  validTree(n: number, edges: [NodeId, NodeId][]): boolean {
    const adjacencyList = new Map<NodeId, Set<NodeId>>()

    for (const [parent, child] of edges) {
      getOrInsertComputed(adjacencyList, parent, createSet).add(child)
      getOrInsertComputed(adjacencyList, child, createSet).add(parent)
    }

    const start = adjacencyList.keys().next().value

    if (start == null) {
      return n === 1
    }

    const visited = new Set<NodeId>()
    const queue: [NodeId, NodeId | null][] = [[start, null]]

    for (let head = 0; head < queue.length; head += 1) {
      const [node, parent] = queue[head]

      if (visited.has(node)) {
        return false
      }

      visited.add(node)

      for (const neighbor of adjacencyList.get(node)!) {
        if (neighbor !== parent) {
          queue.push([neighbor, node])
        }
      }
    }

    return visited.size === n
  }
}
