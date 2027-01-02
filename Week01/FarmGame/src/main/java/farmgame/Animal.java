package farmgame;

public class Animal extends FarmEntity {        //농장요소의 자격
    //캡슐화
    private String productName;         //생산물 이름
    private int productionPeriod;       //생산물 생산 주기
    private int productPrice;           //생산물 판매가격
    private int animalPrice;            //가축 판매가격

    //생성자
    public Animal(String name, int purchasePrice, String productName, int productionPeriod, int productPrice, int animalPrice) {
        super(name, purchasePrice);

        this.productName = productName;
        this.productionPeriod = productionPeriod;
        this.productPrice = productPrice;
        this.animalPrice = animalPrice;
    }

    //getter-값 읽기
    public String getProductName() {
        return  productName;
    }
    public int getProductionPeriod() {
        return productionPeriod;
    }
    public int getProductPrice() {
        return productPrice;
    }
    public int getAnimalPrice() {
        return animalPrice;
    }

    //setter-값 변경 >> 필요없음

}

