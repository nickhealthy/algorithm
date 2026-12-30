# 정렬 (Comparable, Comparator)

Java에서 원하는 기준으로 정렬하는 방법을 연습한다.

- `SortPractice.java`: 연습 문제 10개와 풀이. `main`을 실행하면 채점된다
- `ComparableVsComparator.java`: `Comparable`과 `Comparator`의 차이를 출력으로 비교하는 예제

## 문제

| 번호 | 내용 | 비슷한 문제 |
|---|---|---|
| 1 | `int[]` 내림차순 |  |
| 2 | 길이순, 같으면 사전순 | [백준 1181 단어 정렬](../../%EB%B0%B1%EC%A4%80/Silver/1181.%E2%80%85%EB%8B%A8%EC%96%B4%E2%80%85%EC%A0%95%EB%A0%AC) |
| 3 | 국어 내림차순, 같으면 이름순 |  |
| 4 | 기준 4개를 섞은 정렬 |  |
| 5 | 좌표를 y순, 같으면 x순 | [백준 11650 좌표 정렬하기](../../%EB%B0%B1%EC%A4%80/Silver/11650.%E2%80%85%EC%A2%8C%ED%91%9C%E2%80%85%EC%A0%95%EB%A0%AC%ED%95%98%EA%B8%B0) |
| 6 | 대소문자 무시 역순, `null`은 맨 뒤 |  |
| 7 | `Comparable`로 버전 비교 |  |
| 8 | `PriorityQueue`로 절댓값 힙 | [백준 11286 절댓값 힙](../../%EB%B0%B1%EC%A4%80/Silver/11286.%E2%80%85%EC%A0%88%EB%8C%93%EA%B0%92%E2%80%85%ED%9E%99) |
| 9 | 빈도 → 길이 → 사전순 |  |
| 10 | 이어 붙여 가장 큰 수 만들기 | [프로그래머스 42746 가장 큰 수](../../%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%A8%B8%EC%8A%A4/2/42746.%E2%80%85%EA%B0%80%EC%9E%A5%E2%80%85%ED%81%B0%E2%80%85%EC%88%98) |

## 실행

Java 21 기준. `개념연습` 폴더에서 실행한다.

```bash
javac -d out sorting/*.java
java -cp out sorting.SortPractice
java -cp out sorting.ComparableVsComparator
```
