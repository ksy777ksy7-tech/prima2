public class BmiService {

    public int calculate(double heightinmetr, double weightinkilogramm) {
        double index = weightinkilogramm / (heightinmetr * heightinmetr);
        return (int) index;
    }

}

