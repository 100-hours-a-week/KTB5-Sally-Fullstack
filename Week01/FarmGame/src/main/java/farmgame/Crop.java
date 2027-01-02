package farmgame;

public class Crop extends FarmEntity {          //농장요소의 자식
    //캡슐화
    private int growthPeriod;           //작물 성장기간
    private int growthProgress;         //작물 성장정도
    private int harvestPrice;           //수확물 판매가격

    //생성자
    public Crop(String name, int purchasePrice, int growthPeriod, int harvestPrice) {
        super(name, purchasePrice);

        this.growthPeriod = growthPeriod;
        this.growthProgress = 0;        //작물 성장정도는 0일에서 시작
        this.harvestPrice = harvestPrice;
    }

    //getter-값 읽기
    public int getGrowthPeriod() {
        return growthPeriod;
    }
    public int getGrowthProgress() {
        return growthProgress;
    }
    public int getHarvestPrice() {
        return harvestPrice;
    }

    //setter-값 변경
    public void setGrowthProgress(int growthProgress) {
        if(growthProgress >= 0 && growthProgress <= growthPeriod) {
            this.growthProgress = growthProgress;
        }
    }

}
