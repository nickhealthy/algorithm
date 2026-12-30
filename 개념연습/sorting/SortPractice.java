package sorting;

import java.util.*;
import java.util.function.Supplier;

/**
 * 정렬 연습 문제. 각 메서드를 구현하고 main을 실행하면 채점된다.
 * 입력은 채점기가 매번 새로 만들어 넘기므로 원본을 직접 정렬해도 된다.
 */
public class SortPractice {

    record Student(String name, int korean, int english, int math) {}

    // ───────────── 기본 ─────────────

    /**
     * 문제 1. int 배열을 내림차순으로 정렬한다.
     * [3, 1, 2] → [3, 2, 1]
     */
    static int[] descending(int[] numbers) {
//        Arrays.sort(numbers);
//        for (int left = 0, right = numbers.length - 1; left < right; left++, right--) {
//            int temp = numbers[left];
//            numbers[left] = numbers[right];
//            numbers[right] = temp;
//        }
//        return numbers;
        return Arrays.stream(numbers)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .mapToInt(Integer::intValue)
                .toArray();
    }

    /**
     * 문제 2. 길이가 짧은 단어부터, 길이가 같으면 사전순으로 정렬한다.
     * [bb, a, aa, ccc] → [a, aa, bb, ccc]
     */
    static String[] byLengthThenAlphabet(String[] words) {
        Arrays.sort(words, Comparator.comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder()));
        return words;
    }

    /**
     * 문제 3. 국어 점수가 높은 학생부터, 점수가 같으면 이름 사전순으로 정렬한다.
     */
    static List<Student> byKoreanDescThenName(List<Student> students) {
        students.sort(Comparator.comparing(Student::korean, Comparator.reverseOrder())
                .thenComparing(Student::name, Comparator.naturalOrder()));
        return students;
    }

    // ───────────── 응용 ─────────────

    /**
     * 문제 4. 국어 내림차순 → 영어 오름차순 → 수학 내림차순 → 이름 사전순으로 정렬한다.
     */
    static List<Student> byAllSubjects(List<Student> students) {
        students.sort(Comparator.comparing(Student::korean, Comparator.reverseOrder())
                .thenComparing(Student::english)
                .thenComparing(Student::math, Comparator.reverseOrder())
                .thenComparing(Student::name));
        return students;
    }

    /**
     * 문제 5. 좌표 {x, y}를 y 오름차순으로, y가 같으면 x 오름차순으로 정렬한다.
     * 좌표값의 범위는 int 전체다.
     */
    static int[][] points(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt((int[] point) -> point[1])
                .thenComparingInt(point -> point[0]));

//        Arrays.sort(points, (a, b) -> a[1] != b[1]
//                ? Integer.compare(a[1], b[1])
//                : Integer.compare(a[0], b[0]));
        return points;
    }

    /**
     * 문제 6. 대소문자를 무시하고 사전 역순으로 정렬하되, null은 맨 뒤에 둔다.
     * [b, null, C, a] → [C, b, a, null]
     */
    static String[] ignoreCaseDescNullsAtEnd(String[] words) {
        Arrays.sort(words, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER.reversed()));
        return words;
    }

    /**
     * 문제 7. 버전 문자열을 낮은 버전부터 정렬한다.
     * Version이 Comparable을 구현하게 만들고, sortVersions는 수정하지 않는다.
     * 각 자리는 숫자로 비교하고, 없는 자리는 0으로 본다. (1.2 와 1.2.0 은 같은 순위)
     * [1.10, 1.9, 1.2.1] → [1.2.1, 1.9, 1.10]
     */
    static class Version implements Comparable<Version> {
        final String value;

        Version(String value) {
            this.value = value;
        }

        @Override
        public int compareTo(Version other) {
            // 1. 점으로 자른다.
            String[] mine = this.value.split("\\.");
            String[] others = other.value.split("\\.");

            // 2. 더 긴 쪽의 자리 수만큼 반복
            int length = Math.max(mine.length, others.length);

            for (int i = 0; i < length; i++) {
                // 3. 숫자로 바꾸고 비교한다. 만약 길이가 버전 길이가 짧아 자리가 없다면 0으로 처리
                int a = i < mine.length ? Integer.parseInt(mine[i]) : 0;
                int b = i < others.length ? Integer.parseInt(others[i]) : 0;

                // 4. 최초로 다른 지점에서 결론을 낸다.
                if (a != b) return Integer.compare(a, b);
            }

            // 5. 끝까지 같으면 서로 같음으로 처리
            return 0;
        }

        @Override
        public String toString() {
            return value;
        }
    }

    static Version[] sortVersions(Version[] versions) {
        Arrays.sort(versions);
        return versions;
    }

    // ───────────── 코딩 테스트 ─────────────

    /**
     * 문제 8. PriorityQueue를 사용해, 절댓값이 작은 수부터 꺼낸 순서대로 반환한다.
     * 절댓값이 같으면 음수를 먼저 꺼낸다.
     * [1, -1, 3, -2] → [-1, 1, -2, 3]
     */
    static List<Integer> pollByAbsolute(int[] numbers) {
        Queue<Integer> queue = new PriorityQueue<>(
                Comparator.comparingInt((Integer n) -> Math.abs(n))
                        .thenComparing(Comparator.naturalOrder()));

        for (int number : numbers) {
            queue.add(number);
        }

        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            result.add(queue.poll());
        }
        return result;
    }

    /**
     * 문제 9. 중복을 제거한 단어를 다음 우선순위로 정렬한다.
     * 많이 나온 단어 → 긴 단어 → 사전순
     */
    static List<String> byFrequency(String[] words) {
        // 1. 빈도수 세기
        Map<String, Integer> counts = new HashMap<>();
        for (String word : words) {
            counts.merge(word, 1, Integer::sum);
        }

        // 2. Map의 키에는 중복이 없음
        List<String> result = new ArrayList<>(counts.keySet());
        result.sort(Comparator.comparing((String key) -> counts.get(key), Comparator.reverseOrder())
                .thenComparing(String::length, Comparator.reverseOrder())
                .thenComparing(Comparator.naturalOrder()));

        return result;
    }

    /**
     * 문제 10. 0 이상의 정수를 이어 붙여 만들 수 있는 가장 큰 수를 문자열로 반환한다.
     * [6, 10, 2] → "6210"
     */
    static String largestNumber(int[] numbers) {
        // 1. 문자를 이어붙일 수 있도록 String으로 변환
        String[] words = new String[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            words[i] = String.valueOf(numbers[i]);
        }

        Arrays.sort(words, (a ,b) -> (b + a).compareTo(a + b));

        if (words[0].equals("0")) {
            return "0";
        }

        return String.join("", words);
    }

    // ───────────── 채점기 (수정하지 않음) ─────────────

    private static int passed;
    private static int total;

    public static void main(String[] args) {
        passed = 0;
        total = 0;

        check("1. int 내림차순", "[5, 3, 3, 1, -2]",
                () -> descending(new int[]{3, -2, 5, 1, 3}));
        check("1. 빈 배열", "[]",
                () -> descending(new int[]{}));

        check("2. 길이순, 같으면 사전순", "[a, b, aa, bb, ccc]",
                () -> byLengthThenAlphabet(new String[]{"bb", "b", "ccc", "aa", "a"}));

        check("3. 국어 내림차순, 같으면 이름순", "[Bob, Kim, Amy, Lee]",
                () -> names(byKoreanDescThenName(students(
                        new Student("Lee", 80, 0, 0),
                        new Student("Kim", 90, 0, 0),
                        new Student("Amy", 80, 0, 0),
                        new Student("Bob", 90, 0, 0)))));

        check("4. 국어↓ 영어↑ 수학↓ 이름↑", "[F, C, A, B, D, E]",
                () -> names(byAllSubjects(students(
                        new Student("E", 70, 10, 99),
                        new Student("D", 90, 60, 100),
                        new Student("B", 90, 50, 80),
                        new Student("A", 90, 50, 80),
                        new Student("C", 90, 50, 90),
                        new Student("F", 100, 100, 0)))));

        check("5. y순, 같으면 x순", "[[3, -1], [1, 2], [2, 2]]",
                () -> points(new int[][]{{2, 2}, {1, 2}, {3, -1}}));
        check("5. int 범위 끝의 좌표", "[[0, -2147483648], [-2147483648, 5], [2147483647, 5], [0, 2147483647]]",
                () -> points(new int[][]{
                        {0, Integer.MAX_VALUE}, {Integer.MAX_VALUE, 5},
                        {Integer.MIN_VALUE, 5}, {0, Integer.MIN_VALUE}}));

        check("6. 대소문자 무시 역순, null은 뒤", "[D, c, B, a, null, null]",
                () -> ignoreCaseDescNullsAtEnd(new String[]{"a", null, "D", "B", null, "c"}));

        check("7. 버전 오름차순", "[1.2.1, 1.9, 1.10, 2.0]",
                () -> sortVersions(versions("2.0", "1.10", "1.2.1", "1.9")));
        check("7. 없는 자리는 0", "[true, true, true]",
                () -> List.of(
                        new Version("1.2").compareTo(new Version("1.2.0")) == 0,
                        new Version("1.2").compareTo(new Version("1.2.1")) < 0,
                        new Version("1.2.1").compareTo(new Version("1.2")) > 0));

        check("8. 절댓값 힙", "[0, -1, 1, 1, -2, 3]",
                () -> pollByAbsolute(new int[]{1, 3, -1, 0, -2, 1}));

        check("9. 빈도↓ 길이↓ 사전순", "[go, java, rust, c]",
                () -> byFrequency(new String[]{"c", "rust", "go", "java", "go"}));

        check("10. 가장 큰 수", "9534330",
                () -> largestNumber(new int[]{3, 30, 34, 5, 9}));
        check("10. 모두 0", "0",
                () -> largestNumber(new int[]{0, 0, 0}));

        System.out.printf("%n%d / %d 통과%n", passed, total);
    }

    private static void check(String title, String expected, Supplier<Object> solution) {
        total++;
        String actual;
        try {
            actual = format(solution.get());
        } catch (RuntimeException e) {
            actual = e.toString();
        }
        if (Objects.equals(expected, actual)) {
            passed++;
            System.out.println("[PASS] " + title);
        } else {
            System.out.println("[FAIL] " + title);
            System.out.println("       기대: " + expected);
            System.out.println("       실제: " + actual);
        }
    }

    private static String format(Object result) {
        if (result instanceof int[] numbers) {
            return Arrays.toString(numbers);
        }
        if (result instanceof Object[] objects) {
            return Arrays.deepToString(objects);
        }
        return String.valueOf(result);
    }

    private static List<Student> students(Student... students) {
        return new ArrayList<>(List.of(students));
    }

    private static List<String> names(List<Student> students) {
        return students.stream().map(Student::name).toList();
    }

    private static Version[] versions(String... values) {
        return Arrays.stream(values).map(Version::new).toArray(Version[]::new);
    }
}
