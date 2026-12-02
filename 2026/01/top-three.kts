#!/usr/bin/env -S kotlinc -script

import kotlin.system.exitProcess

val counts = mutableMapOf<Int, Long>()
System.`in`.bufferedReader().lineSequence().forEachIndexed { index, line ->
    val number = line.trim().toIntOrNull()
    if (number == null) {
        System.err.println("Expected an integer on line ${index + 1}.")
        exitProcess(1)
    }
    counts[number] = counts.getOrDefault(number, 0L) + 1
}

if (counts.size < 3) {
    System.err.println("Expected at least 3 distinct numbers, found ${counts.size}.")
    exitProcess(1)
}

val topThree = counts.keys
    .sortedWith(compareByDescending<Int> { counts.getValue(it) }.thenBy { it })
    .take(3)
val product = topThree.reduce(Int::times)

println("Three most common numbers: ${topThree.joinToString()}")
println("Product: $product")
