package de.martelo.aoc;

import com.google.common.collect.Sets;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class AdventOfCode2023 {

   @Test
   void day1_Part1() throws IOException {
      List<String> lines = Files.readAllLines(AocInput.get(2023, 1));

      Predicate<String> isNumber = s -> {
         try {
            return Integer.parseInt(s) > 0;
         } catch (NumberFormatException e) {
            return false;
         }
      };

      var sum = lines.stream()
            .map(String::trim)
            .map(line -> {
               System.out.println(line);
               int[] array = Arrays.stream(line.split("")).filter(isNumber).mapToInt(Integer::valueOf).toArray();
               // int i1 = Arrays.stream(array).peek(System.out::println).findFirst().orElse(0);
               int i1 = array[0];
               int i2 = array[array.length - 1];
               System.out.println(i1 + "" + i2);
               return i1 + "" + i2;
            })
            .mapToInt(Integer::valueOf)
            .sum();
      System.out.println(sum);
      Assertions.assertThat(sum).isEqualTo(54990);
   }

   @Test
   void day1_Part2() throws IOException {
      List<String> lines = Files.readAllLines(AocInput.get(2023, 1));

      Predicate<String> isNumber = s -> {
         try {
            return Integer.parseInt(s) > 0;
         } catch (NumberFormatException e) {
            return false;
         }
      };
      Map<String, String> numbers = Map.of("one", "1", "two", "2", "three", "3", "four", "4", "five", "5", "six", "6", "seven", "7", "eight", "8", "nine", "9");

      var sum = lines.stream()
            .map(String::trim)
            .map(line -> {
               String newLine = line;
               var firstKey = numbers.keySet().stream()
                     .filter(line::contains)
                     .findFirst().orElse("");
               newLine = newLine.replaceAll(firstKey, numbers.get(firstKey));

               var la = org.springframework.util.StringUtils.replace(newLine, "two", null);
               numbers.keySet().stream()
                     .filter(line::contains)
                     .findFirst().orElse("");
               // System.out.println(newLine.get());
               return newLine;
            })
            .map(line -> {
               System.out.println(line);
               int[] array = Arrays.stream(line.split("")).filter(isNumber).mapToInt(Integer::valueOf).toArray();
               // int i1 = Arrays.stream(array).peek(System.out::println).findFirst().orElse(0);
               int i1 = array[0];
               int i2 = array[array.length - 1];
               System.out.println(i1 + "" + i2);

               // System.out.println(list);
               return i1 + "" + i2;
            })
            .mapToInt(Integer::valueOf)
            .sum();
      System.out.println(sum);
      Assertions.assertThat(sum).isEqualTo(54498);
   }

   enum Cube {
      red, green, blue;

      static Cube of(String c) {
         return switch (c) {
            case "red" -> red;
            case "green" -> green;
            case "blue" -> blue;
            default -> throw new IllegalStateException("Unexpected value: " + c);
         };
      }
   }

   record Subset(Integer count, Cube cube) {
      public String toString() {
         return String.format("[" + count() + " " + cube.name() + "]");
      }
   }

   record Revealed(List<Subset> subsets) {
      public String toString() {
         return String.format("[" + subsets() + "]");
      }
   }

   record Game(String pk, Set<Revealed> revealedSet) {
      public String toString() {
         return String.format("[pk=" + pk + ", " + revealedSet() + "]");
      }
   }

   @Test
   void day2_Part1() throws IOException {
      List<String> lines = Files.readAllLines(AocInput.get(2023, 2));
      final Pattern compile = Pattern.compile("(\\d+)(?=:)");
      final Function<String, Game> toGame = line -> {
         Matcher matcher = compile.matcher(line);
         String pk = matcher.find() ? matcher.group(0) : "fail";

         return new Game(pk, Arrays.stream(line.substring(line.indexOf(":") + 1)
                     .split(";"))
               .map(String::trim)
               .map(r -> Arrays.stream(r.split(","))
                     .map(String::trim)
                     .map(s -> {
                        String[] s1 = s.split(" ");
                        return new Subset(Integer.valueOf(s1[0]), Cube.of(s1[1]));
                     })
                     .toList()
               )
               .map(Revealed::new)
               .collect(Collectors.toSet()));
      };

      Predicate<Subset> isTooMuch = subset -> switch (subset.cube()) {
         case red -> 12 < subset.count();
         case green -> 13 < subset.count();
         case blue -> 14 < subset.count();
      };

      Predicate<Game> gameIsPossible = game -> game.revealedSet().stream()
            .noneMatch(s -> s.subsets().stream().anyMatch(isTooMuch));

      var sum = lines.stream()
            .map(String::trim)
            .map(toGame)
            .filter(gameIsPossible)
            .peek(System.out::println)
            .map(Game::pk)
            .mapToInt(Integer::valueOf)
            .sum();
      System.out.println(sum);
      Assertions.assertThat(sum).isEqualTo(2406);
   }

   record Card(Set<Integer> winning, Set<Integer> mine) {
   }

   @Test
   void day4_Part1() throws IOException {
      List<String> lines = Files.readAllLines(AocInput.get(2023, 4));
//      List<Integer> cardInstances = Lists.newLinkedList();

      var sum = lines.stream()
            .map(String::trim)
            .map(line -> {
               var winning = Arrays.stream(line.substring(0, line.indexOf("|") - 1).split(" "))
                     .filter(StringUtils::isNotBlank)
                     .map(Integer::parseInt)
                     .collect(Collectors.toSet());
               var mine = Arrays.stream(line.substring(line.indexOf("|") + 1).split(" "))
                     .filter(StringUtils::isNotBlank)
                     .map(Integer::parseInt)
                     .collect(Collectors.toSet());
               return new Card(winning, mine);
            })
            .map(card -> {
               AtomicInteger count = new AtomicInteger(0);
               var intersect = Sets.intersection(card.winning(), card.mine());
               intersect.forEach(ignore -> count.getAndUpdate(c -> c == 0 ? 1 : c * 2));
               System.out.println(intersect + ", size:" + intersect.size() + " => " + count.get());
               return count.get();
            })
            .mapToInt(Integer::valueOf)
            .sum();
      System.out.println(sum);
      Assertions.assertThat(sum).isEqualTo(22897);
   }

}
