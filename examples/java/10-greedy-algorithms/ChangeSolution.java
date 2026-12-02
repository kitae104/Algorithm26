public class ChangeSolution {

    /** 완전 탐색은 금액이 커지면 매우 느려지므로 이 금액 이하에서만 검증한다. */
    static final int VERIFY_LIMIT = 30;

    /** 동전을 큰 것부터(내림차순) 정렬한 복사본 — 삽입 정렬 */
    static int[] sortDesc(int[] coins) {
        int[] sorted = coins.clone();
        for (int i = 1; i < sorted.length; i++) {
            int cur = sorted[i];
            int j = i - 1;
            while (j >= 0 && sorted[j] < cur) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = cur;
        }
        return sorted;
    }

    /** 그리디: 큰 동전부터 최대한 사용하고, 사용한 동전을 출력한다. */
    static int greedyChange(int amount, int[] sorted) {
        int totalCount = 0;
        int remaining = amount;

        for (int coin : sorted) {
            int count = remaining / coin;
            if (count > 0) {
                System.out.println("  " + coin + "원 x " + count + "개");
            }
            totalCount += count;
            remaining = remaining % coin;
        }
        return totalCount;
    }

    /** 검증용 완전 탐색 (06 실습 코드와 같음) */
    static int bruteForceChange(int amount, int[] coins) {
        if (amount == 0) {
            return 0;
        }
        int best = Integer.MAX_VALUE;
        for (int coin : coins) {
            if (coin <= amount) {
                best = Math.min(best, 1 + bruteForceChange(amount - coin, coins));
            }
        }
        return best;
    }

    static void runCase(String title, int[] coins, int amount) {
        System.out.println("== " + title + " · " + amount + "원 ==");
        int[] sorted = sortDesc(coins);

        System.out.print("동전 순서:");
        for (int coin : sorted) {
            System.out.print(" " + coin);
        }
        System.out.println();

        int greedy = greedyChange(amount, sorted);
        System.out.println("그리디: " + greedy + "개");

        if (amount <= VERIFY_LIMIT) {
            int best = bruteForceChange(amount, sorted);
            if (greedy == best) {
                System.out.println("[검증] 최적과 같음 ✓");
            } else {
                System.out.println("[검증] 최적은 " + best + "개 — 그리디가 " + (greedy - best) + "개 더 씀 ✗");
            }
        } else {
            System.out.println("[검증] 금액이 커서 생략");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        runCase("한국 동전", new int[]{10, 500, 100, 50}, 1260);
        runCase("12원 동전 체계", new int[]{1, 12, 5, 10}, 16);
        runCase("12원 동전 체계", new int[]{1, 12, 5, 10}, 24);
    }
}
