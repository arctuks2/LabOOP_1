package myfirstpackage;
public class MySecondClass {

    private int firstPole;
    private int secondPole;

    public MySecondClass(int firstPole, int secondPole) {
        this.firstPole = firstPole;
        this.secondPole = secondPole;
    }

    public int getPole1() {
        return firstPole;
    }

    public int getPole2() {
        return secondPole;
    }

    public void setPole1(int firstPole) {
        this.firstPole = firstPole;
    }

    public void setPole2(int secondPole) {
        this.secondPole = secondPole;
    }

    public int sum() {
        return firstPole + secondPole;
    }
}