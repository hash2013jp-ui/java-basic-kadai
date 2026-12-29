package kadai_015;

public class Car_Chapter15 {

    // フィールド（ギア：1〜5、速度：ギアチェンジ後の速度）
    private int gear = 1;
    private int speed = 10;

    // ギアの値により速度を変える
    public void changeGear(int afterGear) {
        int beforeGear = this.gear;
        this.gear = afterGear;

        switch (this.gear) {
            case 1:
                this.speed = 10;
                break;
            case 2:
                this.speed = 20;
                break;
            case 3:
                this.speed = 30;
                break;
            case 4:
                this.speed = 40;
                break;
            case 5:
                this.speed = 50;
                break;
            default:
                this.speed = 10;
                break;
        }

        System.out.println("ギア" + beforeGear + "から" + this.gear + "に切り替えました");
    }

    // ギアチェンジ後の速度を表示する
    public void run() {
        System.out.println("速度は時速" + this.speed + "kmです");
    }
}