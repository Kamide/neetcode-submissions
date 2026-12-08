type NodeId = number;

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
  countComponents(order: number, edges: [NodeId, NodeId][]): number {
    const adjacencyList = new Map<NodeId, Set<NodeId>>()

    for (const [parent, child] of edges) {
      getOrInsertComputed(adjacencyList, parent, createSet).add(child)
      getOrInsertComputed(adjacencyList, child, createSet).add(parent)
    }

    const visited = new Set<NodeId>()
    const queue: NodeId[] = []
    let queueHead = 0

    let components = 0

    for (let node: NodeId = 0; node < order; node += 1) {
      if (visited.has(node)) {
        continue
      }

      components += 1

      for (queue.push(node); queueHead < queue.length; queueHead += 1) {
        const current = queue[queueHead]

        if (visited.has(current)) {
          continue
        }

        visited.add(current)

        const neighbors = adjacencyList.get(current)

        if (neighbors == null) {
          continue
        }

        for (const neighbor of neighbors) {
          if (!visited.has(neighbor)) {
            queue.push(neighbor)
          }
        }
      }
    }

    return components
  }
}
