public class BmiService {
    public int calculate (double weightinkg, double heightinmeter) {
        double bmi = weightinkg / (heightinmeter * heightinmeter);
        return (int) bmi;

    }

}
