package farmgame;

public class Chicken extends Animal {
    //캡슐화
    private int eggCount;

    //생성자
    public Chicken() {
        super("닭", 2000, "달걀", 1, 200, 1500);

        this.eggCount = 0;
    }

    //getter
    public int getEggCount() {
        return eggCount;
    }

    //setter
    public void setEggCount(int eggCount) {
        if(eggCount >= 0) {
            this.eggCount = eggCount;
        }
    }

}
