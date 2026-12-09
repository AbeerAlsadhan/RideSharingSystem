# Ride-Sharing System (BST Indexes)

A command-line ride-sharing system in Java, built for the Data Structures course (CSC 212, Phase 2).
Riders, drivers and rides are stored in binary search trees, with one tree per search field, so that
lookups, conflict checks and sorted listings do not need to scan every record.

## Features

- Load riders, drivers and rides from CSV files
- Schedule private rides (one rider) and shared rides (two or more riders)
- Detect scheduling conflicts for riders and drivers with a single tree search
- Cancel rides, and remove riders or drivers with their rides (cascade removal)
- Search riders by ID, name or home city, and drivers by ID or vehicle type
- Find rides in a pickup-time range, and drivers available for a time slot
- Report the size and height of every index, and the key comparisons of a search

## Data structures

- **Generic BST** (`BST`, `IBST`): insert, remove, search, in-order traversal, range search,
  height, and a key-comparison counter.
- **AVL tree** (`AVL`): a self-balancing BST that implements the same `IBST` interface.
  It replaces the BST in all nine indexes and keeps them balanced, even though the IDs are
  inserted in increasing order. Schedules and shared-ride participants still use the BST.
- **Nine indexes**, three per entity:

  | Entity  | Indexes                             |
  |---------|-------------------------------------|
  | Riders  | by ID, by name, by home city        |
  | Drivers | by ID, by plate number, by vehicle type |
  | Rides   | by ID, by pickup location, by pickup time |

  Fields that can repeat (name, city, vehicle type, pickup location, pickup time) use a
  **BST inside a BST**: the outer tree is keyed by the field, and each node holds an inner tree
  of the matching objects keyed by ID.
- **Schedules**: each rider and driver keeps a BST of rides keyed by time slot. Two time slots
  compare as equal when they overlap, so `getSchedule().findKey(slot)` detects a conflict.
  A ride that starts exactly when another ends is not a conflict.

## Tree heights after loading

| Index | Size | Height | Minimum height |
|---|---|---|---|
| RIDERS_BY_ID | 100 | 7 | 7 |
| DRIVERS_BY_ID | 30 | 5 | 5 |
| RIDES_BY_ID | 40 | 6 | 6 |

With a plain BST, the rider-ID, driver-ID and ride-ID indexes had heights 100, 30 and 40, because
the IDs are inserted in increasing order. The AVL tree brings each of them down to the minimum.

## How to run

Requires Java 8 or later. From the project folder:

```bash
javac -d out src/*.java
java -cp out Main
```

The CSV files must be in the folder you run from (the project folder).

## Project structure

```
RideSharingSystem/
├── src/              Java source files
├── docs/             Project report (PDF)
├── riders_100.csv
├── drivers_30.csv
└── rides_40.csv
```

## Report

The full report is in [`docs/CSC212_Project_Phase2_Report.pdf`](docs/CSC212_Project_Phase2_Report.pdf).
It covers the class diagram, the complexity analysis of every BST and system method with a
comparison to Phase 1, the nested BST indexes, the real tree shapes, time slots as BST keys,
and the bonus.

## Team

Developed as a team project for CSC 212 (Data Structures), King Saud University.

| Member | Code | Report |
|---|---|---|
| Sara Alhaqbani | DateTime, TimeSlot, Ride, PrivateRide, SharedRide | Class diagram, complexity of BST methods, time slots as BST keys |
| Abeer Alsadhan | RideSharingSystem, Main | Complexity of system methods, comparison with Phase 1, BSTs inside BSTs |
| Jana Alhakami | BST, BSTNode, Person, Rider, Driver | Real tree shapes, index heights, key comparisons, balancing the indexes |
