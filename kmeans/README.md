# K-means clustering from scratch (Java)

K-means written in plain Java without machine learning libraries.

Team project (3 students) for the Computational Intelligence course,
Computer Science and Engineering, University of Ioannina, 2025-26.

## What it does
- Generates 1,200 random 2D points: nine dense areas plus noise
- Runs k-means for K = 3, 5, 7, 9, 11 and 13
- Repeats each K 50 times with random initial centers and keeps the solution with the lowest error
  (sum of the distances of the points from their centers)

The error keeps falling as K grows. The sharpest bend is at K = 5, so the error alone
does not clearly reveal the nine areas.

## How to run
Requires a JDK.

    javac *.java
    java CreateFiles
    java SDO

`CreateFiles` creates `sdoPoints.txt`. `SDO` prints the error of every run and writes
the best centers for each K to `K_centers.txt`.
