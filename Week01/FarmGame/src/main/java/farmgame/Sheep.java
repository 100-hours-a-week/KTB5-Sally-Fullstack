package farmgame;

public class Sheep extends Animal {
    //캡슐화
    private int woolLength;

    //생성자
    public Sheep() {
        super("양", 4000, "양털", 3, 500, 3000);

        this.woolLength = 0;
    }

    //getter
    public int getWoolLength() {
        return woolLength;
    }

    //setter
    public void setWoolLength(int woolLength) {
        if(woolLength >= 0) {
            this.woolLength = woolLength;
        }
    }
}
