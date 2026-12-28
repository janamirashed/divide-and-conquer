<div align="center">

# Divide and Conquer Algorithms

**Java implementations of randomized and deterministic selection algorithms and a divide-and-conquer minimum perimeter triangle solver, benchmarked across input sizes up to 10⁷ with Matplotlib plots.**

[![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Python](https://img.shields.io/badge/Python-3776AB?style=flat-square&logo=python&logoColor=white)](https://www.python.org/)

<sub>
<a href="#overview">Overview</a> &nbsp;·&nbsp;
<a href="#algorithms">Algorithms</a> &nbsp;·&nbsp;
<a href="#benchmark-results">Benchmarks</a> &nbsp;·&nbsp;
<a href="#project-structure">Structure</a> &nbsp;·&nbsp;
<a href="#running-locally">Run Locally</a>
</sub>

</div>

---

## Overview

**Problem 1** benchmarks three selection algorithms against each other across input sizes up to 10⁷, averaging 20 trials per data point on randomly generated arrays. **Problem 2** finds the minimum perimeter triangle from a set of 2D points using a divide-and-conquer approach adapted from the closest pair problem, running in O(n log n).

---

## Algorithms

| Algorithm | Problem | Complexity |
| :--- | :--- | :--- |
| Randomized Select | Selection (k-th smallest) | O(n) expected |
| Deterministic Select (Median of Medians) | Selection (k-th smallest) | O(n) worst-case |
| Native Sort Select | Selection (k-th smallest) | O(n log n) |
| Min Perimeter Triangle | Geometry | O(n log n) |

---

## Benchmark Results

### Selection Algorithm Performance (k = n/2, 20 trials each)

![Benchmark](analysis/benchmark.png)

Randomized select is the fastest in practice despite only having an expected O(n) bound; the constant factor overhead of median-of-medians makes deterministic select ~3.7× slower at n = 10⁷. Native sort is ~9.4× slower than randomized at n = 10⁷, reflecting the O(n log n) vs O(n) gap.

| Algorithm | n = 10⁶ | n = 10⁷ |
| :--- | ---: | ---: |
| Randomized | 8.04 ms | 82.13 ms |
| Deterministic | 31.35 ms | 302.17 ms |
| NativeSort | 65.81 ms | 773.90 ms |

---

## Project Structure

<details>
<summary><b>View directory tree</b></summary>

```text
divide-and-conquer/
├── src/
│   ├── main/java/com/algorithms/
│   │   ├── selection/
│   │   │   ├── SelectionAlgorithm.java     # interface
│   │   │   ├── RandomizedSelect.java       # CLRS 9.2
│   │   │   ├── DeterministicSelect.java    # CLRS 9.3 median of medians
│   │   │   ├── NativeSortSelect.java       # baseline
│   │   │   └── BenchmarkRunner.java        # outputs CSV
│   │   └── geometry/
│   │       ├── Point.java                  # record (x, y)
│   │       ├── FastScanner.java            # buffered stdin reader
│   │       ├── MinPerimeterTriangle.java   # divide and conquer solver
│   │       └── GeometryRunner.java         # reads stdin, prints results
│   └── test/java/com/algorithms/
│       ├── selection/SelectionTest.java
│       └── geometry/MinPerimeterTriangleTest.java
├── analysis/
│   ├── benchmark_plot.py                   # runs benchmark + saves chart
│   └── benchmark.png
├── samples/
│   ├── sample_input.txt
│   └── sample_output.txt
└── pom.xml
```

</details>

---

## Running Locally

**Prerequisites:** Java 17+, Maven, Python 3 with `matplotlib`

**Run all tests**
```bash
mvn test
```

**Build JAR**
```bash
mvn package
```

**Run selection benchmark + generate plot**
```bash
cd analysis
python3 benchmark_plot.py
# outputs analysis/benchmark.png
```

**Run geometry solver (reads from stdin)**
```bash
java -cp target/divide-and-conquer-1.0.0.jar com.algorithms.geometry.GeometryRunner
# pipe sample input
java -cp target/divide-and-conquer-1.0.0.jar com.algorithms.geometry.GeometryRunner < samples/sample_input.txt
```

---

<div align="center">
<sub>
<strong>Jana Rashed</strong> &nbsp;·&nbsp;
<a href="https://github.com/janamirashed">GitHub</a> &nbsp;·&nbsp;
<a href="https://www.linkedin.com/in/jana-rashed/">LinkedIn</a> &nbsp;·&nbsp;
<a href="https://janamirashed.github.io/my-portfolio/">Portfolio</a>
</sub>
</div>
