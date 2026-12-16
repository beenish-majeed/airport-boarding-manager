<div align="center">

<img src="https://cdn.jsdelivr.net/gh/jdecked/twemoji@15.1.0/assets/svg/2708.svg" width="180" alt="✈️" />

<h2>Airport Boarding Manager</h2>

<p>A console-based Java application for managing airline passengers, boarding passes, and VIP-priority boarding.</p>

<p>
  <img src="https://img.shields.io/badge/Java-8%2B-55ACEE?labelColor=55ACEE" alt="Java 8+" />
  <img src="https://img.shields.io/badge/Console-App-55ACEE?labelColor=55ACEE" alt="Console" />
  <img src="https://img.shields.io/badge/Storage-File-55ACEE?labelColor=55ACEE" alt="File storage" />
  <img src="https://img.shields.io/badge/Status-Active-55ACEE?labelColor=55ACEE" alt="Status" />
</p>

</div>

---

## Overview

Airport Boarding Manager simulates how an airport gate handles passengers. It stores passenger records, generates boarding passes, searches and sorts records, and boards passengers in order, with VIP passengers always first. Records are saved to a file so they persist between runs.

## Features

- Add passengers with a Ticket ID, name, seat, and VIP status
- Generate and display boarding passes
- Board the next passenger (VIP first, then Regular)
- Search passengers by Ticket ID
- Display all passenger records
- Sort records by name or Ticket ID
- Save and load records to `passengers.txt`

## Boarding Flow

## Boarding Flow

```mermaid
flowchart LR
    A([Passenger added]) --> B{VIP?}
    B -- Yes --> C[VIP PriorityQueue]
    B -- No --> D[Regular Queue]
    C --> E([Board next passenger])
    D --> E

    classDef skyblue fill:#55ACEE,stroke:#55ACEE,color:#ffffff
    class A,B,C,D,E skyblue
```

## Data Structures

| Structure | Used for |
|---|---|
| `ArrayList` | Storing all passenger records |
| `Queue` (`LinkedList`) | Regular boarding order (first in, first out) |
| `PriorityQueue` | VIP boarding order |
| Linear Search | Finding a passenger by Ticket ID |
| Bubble Sort | Sorting records by name or Ticket ID |

## Getting Started

### Requirements

- Java JDK 8 or higher
- A terminal, or an IDE such as IntelliJ IDEA, NetBeans, or Eclipse

### Installation

```bash
git clone https://github.com/<your-username>/airport-boarding-manager.git
cd airport-boarding-manager
```

### Run

```bash
javac *.java
java Main
```

## Usage

| Option | Action |
|:---:|---|
| `1` | Add a passenger |
| `2` | Generate a boarding pass |
| `3` | Board the next passenger |
| `4` | Search by Ticket ID |
| `5` | Display all passengers |
| `6` | Sort by name |
| `7` | Sort by Ticket ID |
| `8` | Save records |
| `9` | Load records |
| `0` | Exit |

## Data Format

Each passenger is saved as one line in `passengers.txt`:

```
TicketID|Name|Seat|VIP
```

## Notes

- Avoid using `|` in names, since it separates fields in the saved file.
- Load records before adding new passengers to avoid duplicates.
  
<div align="center">
  <sub>Built with Java · Designed for clarity and learning</sub>
</div>