// Task 7.7.1: program to compute stats for a numeric dataset

fun main(args: Array<String>) {

    // Checks whether the user has provided a filename.
    if (args.isEmpty()) {
        println("Please provide a data filename.")
        return
    }

    // Gets the filename from the first command-line argument.
    val filename = args[0]

    // Calls readData() to read the numbers from the file.
    val data = readData(filename)

    // Calls displayStatistics() to calculate and display the results.
    displayStatistics(data)
}
