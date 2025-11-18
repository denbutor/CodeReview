public class Main {
    public static void main(String[] args) {
        // Create an instance for a specific person
        HumanBmi human = new HumanBmi(80, 1.52);

        // BMI = 80 / (1.52 * 1.52) = 34.6
        System.out.println("Your BMI: " + human.getBmi());
        System.out.println("Result: " + human.getBmiResult()); // Expected: Fat

        System.out.println("---");

        // Change data for the same object
        human.setWeight(70);
        human.setHeight(1.80);
        // BMI = 70 / (1.80 * 1.80) = 21.6
        System.out.println("Your new BMI: " + human.getBmi());
        System.out.println("New result: " + human.getBmiResult()); // Expected: Norm

        System.out.println("---");

        HumanBmi anotherHuman = new HumanBmi(50, 1.75); // BMI = 16.3
        System.out.println("Another person's BMI: " + anotherHuman.getBmi());
        System.out.println("Another person's result: " + anotherHuman.getBmiResult()); // Expected: Deficit
    }
}

/**
 * Class for calculating and interpreting Body Mass Index (BMI).
 */
class HumanBmi {

    private double weight; // Weight in kg
    private double height; // Height in meters

    public HumanBmi(double weight, double height) {
        this.weight = weight;
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getBmi() {
        if (height == 0) {
            return 0.0;
        }
        return weight / (height * height);
    }

    public String getBmiResult() {
        double bmi = getBmi();

        if (bmi < 18.5) {
            return "Deficit";
        } else if (bmi >= 18.5 && bmi < 25) {
            return "Norm";
        } else if (bmi >= 25 && bmi < 30) {
            return "Warning!";
        } else {
            return "Fat";
        }
    }
}