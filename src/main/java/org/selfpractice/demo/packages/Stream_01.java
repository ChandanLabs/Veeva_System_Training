package org.selfpractice.demo.packages;

import java.util.List;

/*
Part A — Short-Circuiting Tracer:
Create a list of numbers List<Integer> nums = List.of(10, 15, 22, 33, 40, 55, 60);.
Write a stream pipeline that:
Uses .peek(n -> System.out.println("Inspecting: " + n)) to log every number entering the pipeline,
Filters only numbers divisible by 5 (n % 5 == 0),
Maps them to n * 2,
Filters results greater than 50,
Ends with .findFirst().
*/
public class Stream_01 {
    static void main() {
        List<Integer> nums = List.of(10, 15, 22, 33, 40, 55, 60);

        List<Integer> StreamOutput = nums.stream()
                .filter(n->n % 2 == 0)
                .map(n->n * 10)
                .toList();
        System.out.println(StreamOutput);

    }

}
