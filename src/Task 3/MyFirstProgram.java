class MyFirstClass {
    public static void main(String[] s) {
        MySecondClass o = new MySecondClass(1, 2);
        System.out.println(o.sum());
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                o.setPole1(i);
                o.setPole2(j);
                System.out.print(o.sum());
                System.out.print(" ");
            }
            System.out.println();
        }

    }
}

class MySecondClass {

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