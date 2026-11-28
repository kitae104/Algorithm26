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
        System.out.println(picked + "→ 무게 " + totalWeight + ", 가치 " + totalValue);
        return totalValue;
    }

    public static void main(String[] args) {
        // 데이터 A: 소풍 가방 — "가치가 높은 물건부터" 담으면 실패하는 예 (최적: 도시락 + 과자 = 14)
        Item[] picnic = {
            new Item("수박", 8, 10),
            new Item("도시락", 5, 7),
            new Item("과자", 5, 7)
        };
        System.out.println("== 소풍 가방 (용량 10) ==");
        System.out.print("가치 순 그리디       : ");
        greedyPack(picnic, 10, false);
        System.out.print("무게당 가치 순 그리디: ");
        greedyPack(picnic, 10, true);

        // 데이터 B: "무게당 가치가 높은 물건부터" 담아도 실패하는 예 (최적: 물건2 + 물건3 = 200)
        Item[] b = {
            new Item("물건1", 5, 50),
            new Item("물건2", 10, 60),
            new Item("물건3", 20, 140)
        };
        System.out.println();
        System.out.println("== 데이터 B (용량 30) ==");
        System.out.print("가치 순 그리디       : ");
        greedyPack(b, 30, false);
        System.out.print("무게당 가치 순 그리디: ");
        greedyPack(b, 30, true);
    }
}
