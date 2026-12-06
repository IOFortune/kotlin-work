// Task 7.7.1: data handling functions

import kotlin.io.path.Path
import kotlin.io.path.forEachLine

// Reads numbers from a file and returns them as a list.
fun readData(filename: String): List<Float> {

    // buildList creates a list and allows us to add items while building it.
    return buildList {

        // Opens the file and goes through it one line at a time.
        Path(filename).forEachLine {

            // Converts each line of text into a floating-point number
            // and adds that number to the list.
            add(it.toFloat())
        }
    }
}