# Two pointers in Kotlin

Compare alphanumeric characters from opposite ends of a string. A separate read/write scan moves zeroes to the end of an integer array while preserving nonzero order. Text comparisons use Kotlin Char units.

## Big O complexity

Both scans take O(n) time and O(1) auxiliary space.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
true
```
