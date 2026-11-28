public class PackingSolution {

    // Item 클래스는 같은 폴더의 Item.java에 정의되어 있다.

    /** 무게당 가치(value/weight)가 큰 순서로 정렬한 복사본 — 삽입 정렬 */
    static Item[] sortByRatio(Item[] items) {
        Item[] sorted = items.clone();
        for (int i = 1; i < sorted.length; i++) {
            Item cur = sorted[i];
            int j = i - 1;
            while (j >= 0 && ratio(sorted[j]) < ratio(cur)) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = cur;
        }
        return sorted;
    }

    static double ratio(Item item) {
        return (double) item.value / item.weight;
    }

    /** 그리디: 정렬된 순서대로 보며, 남은 용량에 들어가면 담고 아니면 건너뛴다. */
    static int greedyPack(Item[] sorted, int capacity) {
        int totalWeight = 0;
        int totalValue = 0;

        for (Item item : sorted) {
            if (totalWeight + item.weight <= capacity) {
                totalWeight += item.weight;
                totalValue += item.value;
                System.out.println("담기: " + item.name + " → " + totalWeight + "kg, " + totalValue + "점");
            } else {
                System.out.println("건너뜀: " + item.name + " — " + totalWeight + " + " + item.weight
                        + " = " + (totalWeight + item.weight) + "kg > " + capacity + "kg");
            }
        }
        return totalValue;
    }

    /** 억지 기법: 모든 부분집합을 확인해 최대 가치를 구한다. */
    static int bruteForce(Item[] items, int capacity) {
        int n = items.length;
        int bestValue = 0;
        int bestMask = 0;

        for (int mask = 0; mask < (1 << n); mask++) {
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
        int bestWeight = 0;
        for (int i = 0; i < n; i++) {
            if ((bestMask & (1 << i)) != 0) {
                picked += (picked.isEmpty() ? "" : ", ") + items[i].name;
                bestWeight += items[i].weight;
            }
        }
        System.out.println("최적: " + picked + " → " + bestWeight + "kg, " + bestValue + "점");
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
        if (greedy < best) {
            System.out.println("[결과] 그리디 " + greedy + "점 < 최적 " + best + "점 → 그리디는 최적이 아니다 (차이 "
                    + (best - greedy) + "점)");
        } else {
            System.out.println("[결과] 그리디 " + greedy + "점 = 최적 " + best + "점 → 이 데이터에서는 그리디가 최적이다");
        }
    }
}
