package farmgame;

public class FarmEntity {
    //캡슐화
    private String name;            //이름
    private int purchasePrice;      //구매 가격

    //생성자
    public FarmEntity(String name, int purchasePrice) {
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    //getter-값 읽기
    public String getName() {
        return name;
    }
    public int getPurchasePrice() {
        return purchasePrice;
    }

    //setter-값 변경 >> 필요없음

}
