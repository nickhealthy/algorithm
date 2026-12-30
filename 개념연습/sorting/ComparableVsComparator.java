package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

/** Comparable(객체 자신의 기본 순서)과 Comparator(외부에서 주는 순서)를 비교하는 실행 예제. */
public class ComparableVsComparator {

    /** Comparable: 클래스가 "나는 남과 이렇게 비교된다"를 직접 정한다. 기본 순서는 하나뿐이다. */
    static class Book implements Comparable<Book> {
        final int id;
        final String title;
        final int price;

        Book(int id, String title, int price) {
            this.id = id;
            this.title = title;
            this.price = price;
        }

        // 비교 대상이 this와 other라서 파라미터가 1개
        @Override
        public int compareTo(Book other) {
            return Integer.compare(this.id, other.id);
        }

        @Override
        public String toString() {
            return id + ":" + title + "(" + price + ")";
        }
    }

    /** Comparator: Book과 별개인 "비교 규칙" 객체. 규칙마다 얼마든지 만들 수 있다. */
    static class BookPriceComparator implements Comparator<Book> {
        // 자신은 비교 대상이 아니라서 파라미터가 2개
        @Override
        public int compare(Book a, Book b) {
            return Integer.compare(a.price, b.price);
        }
    }

    /** Comparable을 구현하지 않은 클래스. */
    static class Pen {
        final int price;

        Pen(int price) {
            this.price = price;
        }

        @Override
        public String toString() {
            return "Pen(" + price + ")";
        }
    }

    public static void main(String[] args) {
        List<Book> books = new ArrayList<>(List.of(
                new Book(3, "Java", 300),
                new Book(1, "Kotlin", 300),
                new Book(2, "Go", 100)));

        books.sort(null); // Comparator가 없으면 Book.compareTo를 사용
        System.out.println("1. Comparable (id순)            " + books);

        books.sort(new BookPriceComparator());
        System.out.println("2. Comparator 클래스 (가격순)   " + books);

        books.sort((a, b) -> Integer.compare(a.price, b.price));
        System.out.println("3. 람다 (2와 같은 규칙)         " + books);

        books.sort(Comparator.comparingInt(b -> b.price));
        System.out.println("4. 팩토리 메서드 (2와 같은 규칙) " + books);

        // 5와 6은 reversed()의 위치만 다르다
        Comparator<Book> byPrice = Comparator.comparingInt(b -> b.price);
        Comparator<Book> byTitle = Comparator.comparing(b -> b.title);
        books.sort(byPrice.reversed().thenComparing(byTitle));
        System.out.println("5. 가격 내림, 제목 오름         " + books);

        books.sort(byPrice.thenComparing(byTitle).reversed());
        System.out.println("6. 가격 내림, 제목도 내림       " + books);

        Pen[] pens = {new Pen(300), new Pen(100)};
        try {
            Arrays.sort(pens);
        } catch (ClassCastException e) {
            System.out.println("7. Comparable 없이 정렬         ClassCastException");
        }
        Arrays.sort(pens, Comparator.comparingInt(p -> p.price));
        System.out.println("8. Comparator를 주면 정렬 가능  " + Arrays.toString(pens));

        // TreeSet은 equals가 아니라 비교 결과 0을 중복으로 판단한다
        TreeSet<Book> byPriceSet = new TreeSet<>(byPrice);
        byPriceSet.addAll(books);
        System.out.println("9. 가격 기준 TreeSet (3권 추가) " + byPriceSet);
    }
}
