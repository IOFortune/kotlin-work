
 // Task 7.7.1: statistics functions

// Calculates the median (middle value) of a list of numbers.
fun median(data: List<Float>): Float {

    // Checks whether the list is empty.
    if (data.isEmpty()) {

        // Throws an exception because we cannot calculate
        // the median when there are no numbers.
        throw IllegalArgumentException("Cannot calculate median of an empty list")
    }

    // Sorts the numbers from smallest to largest.
    val sortedData = data.sorted()

    // Finds how many numbers are in the list.
    val size = sortedData.size

    // Checks whether the list contains an odd or even number of values.
    return if (size % 2 == 1) {

        // If odd, return the single middle number.
        sortedData[size / 2]

    } else {

        // If even, find the two middle numbers.
        val middle1 = sortedData[size / 2 - 1]
        val middle2 = sortedData[size / 2]

        // Add the two middle numbers and divide by two.
        (middle1 + middle2) / 2
    }
}


// Fetches and displays the statistics for the list.
fun displayStatistics(data: List<Float>) {

    // Fetches the smallest number in the list.
    val minimum = data.minOrNull()

    // Fetches the largest number in the list.
    val maximum = data.maxOrNull()

    // Fetches the average by adding all numbers and dividing by the count.
    val average = data.average()

    // Uses our median function to fetch the middle value.
    val middle = median(data)

    // Displays all the calculated statistics.
    println("Minimum: $minimum")
    println("Maximum: $maximum")
    println("Mean: $average")
    println("Median: $middle")
}
