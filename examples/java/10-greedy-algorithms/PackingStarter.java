public class PackingStarter {

    // Item 클래스는 같은 폴더의 Item.java에 정의되어 있다.

    static double ratio(Item item) {
        return (double) item.value / item.weight;
    }

    /** TODO 1: 무게당 가치(ratio)가 큰 순서로 정렬한 복사본을 반환한다 (삽입 정렬). */
    static Item[] sortByRatio(Item[] items) {
        Item[] sorted = items.clone();
        // TODO: 삽입 정렬 — 비교 기준만 ratio(...)로, 큰 것이 앞에 오도록(내림차순)
        return sorted;
    }

    /** TODO 2: 정렬된 순서대로 보며, 남은 용량에 들어가면 담고 아니면 건너뛴다. 총 가치를 반환한다. */
    static int greedyPack(Item[] sorted, int capacity) {
        int totalWeight = 0;
        int totalValue = 0;
        // TODO: 담을 때  "담기: 텐트 → 10kg, 60점"
        //       건너뛸 때 "건너뜀: 코펠 — 30 + 30 = 60kg > 50kg"  형식으로 출력
        return totalValue;
    }

    /** TODO 3: 모든 부분집합(2^n개)을 확인해 최대 가치를 반환하고 "최적: ..." 줄을 출력한다. */
    static int bruteForce(Item[] items, int capacity) {
        int bestValue = 0;
        // TODO: for (int mask = 0; mask < (1 << n); mask++) — 비트가 켜진 물건이 담긴 물건
        System.out.println("최적: (아직 구현 안 됨)");
        return bestValue;
    }

    public static void main(String[] args) {
        Item[] items = {
            new Item("코펠", 30, 120),
            new Item("텐트", 10, 60),
            new Item("간식", 15, 50),
            new Item("침낭", 20, 100)
        };
        int capacity = 50;

        System.out.println("== 캠핑 짐 싸기 도우미 (배낭 용량 " + capacity + "kg) ==");

        System.out.println();
        System.out.println("[1단계] 무게당 가치 순 정렬");
        Item[] sorted = sortByRatio(items);
        for (Item item : sorted) {
            System.out.println(item.name + " (" + item.weight + "kg, " + item.value + "점, 무게당 "
                    + String.format("%.1f", ratio(item)) + ")");
        }

        System.out.println();
        System.out.println("[2단계] 그리디 선택 과정");
        int greedy = greedyPack(sorted, capacity);

        System.out.println();
        System.out.println("[3단계] 완전 탐색으로 검증");
        int best = bruteForce(items, capacity);

        System.out.println();
        // TODO 4: greedy와 best를 비교해 "[결과] 그리디 210점 < 최적 220점 → 그리디는 최적이 아니다 (차이 10점)"
        //         형식으로 출력한다. 같으면 "... → 이 데이터에서는 그리디가 최적이다"를 출력한다.
    }
}
