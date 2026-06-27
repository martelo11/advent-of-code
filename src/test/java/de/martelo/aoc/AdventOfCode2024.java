package de.martelo.aoc;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

public class AdventOfCode2024 {

   @Test
   void day1() throws IOException {
      List<String> lines = Files.readAllLines(AocInput.get(2024, 1));
      ArrayList<Integer> left = new ArrayList<>();
      ArrayList<Integer> right = new ArrayList<>();
      lines.stream()
          .map(String::trim)
          .map(line -> line.split("   "))
          .forEach(line -> {
             left.add(Integer.parseInt(line[0]));
             right.add(Integer.parseInt(line[1]));
          });
      Collections.sort(left);
      Collections.sort(right);
      System.out.println(left);
      System.out.println(right);
      var sum = IntStream.range(0, left.size())
          .map(i -> left.get(i) - right.get(i))
          .map(Math::abs)
          .sum();
      System.out.println(sum);
      Assertions.assertThat(sum).isEqualTo(1646452);

      var sim = IntStream.range(0, left.size())
          .mapToLong(i -> {
             var n = left.get(i);
             var c = right.stream().filter(r-> r.equals(n)).count();
             return n*c;
          })
          .map(Math::abs)
          .sum();
      System.out.println(sim);
      Assertions.assertThat(sim).isEqualTo(23609874);
   }


   @Test
   void day2_Part1() throws IOException {
      List<String> lines = Files.readAllLines(AocInput.get(2024, 2));
      var numberValid= lines.stream()
       .map(String::trim)
       .map(line -> line.split(" "))
       .map(arr -> Arrays.stream(arr).mapToInt(Integer::parseInt).toArray())
       .map(intArray -> {
          // System.out.println(Arrays.toString(intArray));
          boolean isIncreasing = IntStream.range(0, intArray.length - 1)
              .allMatch(i -> intArray[i + 1] > intArray[i]);
          boolean isDecreasing = IntStream.range(0, intArray.length - 1)
              .allMatch(i -> intArray[i + 1] < intArray[i]);
          // System.out.println("isIncreasing: " + isIncreasing);
          // System.out.println("isDecreasing: " + isDecreasing);
          var isValidRange = isIncreasing || isDecreasing;

          var isValidDiff= IntStream.range(0, intArray.length - 1)
              .mapToObj(i -> {
                 int diff = intArray[i + 1] - intArray[i];
                 //System.out.println(diff);
                 return (diff == 1 || diff == 2 || diff == 3 || diff == -1 || diff == -2 || diff == -3);
              }).reduce(Boolean::logicalAnd)
              .orElse(false);
          // System.out.println(isValidDiff && isValidRange);
          return isValidDiff && isValidRange ? 1 : 0;
       }).reduce(Integer::sum).get();
      Assertions.assertThat(numberValid).isEqualTo(242);
   }

   @Test
   void day2_Part2() throws IOException {
      List<String> lines = Files.readAllLines(AocInput.get(2024, 2));
      var numberValid= lines.stream()
          .map(String::trim)
          .map(line -> line.split(" "))
          .map(arr -> Arrays.stream(arr).mapToInt(Integer::parseInt).toArray())
          .map(intArray -> {
             // System.out.println(Arrays.toString(intArray));
             boolean isIncreasing = IntStream.range(0, intArray.length - 1)
                 .allMatch(i -> intArray[i + 1] > intArray[i]);
             boolean isDecreasing = IntStream.range(0, intArray.length - 1)
                 .allMatch(i -> intArray[i + 1] < intArray[i]);
             // System.out.println("isIncreasing: " + isIncreasing);
             // System.out.println("isDecreasing: " + isDecreasing);
             var isValidRange = (isIncreasing || isDecreasing) ? 0 : 1;

             var isValidDiff= IntStream.range(0, intArray.length - 1)
                 .mapToObj(i -> {
                    int diff = intArray[i + 1] - intArray[i];
                    //System.out.println(diff);
                    return (diff == 1 || diff == 2 || diff == 3 || diff == -1 || diff == -2 || diff == -3) ? 0 : 1   ;
                 }).reduce(Integer::sum)
                 .orElseThrow();
             // System.out.println(isValidDiff && isValidRange);
             return (isValidDiff + isValidRange) <= 1 ? 1 : 0;
          }).reduce(Integer::sum).orElseThrow();
      Assertions.assertThat(numberValid).isEqualTo(577);
   }
}
