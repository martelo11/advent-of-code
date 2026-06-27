package de.martelo.aoc

import org.assertj.core.api.Assertions
import org.junit.jupiter.api.Test

import java.nio.file.Files
import java.util.stream.IntStream

class AdventOfCode_2024 {

    @Test
    /* --- Day 1: Historian Hysteria --- */
    void day1() throws IOException {
        List<String> lines = Files.readAllLines(AocInput.get(2024, 1))
        List<Integer> left = []
        List<Integer> right = []
        lines.each { line ->
            def parts = line.trim().split('   ')
            left.add(Integer.parseInt(parts[0]))
            right.add(Integer.parseInt(parts[1]))
        }
        left.sort()
        right.sort()
        println left
        println right
        def sum = IntStream.range(0, left.size())
                .map { i -> Math.abs(left[i] - right[i]) }
                .sum()
        println sum
        Assertions.assertThat(sum).isEqualTo(1646452)

        def sim = IntStream.range(0, left.size())
                .mapToLong { i ->
                    def n = left[i]
                    def c = right.stream().filter { r -> r == n }.count()
                    return n * c
                }
                .map(Math::abs)
                .sum()
        println sim
        Assertions.assertThat(sim).isEqualTo(23609874)
    }

    @Test
    /* --- Day 2: Red-Nosed Reports --- */
    void day2_Part1() throws IOException {
        List<String> lines = Files.readAllLines(AocInput.get(2024, 2))
        def numberValid = lines.stream()
                .map { it.trim().split(' ') }
                .map { arr -> arr.collect { Integer.parseInt(it) } as int[] }
                .map { intArray ->
                    boolean isIncreasing = IntStream.range(0, intArray.length - 1)
                            .allMatch { i -> intArray[i + 1] > intArray[i] }
                    boolean isDecreasing = IntStream.range(0, intArray.length - 1)
                            .allMatch { i -> intArray[i + 1] < intArray[i] }
                    def isValidRange = isIncreasing || isDecreasing

                    def isValidDiff = IntStream.range(0, intArray.length - 1)
                            .mapToObj { i ->
                                int diff = intArray[i + 1] - intArray[i]
                                return (diff == 1 || diff == 2 || diff == 3 || diff == -1 || diff == -2 || diff == -3)
                            }
                            .reduce(Boolean::logicalAnd)
                            .orElse(false)
                    return isValidDiff && isValidRange ? 1 : 0
                }
                .reduce(Integer::sum)
                .get()
        Assertions.assertThat(numberValid).isEqualTo(242)
    }

    @Test
    /* --- Day 2: Red-Nosed Reports --- */
    void day2_Part2() throws IOException {
        List<String> lines = Files.readAllLines(AocInput.get(2024, 2))
        def numberValid = lines.stream()
                .map { it.trim().split(' ') }
                .map { arr -> arr.collect { Integer.parseInt(it) } as int[] }
                .map { intArray ->
                    boolean isIncreasing = IntStream.range(0, intArray.length - 1)
                            .allMatch { i -> intArray[i + 1] > intArray[i] }
                    boolean isDecreasing = IntStream.range(0, intArray.length - 1)
                            .allMatch { i -> intArray[i + 1] < intArray[i] }
                    def isValidRange = (isIncreasing || isDecreasing) ? 0 : 1

                    def isValidDiff = IntStream.range(0, intArray.length - 1)
                            .mapToObj { i ->
                                int diff = intArray[i + 1] - intArray[i]
                                return (diff == 1 || diff == 2 || diff == 3 || diff == -1 || diff == -2 || diff == -3) ? 0 : 1
                            }
                            .reduce(Integer::sum)
                            .orElseThrow()
                    return (isValidDiff + isValidRange) <= 1 ? 1 : 0
                }
                .reduce(Integer::sum)
                .orElseThrow()
        Assertions.assertThat(numberValid).isEqualTo(577)
    }

    @Test
    /* --- Day 3: Mull It Over --- */
    void day3_Part1() throws IOException {
        List<String> lines = Files.readAllLines(AocInput.get(2024, 3))
        def sumAll = lines.stream()
                .map { it ->
                    def pattern = ~/\bmul\((\d+),\s*(\d+)\)/
                    def matcher = pattern.matcher(it)
                    def sum = 0
                    matcher.each { sum = sum + (Integer.parseInt(it[1].toString()) * Integer.parseInt(it[2].toString())) }
                    return sum
                }
                .reduce { a, b -> a + b }
        Assertions.assertThat(sumAll.get()).isEqualTo(170068701)
    }

    @Test
    /* --- Day 3: Mull It Over --- */
    void day3_Part2() throws IOException {
        List<String> lines = Files.readAllLines(AocInput.get(2024, 3))
        def sumAll = lines.stream()
                .map { it ->
                    def pattern = ~/\bmul\((\d+),\s*(\d+)\)|don't\(\)|do\(\)/
                    def matcher = pattern.matcher(it)
                    def sum = 0
                    def isDo = true
                    matcher.each {
                        def chk = it[0].toString()
                        if (chk.startsWith('do()')) {
                            isDo = true
                        } else if (chk.startsWith('don\'t()')) {
                            isDo = false
                        }
                        println chk + ' ' + isDo
                        if (chk.startsWith('mul') && isDo) {
                            sum = sum + (Integer.parseInt(it[1].toString()) * Integer.parseInt(it[2].toString()))
                        }
                    }
                    return sum
                }
                .reduce { a, b -> a + b }
        Assertions.assertThat(sumAll.get()).isEqualTo(78683433)
    }


    @Test
    /* --- Day 4: Ceres Search --- */
    void day4_Part1() throws IOException {

    }

    @Test
    /* --- Day 5: Print Queue --- */
    void day5_Part1() throws IOException {

    }

    @Test
    /* --- Day 6: Guard Gallivant --- */
    void day6_Part1_Devtest() throws IOException {
        String[] lines = '''....#.....
.........#
..........
..#.......
.......#..
..........
.#..^.....
........#.
#.........
......#...
'''.split('\n')
        lines.each { println it }
        def count = solve(lines, '#', new Point(6, 4))
        Assertions.assertThat(count).isEqualTo(41)
    }

    @Test
    /* --- Day 6: Guard Gallivant --- */
    // TODO Stacktrace -Xss256m
    void day6_Part1() throws IOException {
        String[] lines = Files.readAllLines(AocInput.get(2024, 6)).toArray(new String[0])
        lines.each { println it }
        // start Line 43, Column 37
        def count = solve(lines, '#', new Point(43, 37))
        Assertions.assertThat(count).isEqualTo(5318)
    }

    def directionsArr = [
            [0, -1], // up
            [1, 0], // right
            [0, 1], // down
            [-1, 0], // left
    ]

   Integer solve(String[] maze, String wall, Point start) {
        boolean[][] seen = new boolean[maze.size()][maze[0].length()]
        List<Point> path = []
        walk(maze, wall, start, 0, seen, path)
        int seenCount = Arrays.stream(seen).mapToInt(row -> (int) Arrays.stream(row).filter(v -> v).count()).sum()
        println "Seen positions: " + seenCount
        return seenCount
    }

    boolean walk(String[] maze, String wall, Point curr, Integer dirIdx, boolean[][] seen, List<Point> path) {
        // 1. base case
        // check out of bounds
        if (curr.l < 0 || curr.c >= maze[0].length() || curr.c < 0 || curr.l >= maze.size()) {
            println "basecase"
            return false
        }

        def next = new Point(curr.l + directionsArr[dirIdx][1], curr.c + directionsArr[dirIdx][0])
        seen[curr.l][curr.c] = true
        path.add(curr)
        println "Line ${curr.l + 1}, Column ${curr.c + 1}"

        // 2. base case
        if (next.l < 0 || next.c >= maze[0].length() || next.c < 0 || next.l >= maze.size()) {
            println "basecase prefetch"
            return false
        }
        // check if we reached wall
        while (maze[next.l][next.c] == wall) {
            // change direction to the next one in directionsArr
            dirIdx = (dirIdx + 1) % directionsArr.size()
            println "Change direction to ${dirIdx}"
            next = new Point(curr.l + directionsArr[dirIdx][1], curr.c + directionsArr[dirIdx][0])
        }

        // 3. recurse
        // pre

        while (walk(maze, wall, next, dirIdx, seen, path)) {
            return false
        }

        // post
        path.remove(path.size() - 1)
        return true
    }

    class Point {
        int l
        int c

        Point(int l, int c) {
            this.l = l
            this.c = c
        }
    }
}
