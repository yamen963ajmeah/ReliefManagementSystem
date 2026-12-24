public class trace extends car{
    private double dolabcm;

    public trace(String name, int namber, double price) {
        super(name, namber, price);
    }

    public trace(String name, int namber, double price, double dolabcm) {
        super(name, namber, price);
        this.dolabcm = dolabcm;
    }

    public double getDolabcm() {
        return dolabcm;
    }

    public void setDolabcm(double dolabcm) {
        this.dolabcm = dolabcm;
    }

}
