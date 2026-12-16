# bezier-curve-visualizer
A Java applet implementing Bézier curves and surfaces from scratch, demonstrating how varying control points influence curve geometry.

# Bézier Curve Visualizer

A Java applet that draws eight Bézier curves and three Bézier surface patches, one pixel at a time. It calculates each point from the control points using Bernstein polynomials.

The curves run along the bottom of the canvas. Above them, three patterns of dots show how a 3 × 3, 4 × 4, or 6 × 6 grid of control points shapes a surface in two dimensions. Move the mouse over the canvas to see its coordinates in the status bar. The origin is at the bottom left.

## Run locally

Use a JDK 8 installation that includes [Applet Viewer](https://docs.oracle.com/javase/8/docs/technotes/tools/windows/appletviewer.html). The viewer runs the applet in its own window.

Save the following as `graphicsproj3.htm` alongside `project3.java` if you don't already have the launcher.

```html
<html>
  <body>
    <applet code="project3.class" width="900" height="500"></applet>
  </body>
</html>
```

From the directory containing both files, run

```sh
javac project3.java
appletviewer graphicsproj3.htm
```

## Try changing a curve

The leftmost curve starts at `(20, 11)` and ends at `(30, 10)`. Its middle control point pulls the curve up and to the right.

In `paint()`, change the middle point from `(40, 120)` to `(40, 60)`. Recompile and reopen the viewer. The endpoints stay fixed, while the curve flattens. Halfway through the curve, at `u = 0.5`, the curve drops by exactly 30 pixels.

## How it works

For a curve with $n + 1$ control points, `BezierCurve.computeBezPt()` calculates a weighted sum of their positions.

$$
B(u) = \sum_{i=0}^{n} \binom{n}{i} (1-u)^{n-i} u^i P_i, \qquad 0 \le u \le 1
$$

For the three-point example, the weights at `u = 0.5` are ¼, ½, and ¼. That's why moving the middle point by 60 pixels moves the curve by 30 pixels there.

`BezierCurve` samples each curve at 1,001 positions, including both endpoints. `BezierSurface` applies the same weighting in two directions, using parameters `u` and `v` to plot a 31 × 31 grid of samples per patch.

## Credits

Chad Bentz wrote this project for CIS 480 Computer Graphics in Fall 2006. The Bézier algorithms were adapted from Chapter 8 of *Computer Graphics with OpenGL* by Donald Hearn and M. Pauline Baker.
