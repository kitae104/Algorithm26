public class CoinChangeComplete {

    /** 그리디: 큰 동전부터 최대한 사용한다. coins는 내림차순 정렬 상태여야 한다. */
    static int greedyChange(int amount, int[] coins) {
        int totalCount = 0;
        int remaining = amount;

        for (int coin : coins) {
            int count = remaining / coin;   // 이 동전을 최대 몇 개 쓸 수 있는가
            if (count > 0) {
                System.out.println("  " + coin + "원 x " + count + "개");
            }
            totalCount += count;
            remaining = remaining % coin;   // 남은 거스름돈
        }
        return totalCount;
    }

    /** 검증용 완전 탐색: 모든 동전을 하나씩 써 보며 최소 개수를 찾는다 (재귀). */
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

    public static void main(String[] args) {
        // 문제 1: 한국 동전 — 서로 배수 관계라 그리디가 항상 최적
        int[] korean = {500, 100, 50, 10};
        System.out.println("== 문제 1: 1260원 거슬러 주기 (500·100·50·10원) ==");
        int count = greedyChange(1260, korean);
        System.out.println("총 동전 수: " + count + "개");

        // 문제 2: 12원짜리 동전이 새로 발행되었다면?
        int[] strange = {12, 10, 5, 1};
        System.out.println();
        System.out.println("== 문제 2: 16원 거슬러 주기 (12·10·5·1원) ==");
        System.out.println("[그리디]");
        int greedy = greedyChange(16, strange);
        int best = bruteForceChange(16, strange);
        System.out.println("그리디: " + greedy + "개, 완전 탐색(최적): " + best + "개");
        if (greedy > best) {
            System.out.println("→ 그리디가 최적이 아닙니다!");
        }
    }
}
