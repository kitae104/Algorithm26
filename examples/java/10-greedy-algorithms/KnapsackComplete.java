public class KnapsackComplete {

    // Item 클래스는 같은 폴더의 Item.java에 정의되어 있다.

    /** 정렬 기준: 무게당 가치 순이면 value/weight, 가치 순이면 value */
    static double key(Item item, boolean byRatio) {
        return byRatio ? (double) item.value / item.weight : item.value;
    }

    /** 기준 값이 큰 물건이 앞에 오도록 정렬한 복사본 (4강 삽입 정렬) */
    static Item[] sortDesc(Item[] items, boolean byRatio) {
        Item[] sorted = items.clone();
        for (int i = 1; i < sorted.length; i++) {
            Item cur = sorted[i];
            int j = i - 1;
            while (j >= 0 && key(sorted[j], byRatio) < key(cur, byRatio)) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = cur;
        }
        return sorted;
    }

    /** 0-1 배낭 그리디: 기준이 큰 물건부터 보며, 남은 용량에 들어가면 통째로 담는다. */
    static int greedyPack(Item[] items, int capacity, boolean byRatio) {
        String picked = "";
        int totalWeight = 0;
        int totalValue = 0;

        for (Item item : sortDesc(items, byRatio)) {
            if (totalWeight + item.weight <= capacity) {   // 안 들어가면 건너뛴다 (break 아님!)
                picked += item.name + " ";
                totalWeight += item.weight;
                totalValue += item.value;
            }
        }
        System.out.println(picked + "→ " + totalWeight + "g, " + totalValue + "원");
        return totalValue;
    }

    /** 억지 기법: 모든 부분집합(2^n개)을 만들어 보고 가장 가치가 큰 것을 고른다. */
    static int bruteForce(Item[] items, int capacity) {
        int n = items.length;
        int bestValue = 0;
        int bestMask = 0;

        for (int mask = 0; mask < (1 << n); mask++) {      // mask의 i번째 비트 = i번 물건을 담는가
            int weight = 0;
            int value = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    weight += items[i].weight;
                    value += items[i].value;
                }
            }
            if (weight <= capacity && value > bestValue) {
                bestValue = value;
                bestMask = mask;
            }
        }

        String picked = "";
        for (int i = 0; i < n; i++) {
            if ((bestMask & (1 << i)) != 0) {
                picked += items[i].name + " ";
            }
        }
        System.out.println(picked + "→ " + bestValue + "원");
        return bestValue;
    }

    /** 배낭 빈틈없이 채우기: 물건을 쪼갤 수 있으면 무게당 가치 순 그리디가 최적이다. */
    static double fractionalPack(Item[] items, int capacity) {
        double totalValue = 0;
        int remaining = capacity;

        for (Item item : sortDesc(items, true)) {
            if (item.weight <= remaining) {
                totalValue += item.value;
                remaining -= item.weight;
            } else {
                totalValue += item.value * ((double) remaining / item.weight);   // 일부만 담는다
                break;
            }
        }
        System.out.println("→ " + totalValue + "원");
        return totalValue;
    }

    public static void main(String[] args) {
        // 데이터 A: "가장 비싼 물건부터" 담으면 실패하는 예
        Item[] a = {
            new Item("물건1", 25, 10),
            new Item("물건2", 10, 9),
            new Item("물건3", 10, 9)
        };
        System.out.println("== 데이터 A (배낭 30g) ==");
        System.out.print("가치 순 그리디       : ");
        greedyPack(a, 30, false);
        System.out.print("무게당 가치 순 그리디: ");
        greedyPack(a, 30, true);
        System.out.print("완전 탐색(최적)      : ");
        bruteForce(a, 30);

        // 데이터 B: "무게당 가치가 높은 물건부터" 담아도 실패하는 예
        Item[] b = {
            new Item("물건1", 5, 50),
            new Item("물건2", 10, 60),
            new Item("물건3", 20, 140)
        };
        System.out.println();
        System.out.println("== 데이터 B (배낭 30g) ==");
        System.out.print("가치 순 그리디       : ");
        greedyPack(b, 30, false);
        System.out.print("무게당 가치 순 그리디: ");
        greedyPack(b, 30, true);
        System.out.print("완전 탐색(최적)      : ");
        bruteForce(b, 30);
        System.out.print("쪼갤 수 있다면(분할) : ");
        fractionalPack(b, 30);
    }
}
