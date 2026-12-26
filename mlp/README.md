# Multilayer Perceptron from scratch (Java)

A neural network with three hidden layers, written in plain Java without machine learning libraries.
It classifies 2D points into four categories.

Team project (3 students) for the Computational Intelligence course,
Computer Science and Engineering, University of Ioannina, 2025-26.

## What it does
- Generates 8,000 random points in the square [0,2] x [0,2]: 4,000 for training, 4,000 for testing
- Trains with backpropagation and mini-batch gradient descent (batch size 200, learning rate 0.005)
- Hidden layers can use tanh, logistic or ReLU; the output layer is logistic
- Stops after at least 800 epochs once the error settles, or after 2,000 epochs

With 20-20-20 hidden neurons and tanh, test accuracy is about 93-95% (it varies between runs,
because data and initial weights are random).

## How to run
Requires a JDK.

    javac *.java
    java CreateFiles
    java SDT3

`CreateFiles` creates `sdtPoints.txt`. `SDT3` prints the error per epoch and the test accuracy,
and writes `right.txt` and `wrong.txt`. Network size, batch size and activation functions
are set in `SDT3.java` (1 = tanh, 2 = logistic, 3 = ReLU).
