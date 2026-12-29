package kadai_015;

public class CarExec_Chapter15 {

    public static void main(String[] args) {
        // 車クラスのインスタンスを作成する
        Car_Chapter15 car = new Car_Chapter15();

        // changeGearメソッドを実行する（引数：3）
        car.changeGear(3);

        // runメソッドを実行する
        car.run();
    }
}