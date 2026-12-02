public class ChangeStarter {

    /** 완전 탐색은 금액이 커지면 매우 느려지므로 이 금액 이하에서만 검증한다. */
    static final int VERIFY_LIMIT = 30;

    /** TODO 1: 동전을 큰 것부터(내림차순) 정렬한 복사본을 반환한다 (삽입 정렬). */
    static int[] sortDesc(int[] coins) {
        int[] sorted = coins.clone();
        // TODO: 삽입 정렬 — 큰 값이 앞에 오도록(내림차순)
        return sorted;
    }

    /** TODO 2: 큰 동전부터 최대한 사용해 총 동전 수를 반환한다. */
    static int greedyChange(int amount, int[] sorted) {
        int totalCount = 0;
        int remaining = amount;
        // TODO: 사용한 동전은 "  500원 x 2개" 형식으로 출력 (0개인 동전은 출력하지 않음)
        return totalCount;
    }

    /** 검증용 완전 탐색 (06 실습 코드와 같음) — 이미 완성되어 있다. */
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

        // TODO 3: amount가 VERIFY_LIMIT 이하이면 bruteForceChange로 최적 개수를 구해
        //         같으면 "[검증] 최적과 같음 ✓",
        //         다르면 "[검증] 최적은 3개 — 그리디가 2개 더 씀 ✗" 형식으로 출력한다.
        //         VERIFY_LIMIT보다 크면 "[검증] 금액이 커서 생략"을 출력한다.
        System.out.println();
    }

    public static void main(String[] args) {
        runCase("한국 동전", new int[]{10, 500, 100, 50}, 1260);
        runCase("12원 동전 체계", new int[]{1, 12, 5, 10}, 16);
        runCase("12원 동전 체계", new int[]{1, 12, 5, 10}, 24);
    }
}
