/** 배낭에 넣을 물건 정보를 담는 작은 기록용 클래스 */
public class Item {
    String name;
    int weight;   // 무게
    int value;    // 가치

    Item(String name, int weight, int value) {
        this.name = name;
        this.weight = weight;
        this.value = value;
    }
}
