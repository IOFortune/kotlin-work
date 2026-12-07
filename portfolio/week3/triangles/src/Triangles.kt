// COMP2850 Portfolio: Week 2
// Functions for working with triangle geometry

import kotlin.math.sqrt

typealias Triangle = Triple<Double,Double,Double>

// Add isValidTriangle() and triangleArea() functions here
// Represents a triangle using three Double values,
// one for each of its side lengths.


// Checks whether the three side lengths can form a valid triangle.
fun isValidTriangle(triangle: Triangle): Boolean {

    // Gets the length of each of the three sides.
    val a = triangle.first
    val b = triangle.second
    val c = triangle.third

    // A triangle is valid if every side is shorter than
    // the combined length of the other two sides.
    return a < b + c &&
           b < a + c &&
           c < a + b
}


// Calculates and returns the area of a triangle.
fun triangleArea(triangle: Triangle): Double {

    // First, check whether the triangle is valid.
    if (!isValidTriangle(triangle)) {

        // If the triangle is invalid, throw an exception.
        // This stops the calculation and tells the user what went wrong.
        throw IllegalArgumentException("Invalid triangle")
    }

    // Gets the length of each side.
    val a = triangle.first
    val b = triangle.second
    val c = triangle.third

    // Calculates half of the triangle's perimeter.
    val s = (a + b + c) / 2

    // Uses Heron's formula to calculate the area.
    // Returns the calculated area without printing anything.
    return kotlin.math.sqrt(s * (s - a) * (s - b) * (s - c))
}