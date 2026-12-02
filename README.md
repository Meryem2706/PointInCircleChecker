# 2D Circle Boundary Inclusion Checker

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Topic](https://img.shields.io/badge/Topic-Analytical%20Geometry-0969DA?style=for-the-badge)

A **Java** geometry utility that checks whether a given Cartesian coordinate $(x, y)$ lies inside or on the boundary of a circle centered at $(0, 0)$ with radius $10$.

## Overview
- **Constant-Time Distance Check:** Evaluates radial distance from the origin ($\sqrt{x^2 + y^2}$) in $O(1)$ time.
- **Boundary Inclusion:** Accurately classifies both interior and perimeter points (`distance <= 10`).

## Run Locally
    javac PointInCircleChecker.java
    java PointInCircleChecker
