# Snapshot Array in Java

A SnapshotArray starts with all values at zero. Each call to snap returns a consecutive ID starting at zero. Later writes leave completed snapshots unchanged.

Each index has its own history of snapshot IDs and values. Repeated writes to the same index before a snapshot update one pending entry. Taking a snapshot just advances the ID. To read a completed snapshot, binary search for the first entry with a later ID and use its predecessor. If no predecessor exists, the value was still zero.

## Big O complexity

| Operation | Time |
| --- | --- |
| Construct an array of length n | O(n) |
| set | O(1) amortized |
| snap | O(1) worst case |
| get | O(log(h + 2)) worst case for h history entries at the requested index |

Total storage is O(n + H) for H entries across all histories. Taking consecutive snapshots without writes adds no history entries.

## Run

```sh
javac SnapshotArray.java
java SnapshotArray
```

The example reads index zero from two snapshots, then reads an untouched index.

```text
5
9
0
```
