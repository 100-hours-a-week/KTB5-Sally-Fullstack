package farmgame;

public class Cow extends Animal {
    //캡슐화
    private int milkProgress;

    //생성자
    public Cow() {
        super("소", 5000, "우유", 2, 1000, 4000);

        this.milkProgress = 0;
    }

    //getter
    public int getMilkProgress() {
        return milkProgress;
    }

    //setter
    public void setMilkProgress(int milkProgress) {
        if(milkProgress >= 0 && milkProgress <= getProductionPeriod()) {
            this.milkProgress = milkProgress;
        }
    }
}
