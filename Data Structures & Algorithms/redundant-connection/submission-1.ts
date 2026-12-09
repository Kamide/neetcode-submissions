type NodeId = number & { __type__: "NodeId" };
type AdjacencyList = Map<NodeId, Set<NodeId>>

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

function wouldCreateCycle(adjacencyList: AdjacencyList, source: NodeId, target: NodeId): boolean {
  const visited = new Set<NodeId>([source])
  const queue = [source]

  for (let head = 0; head < queue.length; head += 1) {
    const node = queue[head]

    if (node === target) {
      return true
    }

    const neighbors = adjacencyList.get(node)

    if (neighbors == null) {
      continue
    }

    for (const neighbor of neighbors) {
      if (visited.has(neighbor)) {
        continue
      }

      visited.add(neighbor)
      queue.push(neighbor)
    }
  }

  return false
}

class Solution {
  findRedundantConnection(edges: [NodeId, NodeId][]): [NodeId, NodeId] {
    const adjacencyList = new Map<NodeId, Set<NodeId>>()

    for (const [source, target] of edges) {
      if (wouldCreateCycle(adjacencyList, source, target)) {
        return [source, target]
      }

      getOrInsertComputed(adjacencyList, source, createSet).add(target)
      getOrInsertComputed(adjacencyList, target, createSet).add(source)
    }

    throw new Error("unreachable")
  }
}
